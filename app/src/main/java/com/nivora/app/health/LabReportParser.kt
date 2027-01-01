package com.nivora.app.health

/**
 * Parses OCR text from lab reports and extracts known Indian lab biomarkers.
 * Reference ranges from ICMR / standard Indian lab normal values.
 *
 * SAFETY: This parser only extracts and contextualises — it never diagnoses.
 * All output is labelled as informational and directs user to their clinician.
 */
object LabReportParser {

    data class ParsedBiomarker(
        val name: String,
        val value: Double,
        val unit: String,
        val refLow: Double?,
        val refHigh: Double?,
        val status: BiomarkerStatus,
        val interpretation: String
    )

    enum class BiomarkerStatus { LOW, NORMAL, HIGH, CRITICAL_LOW, CRITICAL_HIGH }

    // Known biomarker patterns: (display name, unit, regex, refLow, refHigh, criticalLow, criticalHigh)
    private data class BiomarkerDef(
        val name: String,
        val unit: String,
        val patterns: List<Regex>,
        val refLow: Double,
        val refHigh: Double,
        val criticalLow: Double? = null,
        val criticalHigh: Double? = null,
        val interpretation: (BiomarkerStatus) -> String
    )

    private val BIOMARKERS: List<BiomarkerDef> = listOf(
        BiomarkerDef(
            name = "Haemoglobin", unit = "g/dL",
            patterns = listOf(Regex("""(?i)h(?:a?e)?m(?:o)?glob(?:in)?\s*[:\-]?\s*([\d.]+)"""),
                              Regex("""(?i)hgb\s*[:\-]?\s*([\d.]+)"""),
                              Regex("""(?i)hb\s*[:\-]?\s*([\d.]+)""")),
            refLow = 12.0, refHigh = 17.5, criticalLow = 7.0, criticalHigh = 20.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.LOW          -> "Haemoglobin is below normal range. This may indicate anaemia. Discuss with your doctor, especially if you feel fatigued or breathless."
                BiomarkerStatus.CRITICAL_LOW -> "Haemoglobin is critically low. Please consult your doctor promptly."
                BiomarkerStatus.HIGH         -> "Haemoglobin is above normal range. This can occur with dehydration or other conditions. Discuss with your doctor."
                else                         -> "Haemoglobin is within the normal reference range."
            }}
        ),
        BiomarkerDef(
            name = "Fasting Blood Glucose", unit = "mg/dL",
            patterns = listOf(Regex("""(?i)fast(?:ing)?\s*(?:blood\s*)?(?:glucose|sugar|bs|bg)\s*[:\-]?\s*([\d.]+)"""),
                              Regex("""(?i)fbg\s*[:\-]?\s*([\d.]+)"""),
                              Regex("""(?i)fbs\s*[:\-]?\s*([\d.]+)""")),
            refLow = 70.0, refHigh = 100.0, criticalLow = 50.0, criticalHigh = 400.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.LOW          -> "Fasting glucose is below normal. Low blood sugar (hypoglycaemia) can cause dizziness or weakness. Consult your doctor."
                BiomarkerStatus.CRITICAL_LOW -> "Fasting glucose is critically low. Seek medical attention."
                BiomarkerStatus.HIGH         -> "Fasting glucose is above 100 mg/dL which may indicate pre-diabetes or diabetes risk. Dietary changes and a medical review are recommended."
                BiomarkerStatus.CRITICAL_HIGH-> "Fasting glucose is very high. Please consult your doctor promptly."
                else                         -> "Fasting blood glucose is within the normal reference range."
            }}
        ),
        BiomarkerDef(
            name = "HbA1c", unit = "%",
            patterns = listOf(Regex("""(?i)hba1c\s*[:\-]?\s*([\d.]+)"""),
                              Regex("""(?i)glycat(?:ed|ed\s*haemoglobin)\s*[:\-]?\s*([\d.]+)""")),
            refLow = 4.0, refHigh = 5.7, criticalHigh = 14.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.HIGH         -> "HbA1c above 5.7% may indicate pre-diabetes (5.7–6.4%) or diabetes (≥6.5%). Lifestyle changes and medical review are recommended."
                BiomarkerStatus.CRITICAL_HIGH-> "HbA1c is very high, suggesting poorly controlled blood sugar. Please consult your doctor promptly."
                else                         -> "HbA1c is within the normal reference range, suggesting good average blood sugar control."
            }}
        ),
        BiomarkerDef(
            name = "Total Cholesterol", unit = "mg/dL",
            patterns = listOf(Regex("""(?i)total\s*chol(?:esterol)?\s*[:\-]?\s*([\d.]+)"""),
                              Regex("""(?i)t\.chol\s*[:\-]?\s*([\d.]+)""")),
            refLow = 0.0, refHigh = 200.0, criticalHigh = 300.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.HIGH         -> "Total cholesterol is elevated (200–239 mg/dL is borderline; ≥240 is high). Diet, exercise and medical review can help manage this."
                BiomarkerStatus.CRITICAL_HIGH-> "Total cholesterol is very high. Please discuss cardiovascular risk reduction with your doctor."
                else                         -> "Total cholesterol is within the desirable range."
            }}
        ),
        BiomarkerDef(
            name = "LDL Cholesterol", unit = "mg/dL",
            patterns = listOf(Regex("""(?i)ldl\s*[:\-]?\s*([\d.]+)""")),
            refLow = 0.0, refHigh = 100.0, criticalHigh = 190.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.HIGH         -> "LDL ('bad') cholesterol is above optimal. Reducing saturated fats and increasing exercise can help lower it."
                BiomarkerStatus.CRITICAL_HIGH-> "LDL cholesterol is very high. This significantly raises cardiovascular risk. Consult your doctor about management options."
                else                         -> "LDL cholesterol is within the optimal range."
            }}
        ),
        BiomarkerDef(
            name = "HDL Cholesterol", unit = "mg/dL",
            patterns = listOf(Regex("""(?i)hdl\s*[:\-]?\s*([\d.]+)""")),
            refLow = 40.0, refHigh = 200.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.LOW -> "HDL ('good') cholesterol is below optimal. Regular aerobic exercise and healthy fats (nuts, fish) can help raise HDL."
                else                -> "HDL cholesterol is within a healthy range."
            }}
        ),
        BiomarkerDef(
            name = "Triglycerides", unit = "mg/dL",
            patterns = listOf(Regex("""(?i)trig(?:lycerides?)?\s*[:\-]?\s*([\d.]+)""")),
            refLow = 0.0, refHigh = 150.0, criticalHigh = 500.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.HIGH         -> "Triglycerides are above optimal. Reducing refined carbs, sugar and alcohol can significantly lower triglycerides."
                BiomarkerStatus.CRITICAL_HIGH-> "Triglycerides are very high, which may increase pancreatitis risk. Please consult your doctor."
                else                         -> "Triglycerides are within the normal range."
            }}
        ),
        BiomarkerDef(
            name = "Serum Creatinine", unit = "mg/dL",
            patterns = listOf(Regex("""(?i)creatinine\s*[:\-]?\s*([\d.]+)""")),
            refLow = 0.6, refHigh = 1.3, criticalHigh = 10.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.HIGH         -> "Creatinine is above the normal range, which may indicate reduced kidney function. Hydration and a medical review are recommended."
                BiomarkerStatus.CRITICAL_HIGH-> "Creatinine is very high — please consult your doctor promptly for kidney function evaluation."
                BiomarkerStatus.LOW          -> "Creatinine is slightly below normal; this is rarely concerning but worth mentioning to your doctor."
                else                         -> "Serum creatinine is within the normal reference range."
            }}
        ),
        BiomarkerDef(
            name = "TSH", unit = "µIU/mL",
            patterns = listOf(Regex("""(?i)tsh\s*[:\-]?\s*([\d.]+)""")),
            refLow = 0.4, refHigh = 4.0, criticalLow = 0.01, criticalHigh = 10.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.LOW          -> "TSH is below normal range, which may suggest an overactive thyroid (hyperthyroidism). Consult your doctor."
                BiomarkerStatus.CRITICAL_LOW -> "TSH is very low. Please consult your doctor for thyroid evaluation."
                BiomarkerStatus.HIGH         -> "TSH is above normal range, which may suggest an underactive thyroid (hypothyroidism). Consult your doctor."
                BiomarkerStatus.CRITICAL_HIGH-> "TSH is very high. Please consult your doctor for thyroid evaluation."
                else                         -> "TSH is within the normal reference range."
            }}
        ),
        BiomarkerDef(
            name = "Serum Ferritin", unit = "ng/mL",
            patterns = listOf(Regex("""(?i)ferritin\s*[:\-]?\s*([\d.]+)""")),
            refLow = 12.0, refHigh = 300.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.LOW  -> "Ferritin is low, which may indicate depleted iron stores. Iron-rich foods or supplementation under medical guidance can help."
                BiomarkerStatus.HIGH -> "Ferritin is elevated. High ferritin can occur with inflammation, liver conditions, or iron overload. Discuss with your doctor."
                else                 -> "Serum ferritin is within the normal reference range."
            }}
        ),
        BiomarkerDef(
            name = "Vitamin D (25-OH)", unit = "ng/mL",
            patterns = listOf(Regex("""(?i)vit(?:amin)?\s*d\s*[:\-]?\s*([\d.]+)"""),
                              Regex("""(?i)25.?oh\s*[:\-]?\s*([\d.]+)""")),
            refLow = 30.0, refHigh = 100.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.LOW  -> "Vitamin D is below the sufficient range. Sunlight exposure, dietary sources (fatty fish, fortified foods) and supplementation under medical guidance can help."
                BiomarkerStatus.HIGH -> "Vitamin D is above the normal range. Very high levels can cause toxicity. Please consult your doctor before continuing supplementation."
                else                 -> "Vitamin D is within the sufficient range."
            }}
        ),
        BiomarkerDef(
            name = "Vitamin B12", unit = "pg/mL",
            patterns = listOf(Regex("""(?i)b12\s*[:\-]?\s*([\d.]+)"""),
                              Regex("""(?i)vit(?:amin)?\s*b\s*12\s*[:\-]?\s*([\d.]+)""")),
            refLow = 200.0, refHigh = 900.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.LOW  -> "Vitamin B12 is below normal. Deficiency is common in vegetarians and can cause anaemia and nerve issues. Discuss supplementation with your doctor."
                BiomarkerStatus.HIGH -> "Vitamin B12 is above the normal range. This is usually not harmful but discuss with your doctor if you are supplementing."
                else                 -> "Vitamin B12 is within the normal reference range."
            }}
        ),
        BiomarkerDef(
            name = "Serum Uric Acid", unit = "mg/dL",
            patterns = listOf(Regex("""(?i)uric\s*acid\s*[:\-]?\s*([\d.]+)""")),
            refLow = 2.4, refHigh = 7.0, criticalHigh = 12.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.HIGH         -> "Uric acid is elevated, which increases the risk of gout and kidney stones. Limiting purine-rich foods (red meat, shellfish, alcohol) can help."
                BiomarkerStatus.CRITICAL_HIGH-> "Uric acid is very high. Please consult your doctor promptly."
                BiomarkerStatus.LOW          -> "Uric acid is slightly low. This is rarely concerning but worth noting."
                else                         -> "Serum uric acid is within the normal reference range."
            }}
        ),
        BiomarkerDef(
            name = "SGPT (ALT)", unit = "U/L",
            patterns = listOf(Regex("""(?i)(?:sgpt|alt)\s*[:\-]?\s*([\d.]+)""")),
            refLow = 0.0, refHigh = 40.0, criticalHigh = 1000.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.HIGH         -> "SGPT/ALT is elevated, which may indicate liver stress. Avoiding alcohol and fatty foods and a medical review are recommended."
                BiomarkerStatus.CRITICAL_HIGH-> "SGPT/ALT is very high, suggesting significant liver involvement. Please consult your doctor promptly."
                else                         -> "SGPT (ALT) is within the normal reference range."
            }}
        ),
        BiomarkerDef(
            name = "SGOT (AST)", unit = "U/L",
            patterns = listOf(Regex("""(?i)(?:sgot|ast)\s*[:\-]?\s*([\d.]+)""")),
            refLow = 0.0, refHigh = 40.0, criticalHigh = 1000.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.HIGH         -> "SGOT/AST is elevated. This can relate to liver or muscle issues. A medical review is recommended."
                BiomarkerStatus.CRITICAL_HIGH-> "SGOT/AST is very high. Please consult your doctor promptly."
                else                         -> "SGOT (AST) is within the normal reference range."
            }}
        ),
        BiomarkerDef(
            name = "Platelet Count", unit = "lakh/µL",
            patterns = listOf(Regex("""(?i)plat(?:elet)?\s*(?:count)?\s*[:\-]?\s*([\d.]+)""")),
            refLow = 1.5, refHigh = 4.5, criticalLow = 0.5, criticalHigh = 10.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.LOW          -> "Platelet count is below normal. Low platelets can increase bleeding risk. Discuss with your doctor."
                BiomarkerStatus.CRITICAL_LOW -> "Platelet count is critically low. Please consult your doctor promptly."
                BiomarkerStatus.HIGH         -> "Platelet count is elevated. This can occur with infections or other conditions. Discuss with your doctor."
                else                         -> "Platelet count is within the normal reference range."
            }}
        ),
        BiomarkerDef(
            name = "WBC Count", unit = "thousand/µL",
            patterns = listOf(Regex("""(?i)(?:wbc|tlc|total\s*(?:leukocyte|wbc))\s*[:\-]?\s*([\d.]+)""")),
            refLow = 4.0, refHigh = 11.0, criticalLow = 2.0, criticalHigh = 30.0,
            interpretation = { s -> when(s) {
                BiomarkerStatus.LOW          -> "WBC count is below normal, which may indicate reduced immunity. Discuss with your doctor."
                BiomarkerStatus.CRITICAL_LOW -> "WBC count is critically low. Please consult your doctor promptly."
                BiomarkerStatus.HIGH         -> "WBC count is elevated, which often indicates infection or inflammation. Discuss with your doctor."
                BiomarkerStatus.CRITICAL_HIGH-> "WBC count is very high. Please consult your doctor promptly."
                else                         -> "WBC count is within the normal reference range."
            }}
        )
    )

    fun parse(ocrText: String): List<ParsedBiomarker> {
        val results = mutableListOf<ParsedBiomarker>()
        val text = ocrText.replace('\n', ' ')
        for (def in BIOMARKERS) {
            for (pattern in def.patterns) {
                val match = pattern.find(text) ?: continue
                val raw = match.groupValues.getOrNull(1) ?: continue
                val value = raw.toDoubleOrNull() ?: continue
                val status = classify(value, def.refLow, def.refHigh, def.criticalLow, def.criticalHigh)
                results.add(ParsedBiomarker(
                    name           = def.name,
                    value          = value,
                    unit           = def.unit,
                    refLow         = def.refLow.takeIf { it > 0.0 },
                    refHigh        = def.refHigh.takeIf { it < Double.MAX_VALUE },
                    status         = status,
                    interpretation = def.interpretation(status)
                ))
                break  // first matching pattern wins
            }
        }
        return results
    }

    private fun classify(
        v: Double,
        low: Double, high: Double,
        critLow: Double?, critHigh: Double?
    ): BiomarkerStatus {
        if (critLow != null && v < critLow)  return BiomarkerStatus.CRITICAL_LOW
        if (critHigh != null && v > critHigh) return BiomarkerStatus.CRITICAL_HIGH
        if (v < low)  return BiomarkerStatus.LOW
        if (v > high) return BiomarkerStatus.HIGH
        return BiomarkerStatus.NORMAL
    }
}

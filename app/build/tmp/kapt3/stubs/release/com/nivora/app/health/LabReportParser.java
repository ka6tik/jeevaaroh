package com.nivora.app.health;

/**
 * Parses OCR text from lab reports and extracts known Indian lab biomarkers.
 * Reference ranges from ICMR / standard Indian lab normal values.
 *
 * SAFETY: This parser only extracts and contextualises — it never diagnoses.
 * All output is labelled as informational and directs user to their clinician.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u0013\u0014\u0015B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J9\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002\u00a2\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u0011\u001a\u00020\u0012R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/nivora/app/health/LabReportParser;", "", "()V", "BIOMARKERS", "", "Lcom/nivora/app/health/LabReportParser$BiomarkerDef;", "classify", "Lcom/nivora/app/health/LabReportParser$BiomarkerStatus;", "v", "", "low", "high", "critLow", "critHigh", "(DDDLjava/lang/Double;Ljava/lang/Double;)Lcom/nivora/app/health/LabReportParser$BiomarkerStatus;", "parse", "Lcom/nivora/app/health/LabReportParser$ParsedBiomarker;", "ocrText", "", "BiomarkerDef", "BiomarkerStatus", "ParsedBiomarker", "app_release"})
public final class LabReportParser {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<com.nivora.app.health.LabReportParser.BiomarkerDef> BIOMARKERS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.nivora.app.health.LabReportParser INSTANCE = null;
    
    private LabReportParser() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.nivora.app.health.LabReportParser.ParsedBiomarker> parse(@org.jetbrains.annotations.NotNull()
    java.lang.String ocrText) {
        return null;
    }
    
    private final com.nivora.app.health.LabReportParser.BiomarkerStatus classify(double v, double low, double high, java.lang.Double critLow, java.lang.Double critHigh) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000e\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J\t\u0010\"\u001a\u00020\tH\u00c6\u0003J\t\u0010#\u001a\u00020\tH\u00c6\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010%\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\u0015\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000eH\u00c6\u0003Jt\u0010\'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000eH\u00c6\u0001\u00a2\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020-H\u00d6\u0001J\t\u0010.\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\f\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018\u00a8\u0006/"}, d2 = {"Lcom/nivora/app/health/LabReportParser$BiomarkerDef;", "", "name", "", "unit", "patterns", "", "Lkotlin/text/Regex;", "refLow", "", "refHigh", "criticalLow", "criticalHigh", "interpretation", "Lkotlin/Function1;", "Lcom/nivora/app/health/LabReportParser$BiomarkerStatus;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;DDLjava/lang/Double;Ljava/lang/Double;Lkotlin/jvm/functions/Function1;)V", "getCriticalHigh", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCriticalLow", "getInterpretation", "()Lkotlin/jvm/functions/Function1;", "getName", "()Ljava/lang/String;", "getPatterns", "()Ljava/util/List;", "getRefHigh", "()D", "getRefLow", "getUnit", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;DDLjava/lang/Double;Ljava/lang/Double;Lkotlin/jvm/functions/Function1;)Lcom/nivora/app/health/LabReportParser$BiomarkerDef;", "equals", "", "other", "hashCode", "", "toString", "app_release"})
    static final class BiomarkerDef {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String name = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String unit = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<kotlin.text.Regex> patterns = null;
        private final double refLow = 0.0;
        private final double refHigh = 0.0;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double criticalLow = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double criticalHigh = null;
        @org.jetbrains.annotations.NotNull()
        private final kotlin.jvm.functions.Function1<com.nivora.app.health.LabReportParser.BiomarkerStatus, java.lang.String> interpretation = null;
        
        public BiomarkerDef(@org.jetbrains.annotations.NotNull()
        java.lang.String name, @org.jetbrains.annotations.NotNull()
        java.lang.String unit, @org.jetbrains.annotations.NotNull()
        java.util.List<kotlin.text.Regex> patterns, double refLow, double refHigh, @org.jetbrains.annotations.Nullable()
        java.lang.Double criticalLow, @org.jetbrains.annotations.Nullable()
        java.lang.Double criticalHigh, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function1<? super com.nivora.app.health.LabReportParser.BiomarkerStatus, java.lang.String> interpretation) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getUnit() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<kotlin.text.Regex> getPatterns() {
            return null;
        }
        
        public final double getRefLow() {
            return 0.0;
        }
        
        public final double getRefHigh() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getCriticalLow() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getCriticalHigh() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlin.jvm.functions.Function1<com.nivora.app.health.LabReportParser.BiomarkerStatus, java.lang.String> getInterpretation() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<kotlin.text.Regex> component3() {
            return null;
        }
        
        public final double component4() {
            return 0.0;
        }
        
        public final double component5() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component6() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component7() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlin.jvm.functions.Function1<com.nivora.app.health.LabReportParser.BiomarkerStatus, java.lang.String> component8() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.nivora.app.health.LabReportParser.BiomarkerDef copy(@org.jetbrains.annotations.NotNull()
        java.lang.String name, @org.jetbrains.annotations.NotNull()
        java.lang.String unit, @org.jetbrains.annotations.NotNull()
        java.util.List<kotlin.text.Regex> patterns, double refLow, double refHigh, @org.jetbrains.annotations.Nullable()
        java.lang.Double criticalLow, @org.jetbrains.annotations.Nullable()
        java.lang.Double criticalHigh, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function1<? super com.nivora.app.health.LabReportParser.BiomarkerStatus, java.lang.String> interpretation) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2 = {"Lcom/nivora/app/health/LabReportParser$BiomarkerStatus;", "", "(Ljava/lang/String;I)V", "LOW", "NORMAL", "HIGH", "CRITICAL_LOW", "CRITICAL_HIGH", "app_release"})
    public static enum BiomarkerStatus {
        /*public static final*/ LOW /* = new LOW() */,
        /*public static final*/ NORMAL /* = new NORMAL() */,
        /*public static final*/ HIGH /* = new HIGH() */,
        /*public static final*/ CRITICAL_LOW /* = new CRITICAL_LOW() */,
        /*public static final*/ CRITICAL_HIGH /* = new CRITICAL_HIGH() */;
        
        BiomarkerStatus() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.nivora.app.health.LabReportParser.BiomarkerStatus> getEntries() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\t\u0010\u001e\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003JX\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\t\u0010\'\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006("}, d2 = {"Lcom/nivora/app/health/LabReportParser$ParsedBiomarker;", "", "name", "", "value", "", "unit", "refLow", "refHigh", "status", "Lcom/nivora/app/health/LabReportParser$BiomarkerStatus;", "interpretation", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/nivora/app/health/LabReportParser$BiomarkerStatus;Ljava/lang/String;)V", "getInterpretation", "()Ljava/lang/String;", "getName", "getRefHigh", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getRefLow", "getStatus", "()Lcom/nivora/app/health/LabReportParser$BiomarkerStatus;", "getUnit", "getValue", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/nivora/app/health/LabReportParser$BiomarkerStatus;Ljava/lang/String;)Lcom/nivora/app/health/LabReportParser$ParsedBiomarker;", "equals", "", "other", "hashCode", "", "toString", "app_release"})
    public static final class ParsedBiomarker {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String name = null;
        private final double value = 0.0;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String unit = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double refLow = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Double refHigh = null;
        @org.jetbrains.annotations.NotNull()
        private final com.nivora.app.health.LabReportParser.BiomarkerStatus status = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String interpretation = null;
        
        public ParsedBiomarker(@org.jetbrains.annotations.NotNull()
        java.lang.String name, double value, @org.jetbrains.annotations.NotNull()
        java.lang.String unit, @org.jetbrains.annotations.Nullable()
        java.lang.Double refLow, @org.jetbrains.annotations.Nullable()
        java.lang.Double refHigh, @org.jetbrains.annotations.NotNull()
        com.nivora.app.health.LabReportParser.BiomarkerStatus status, @org.jetbrains.annotations.NotNull()
        java.lang.String interpretation) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getName() {
            return null;
        }
        
        public final double getValue() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getUnit() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getRefLow() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double getRefHigh() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.nivora.app.health.LabReportParser.BiomarkerStatus getStatus() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getInterpretation() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        public final double component2() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Double component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.nivora.app.health.LabReportParser.BiomarkerStatus component6() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component7() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.nivora.app.health.LabReportParser.ParsedBiomarker copy(@org.jetbrains.annotations.NotNull()
        java.lang.String name, double value, @org.jetbrains.annotations.NotNull()
        java.lang.String unit, @org.jetbrains.annotations.Nullable()
        java.lang.Double refLow, @org.jetbrains.annotations.Nullable()
        java.lang.Double refHigh, @org.jetbrains.annotations.NotNull()
        com.nivora.app.health.LabReportParser.BiomarkerStatus status, @org.jetbrains.annotations.NotNull()
        java.lang.String interpretation) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}
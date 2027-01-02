package com.nivora.app.data.db

import com.nivora.app.data.db.entities.FoodItemEntity

// Values from IFCT 2017 / NIN Hyderabad (approximate). Per 100g unless noted.
// shortcut: ~65 items; expand with full IFCT dataset when backend API is added.
object FoodSeedData {
    fun seedFoods(): List<FoodItemEntity> = listOf(
        // ── GRAINS ──────────────────────────────────────────────────
        food("SEED_001", "White Rice (cooked)", "चावल (पका)", "grain", "PAN_INDIA", 130f, 2.7f, 28.2f, 0.3f, 0.4f, 150f, "1 cup"),
        food("SEED_002", "Brown Rice (cooked)", "ब्राउन राइस (पका)", "grain", "PAN_INDIA", 123f, 2.6f, 25.6f, 0.9f, 1.8f, 150f, "1 cup"),
        food("SEED_003", "Whole Wheat Roti", "गेहूं की रोटी", "grain", "NORTH", 120f, 3.5f, 23.0f, 1.5f, 2.5f, 40f, "1 roti"),
        food("SEED_004", "Paratha (plain)", "पराठा", "grain", "NORTH", 260f, 5.5f, 36.0f, 10.5f, 2.0f, 80f, "1 paratha"),
        food("SEED_005", "Idli", "इडली", "grain", "SOUTH", 58f, 2.0f, 11.6f, 0.4f, 0.5f, 60f, "1 piece"),
        food("SEED_006", "Dosa (plain)", "डोसा", "grain", "SOUTH", 168f, 3.5f, 27.0f, 5.0f, 1.0f, 90f, "1 dosa"),
        food("SEED_007", "Poha (cooked)", "पोहा", "grain", "PAN_INDIA", 180f, 3.2f, 36.0f, 3.5f, 1.5f, 150f, "1 bowl"),
        food("SEED_008", "Upma (cooked)", "उपमा", "grain", "SOUTH", 150f, 3.0f, 22.0f, 5.0f, 1.2f, 150f, "1 bowl"),
        food("SEED_009", "White Bread", "सफेद ब्रेड", "grain", "PAN_INDIA", 265f, 8.5f, 49.0f, 3.5f, 2.5f, 30f, "1 slice"),
        food("SEED_010", "Chapati (wheat)", "चपाती", "grain", "PAN_INDIA", 116f, 3.1f, 22.5f, 1.8f, 2.3f, 40f, "1 chapati"),

        // ── DAL / PULSES ─────────────────────────────────────────────
        food("SEED_011", "Toor Dal (cooked)", "तूर दाल", "dal", "PAN_INDIA", 116f, 7.0f, 20.0f, 0.4f, 2.5f, 150f, "1 bowl"),
        food("SEED_012", "Chana Dal (cooked)", "चना दाल", "dal", "PAN_INDIA", 164f, 9.5f, 27.0f, 2.6f, 4.5f, 150f, "1 bowl"),
        food("SEED_013", "Moong Dal (cooked)", "मूंग दाल", "dal", "PAN_INDIA", 105f, 7.0f, 18.0f, 0.4f, 3.0f, 150f, "1 bowl"),
        food("SEED_014", "Rajma (cooked)", "राजमा", "dal", "NORTH", 127f, 8.7f, 22.8f, 0.5f, 6.4f, 150f, "1 bowl"),
        food("SEED_015", "Chole (cooked)", "छोले", "dal", "NORTH", 164f, 8.9f, 27.4f, 2.6f, 7.6f, 150f, "1 bowl"),
        food("SEED_016", "Moong Sprouts (raw)", "मूंग अंकुरित", "dal", "PAN_INDIA", 30f, 3.0f, 5.9f, 0.2f, 1.8f, 50f, "1 cup"),

        // ── VEGETABLES ───────────────────────────────────────────────
        food("SEED_017", "Spinach (palak)", "पालक", "vegetable", "PAN_INDIA", 23f, 2.9f, 3.6f, 0.4f, 2.2f, 100f, "1 cup"),
        food("SEED_018", "Tomato", "टमाटर", "vegetable", "PAN_INDIA", 18f, 0.9f, 3.9f, 0.2f, 1.2f, 100f, "1 medium"),
        food("SEED_019", "Onion", "प्याज", "vegetable", "PAN_INDIA", 40f, 1.1f, 9.3f, 0.1f, 1.7f, 80f, "1 medium"),
        food("SEED_020", "Potato (boiled)", "आलू (उबला)", "vegetable", "PAN_INDIA", 86f, 1.9f, 19.7f, 0.1f, 1.8f, 100f, "1 medium"),
        food("SEED_021", "Cauliflower (gobhi)", "गोभी", "vegetable", "PAN_INDIA", 25f, 2.0f, 4.9f, 0.3f, 2.5f, 100f, "1 cup"),
        food("SEED_022", "Brinjal (baingan)", "बैंगन", "vegetable", "PAN_INDIA", 25f, 1.0f, 5.9f, 0.2f, 3.0f, 100f, "1 cup"),
        food("SEED_023", "Okra (bhindi)", "भिंडी", "vegetable", "PAN_INDIA", 33f, 1.9f, 7.5f, 0.1f, 3.2f, 100f, "1 cup"),
        food("SEED_024", "Green Peas", "मटर", "vegetable", "PAN_INDIA", 81f, 5.4f, 14.5f, 0.4f, 5.1f, 80f, "½ cup"),
        food("SEED_025", "Carrot (gajar)", "गाजर", "vegetable", "PAN_INDIA", 41f, 0.9f, 9.6f, 0.2f, 2.8f, 80f, "1 medium"),
        food("SEED_026", "Cucumber (kheera)", "खीरा", "vegetable", "PAN_INDIA", 15f, 0.7f, 3.6f, 0.1f, 0.5f, 100f, "½ cup"),

        // ── FRUITS ───────────────────────────────────────────────────
        food("SEED_027", "Banana (kela)", "केला", "fruit", "PAN_INDIA", 89f, 1.1f, 22.8f, 0.3f, 2.6f, 120f, "1 medium"),
        food("SEED_028", "Apple (seb)", "सेब", "fruit", "PAN_INDIA", 52f, 0.3f, 13.8f, 0.2f, 2.4f, 150f, "1 medium"),
        food("SEED_029", "Mango (aam)", "आम", "fruit", "PAN_INDIA", 60f, 0.8f, 15.0f, 0.4f, 1.6f, 100f, "½ cup sliced"),
        food("SEED_030", "Guava (amrood)", "अमरूद", "fruit", "PAN_INDIA", 68f, 2.6f, 14.3f, 1.0f, 5.4f, 100f, "1 medium"),
        food("SEED_031", "Papaya (papita)", "पपीता", "fruit", "PAN_INDIA", 43f, 0.5f, 10.8f, 0.3f, 1.7f, 150f, "1 cup"),
        food("SEED_032", "Orange (santra)", "संतरा", "fruit", "PAN_INDIA", 47f, 0.9f, 11.8f, 0.1f, 2.4f, 150f, "1 medium"),
        food("SEED_033", "Watermelon (tarbooz)", "तरबूज", "fruit", "PAN_INDIA", 30f, 0.6f, 7.6f, 0.2f, 0.4f, 200f, "2 cups"),

        // ── DAIRY ────────────────────────────────────────────────────
        food("SEED_034", "Full-Fat Milk (doodh)", "दूध", "dairy", "PAN_INDIA", 61f, 3.2f, 4.7f, 3.4f, 0f, 200f, "1 glass"),
        food("SEED_035", "Curd / Yogurt (dahi)", "दही", "dairy", "PAN_INDIA", 61f, 3.4f, 4.9f, 3.3f, 0f, 150f, "¾ cup"),
        food("SEED_036", "Paneer (fresh)", "पनीर", "dairy", "PAN_INDIA", 265f, 18.3f, 3.0f, 20.8f, 0f, 80f, "4 pieces"),
        food("SEED_037", "Ghee", "घी", "dairy", "PAN_INDIA", 900f, 0f, 0f, 99.5f, 0f, 10f, "1 tsp"),
        food("SEED_038", "Butter", "मक्खन", "dairy", "PAN_INDIA", 717f, 0.9f, 0.1f, 81.1f, 0f, 10f, "1 tsp"),
        food("SEED_039", "Buttermilk (chaas)", "छाछ", "dairy", "PAN_INDIA", 40f, 3.3f, 4.8f, 1.0f, 0f, 200f, "1 glass"),

        // ── MEAT / EGG / FISH ────────────────────────────────────────
        food("SEED_040", "Chicken (boiled)", "चिकन (उबला)", "meat", "PAN_INDIA", 165f, 31.0f, 0f, 3.6f, 0f, 100f, "1 piece"),
        food("SEED_041", "Egg (whole boiled)", "अंडा (उबला)", "meat", "PAN_INDIA", 155f, 13.0f, 1.1f, 11.0f, 0f, 50f, "1 egg"),
        food("SEED_042", "Tuna (canned in water)", "टूना", "meat", "PAN_INDIA", 116f, 25.5f, 0f, 1.0f, 0f, 80f, "½ can"),

        // ── SNACKS ───────────────────────────────────────────────────
        food("SEED_043", "Samosa (fried)", "समोसा", "snack", "NORTH", 262f, 4.5f, 32.0f, 13.0f, 2.0f, 80f, "1 piece"),
        food("SEED_044", "Vada (medu)", "वड़ा", "snack", "SOUTH", 226f, 5.6f, 21.0f, 13.5f, 2.5f, 60f, "1 piece"),
        food("SEED_045", "Bhel Puri", "भेल पूरी", "snack", "WEST", 180f, 4.5f, 32.0f, 4.5f, 2.5f, 150f, "1 bowl"),
        food("SEED_046", "Roasted Peanuts (moongphali)", "मूंगफली", "snack", "PAN_INDIA", 567f, 25.8f, 16.1f, 49.2f, 8.5f, 30f, "small handful"),
        food("SEED_047", "Murmura (puffed rice)", "मुरमुरे", "snack", "PAN_INDIA", 402f, 6.3f, 88.0f, 0.5f, 1.0f, 30f, "1 cup"),

        // ── BEVERAGES ────────────────────────────────────────────────
        food("SEED_048", "Chai (with milk + sugar)", "चाय", "beverage", "PAN_INDIA", 50f, 1.5f, 8.5f, 1.5f, 0f, 150f, "1 cup"),
        food("SEED_049", "Black Coffee (no sugar)", "ब्लैक कॉफी", "beverage", "PAN_INDIA", 2f, 0.3f, 0f, 0f, 0f, 200f, "1 cup"),
        food("SEED_050", "Coconut Water (nariyal pani)", "नारियल पानी", "beverage", "PAN_INDIA", 19f, 0.7f, 3.7f, 0.2f, 1.1f, 200f, "1 glass"),

        // ── OILS ─────────────────────────────────────────────────────
        food("SEED_051", "Mustard Oil (sarson)", "सरसों का तेल", "oil", "NORTH", 884f, 0f, 0f, 100f, 0f, 5f, "1 tsp"),
        food("SEED_052", "Sunflower Oil", "सूरजमुखी तेल", "oil", "PAN_INDIA", 884f, 0f, 0f, 100f, 0f, 5f, "1 tsp"),
        food("SEED_053", "Coconut Oil (nariyal tel)", "नारियल तेल", "oil", "SOUTH", 862f, 0f, 0f, 100f, 0f, 5f, "1 tsp"),

        // ── EXTRA PAN-INDIA STAPLES ──────────────────────────────────
        food("SEED_054", "Jowar Roti (sorghum)", "ज्वार रोटी", "grain", "PAN_INDIA", 103f, 3.5f, 21.0f, 1.0f, 3.6f, 40f, "1 roti"),
        food("SEED_055", "Bajra Roti (pearl millet)", "बाजरे की रोटी", "grain", "NORTH", 97f, 3.5f, 19.5f, 1.5f, 2.5f, 40f, "1 roti"),
        food("SEED_056", "Masoor Dal (cooked)", "मसूर दाल", "dal", "PAN_INDIA", 116f, 9.0f, 20.0f, 0.4f, 3.9f, 150f, "1 bowl"),
        food("SEED_057", "Bhindi (stir-fried)", "भिंडी (तली)", "vegetable", "PAN_INDIA", 80f, 2.5f, 9.0f, 4.0f, 3.0f, 100f, "1 cup"),
        food("SEED_058", "Lassi (sweet)", "लस्सी", "dairy", "NORTH", 75f, 3.5f, 11.0f, 2.0f, 0f, 200f, "1 glass"),
        food("SEED_059", "Khichdi (rice+dal)", "खिचड़ी", "grain", "PAN_INDIA", 130f, 5.0f, 24.0f, 2.0f, 2.0f, 200f, "1 bowl"),
        food("SEED_060", "Aloo Sabzi (potato curry)", "आलू सब्जी", "vegetable", "NORTH", 105f, 2.5f, 17.0f, 3.5f, 2.5f, 150f, "1 bowl"),
        food("SEED_061", "Puri (fried bread)", "पूरी", "grain", "NORTH", 300f, 5.5f, 34.0f, 16.0f, 1.5f, 60f, "2 puris"),
        food("SEED_062", "Sevai / Vermicelli (cooked)", "सेवई", "grain", "PAN_INDIA", 150f, 3.8f, 30.0f, 1.8f, 0.5f, 150f, "1 bowl"),
        food("SEED_063", "Mixed Dal (cooked)", "मिक्स दाल", "dal", "PAN_INDIA", 120f, 8.0f, 20.5f, 0.8f, 3.5f, 150f, "1 bowl"),
        food("SEED_064", "Palak Paneer", "पालक पनीर", "dairy", "NORTH", 150f, 9.0f, 6.5f, 11.0f, 2.5f, 150f, "1 bowl"),
        food("SEED_065", "Chutney (green coriander)", "हरी चटनी", "snack", "PAN_INDIA", 50f, 1.5f, 8.0f, 1.5f, 2.0f, 30f, "2 tbsp"),

        // ── BEVERAGES (expanded) ─────────────────────────────────────
        food("SEED_066", "Masala Chai (milk+sugar)", "मसाला चाय", "beverage", "PAN_INDIA", 55f, 1.6f, 9.0f, 1.6f, 0f, 150f, "1 cup"),
        food("SEED_067", "Filter Coffee (South Indian)", "फ़िल्टर कॉफी", "beverage", "SOUTH", 52f, 1.4f, 8.5f, 1.5f, 0f, 150f, "1 cup"),
        food("SEED_068", "Cold Coffee (with milk)", "कोल्ड कॉफी", "beverage", "PAN_INDIA", 95f, 3.5f, 14.0f, 3.0f, 0f, 200f, "1 glass"),
        food("SEED_069", "Coca-Cola (regular 330ml)", "कोला", "beverage", "PAN_INDIA", 42f, 0f, 10.6f, 0f, 0f, 330f, "1 can"),
        food("SEED_070", "Limca / Lemon Soda (300ml)", "नींबू सोडा", "beverage", "PAN_INDIA", 39f, 0f, 9.6f, 0f, 0f, 300f, "1 bottle"),
        food("SEED_071", "Mango Frooti (200ml)", "मैंगो ड्रिंक", "beverage", "PAN_INDIA", 50f, 0.2f, 12.5f, 0f, 0.2f, 200f, "1 pack"),
        food("SEED_072", "Nimbu Paani (with sugar)", "नींबू पानी", "beverage", "PAN_INDIA", 25f, 0.1f, 6.5f, 0f, 0f, 200f, "1 glass"),
        food("SEED_073", "Jaljeera (with water)", "जलजीरा", "beverage", "NORTH", 20f, 0.5f, 4.5f, 0.2f, 0f, 200f, "1 glass"),
        food("SEED_074", "Rose Milk", "रोज़ मिल्क", "beverage", "SOUTH", 80f, 3.0f, 13.0f, 1.5f, 0f, 200f, "1 glass"),
        food("SEED_075", "Aam Panna (raw mango drink)", "आम पना", "beverage", "PAN_INDIA", 35f, 0.3f, 9.0f, 0.1f, 0.5f, 200f, "1 glass"),
        food("SEED_076", "Turmeric Milk (haldi doodh)", "हल्दी दूध", "beverage", "PAN_INDIA", 68f, 3.4f, 6.5f, 3.5f, 0.2f, 200f, "1 glass"),
        food("SEED_077", "Sugarcane Juice (ganne ka ras)", "गन्ने का रस", "beverage", "PAN_INDIA", 48f, 0.2f, 12.0f, 0.1f, 0f, 200f, "1 glass"),

        // ── SUBZI — NORTH INDIA ──────────────────────────────────────
        food("SEED_078", "Aloo Gobi (potato+cauliflower)", "आलू गोभी", "vegetable", "NORTH", 95f, 2.8f, 14.0f, 3.5f, 2.8f, 150f, "1 bowl"),
        food("SEED_079", "Matar Paneer (peas+paneer)", "मटर पनीर", "dairy", "NORTH", 160f, 9.5f, 11.0f, 9.5f, 3.0f, 150f, "1 bowl"),
        food("SEED_080", "Shahi Paneer", "शाही पनीर", "dairy", "NORTH", 210f, 10.0f, 9.0f, 16.0f, 1.5f, 150f, "1 bowl"),
        food("SEED_081", "Baingan Bharta (roasted brinjal)", "बैंगन भर्ता", "vegetable", "NORTH", 75f, 2.0f, 9.0f, 3.5f, 3.5f, 150f, "1 bowl"),
        food("SEED_082", "Sarson da Saag", "सरसों का साग", "vegetable", "NORTH", 65f, 4.0f, 7.5f, 2.5f, 4.0f, 150f, "1 bowl"),
        food("SEED_083", "Dal Makhani", "दाल मखनी", "dal", "NORTH", 145f, 7.5f, 19.0f, 5.0f, 4.5f, 150f, "1 bowl"),
        food("SEED_084", "Kadhi Pakora", "कढ़ी पकोड़ा", "dairy", "NORTH", 120f, 4.5f, 14.0f, 5.5f, 1.5f, 150f, "1 bowl"),
        food("SEED_085", "Aloo Methi (potato+fenugreek)", "आलू मेथी", "vegetable", "NORTH", 110f, 3.0f, 16.0f, 4.0f, 3.0f, 150f, "1 bowl"),
        food("SEED_086", "Chhole Bhature", "छोले भटूरे", "dal", "NORTH", 370f, 12.0f, 52.0f, 14.0f, 8.0f, 300f, "1 plate"),
        food("SEED_087", "Paneer Butter Masala", "पनीर बटर मसाला", "dairy", "NORTH", 225f, 11.0f, 11.0f, 17.0f, 1.5f, 150f, "1 bowl"),

        // ── SUBZI — SOUTH INDIA (Karnataka/Telugu/Malayalam) ─────────
        food("SEED_088", "Sambar (with veggies)", "सांबर", "dal", "SOUTH", 60f, 3.5f, 9.5f, 1.5f, 3.0f, 200f, "1 bowl"),
        food("SEED_089", "Rasam (pepper soup)", "रसम", "dal", "SOUTH", 30f, 1.5f, 5.0f, 0.5f, 1.0f, 200f, "1 bowl"),
        food("SEED_090", "Avial (mixed veg coconut)", "अवियल", "vegetable", "SOUTH", 95f, 2.5f, 10.0f, 5.5f, 3.5f, 150f, "1 bowl"),
        food("SEED_091", "Kootu (lentil+veg Karnataka)", "कूटू", "dal", "SOUTH", 110f, 5.5f, 15.5f, 3.0f, 4.0f, 150f, "1 bowl"),
        food("SEED_092", "Bisibelebath (rice+dal+veg)", "बिसिबेलेबाथ", "grain", "SOUTH", 145f, 5.0f, 25.0f, 3.5f, 3.0f, 200f, "1 bowl"),
        food("SEED_093", "Puliyogare (tamarind rice)", "पुलियोगरे", "grain", "SOUTH", 185f, 3.5f, 33.0f, 5.5f, 2.0f, 200f, "1 bowl"),
        food("SEED_094", "Pesarattu (moong crepe)", "पेसरट्टू", "grain", "SOUTH", 130f, 7.0f, 20.0f, 2.5f, 3.5f, 80f, "1 piece"),
        food("SEED_095", "Kerala Fish Curry", "केरल फिश करी", "meat", "SOUTH", 115f, 15.0f, 5.5f, 4.5f, 1.0f, 150f, "1 bowl"),
        food("SEED_096", "Thoran (stir-fry coconut veg)", "थोरन", "vegetable", "SOUTH", 80f, 2.0f, 8.5f, 4.5f, 3.0f, 100f, "½ cup"),
        food("SEED_097", "Vangi Bath (brinjal rice)", "वांगी भाथ", "grain", "SOUTH", 160f, 3.5f, 27.0f, 4.5f, 2.5f, 200f, "1 bowl"),
        food("SEED_098", "Gongura Pachadi (sorrel chutney)", "गोंगुरा पचड़ी", "vegetable", "SOUTH", 45f, 1.5f, 6.5f, 1.5f, 2.5f, 50f, "2 tbsp"),
        food("SEED_099", "Misal Pav (Maharashtra)", "मिसळ पाव", "dal", "WEST", 280f, 11.0f, 42.0f, 8.0f, 6.0f, 250f, "1 plate"),
        food("SEED_100", "Puran Poli", "पुरण पोळी", "grain", "WEST", 200f, 5.5f, 36.0f, 5.5f, 2.5f, 80f, "1 piece"),

        // ── SUBZI — MIXED / COMMON ───────────────────────────────────
        food("SEED_101", "Mixed Vegetable Sabzi", "मिक्स सब्जी", "vegetable", "PAN_INDIA", 85f, 3.0f, 12.0f, 3.0f, 3.5f, 150f, "1 bowl"),
        food("SEED_102", "Gobi Manchurian (dry)", "गोभी मंचूरियन", "vegetable", "PAN_INDIA", 185f, 4.5f, 25.0f, 8.0f, 2.5f, 150f, "1 plate"),
        food("SEED_103", "Paneer Tikka (grilled)", "पनीर टिक्का", "dairy", "NORTH", 180f, 12.0f, 6.5f, 12.0f, 1.0f, 100f, "4 pieces"),
        food("SEED_104", "Egg Bhurji (scrambled)", "अंडा भुर्जी", "meat", "PAN_INDIA", 185f, 13.5f, 3.0f, 13.5f, 0.5f, 100f, "2 eggs"),
        food("SEED_105", "Chicken Curry", "चिकन करी", "meat", "PAN_INDIA", 150f, 20.0f, 5.0f, 6.0f, 0.5f, 150f, "1 bowl"),
        food("SEED_106", "Mutton Curry", "मटन करी", "meat", "PAN_INDIA", 175f, 22.0f, 4.5f, 8.0f, 0.5f, 150f, "1 bowl"),
        food("SEED_107", "Fish Fry", "मछली फ्राई", "meat", "PAN_INDIA", 190f, 21.0f, 5.5f, 9.5f, 0.5f, 100f, "1 piece"),
        food("SEED_108", "Veg Biryani", "वेज बिरयानी", "grain", "PAN_INDIA", 170f, 4.5f, 30.0f, 4.5f, 2.0f, 200f, "1 bowl"),
        food("SEED_109", "Chicken Biryani", "चिकन बिरयानी", "grain", "PAN_INDIA", 210f, 14.0f, 28.0f, 5.5f, 1.5f, 250f, "1 bowl"),
        food("SEED_110", "Pav Bhaji", "पाव भाजी", "vegetable", "WEST", 265f, 7.5f, 42.0f, 8.5f, 4.5f, 300f, "1 plate"),
        food("SEED_111", "Dal Tadka", "दाल तड़का", "dal", "PAN_INDIA", 110f, 6.5f, 18.0f, 2.5f, 3.5f, 150f, "1 bowl"),
        food("SEED_112", "Jeera Aloo (cumin potato)", "जीरा आलू", "vegetable", "PAN_INDIA", 105f, 2.5f, 17.5f, 3.5f, 2.5f, 150f, "1 bowl"),
        food("SEED_113", "Lauki Sabzi (bottle gourd)", "लौकी सब्जी", "vegetable", "PAN_INDIA", 55f, 1.8f, 8.5f, 1.5f, 2.0f, 150f, "1 bowl"),
        food("SEED_114", "Tinda Sabzi (round gourd)", "टिंडा सब्जी", "vegetable", "NORTH", 52f, 1.5f, 8.0f, 1.5f, 2.0f, 150f, "1 bowl"),
        food("SEED_115", "Karela Sabzi (bitter gourd)", "करेला सब्जी", "vegetable", "PAN_INDIA", 45f, 2.0f, 7.5f, 1.0f, 3.5f, 100f, "½ cup"),
        food("SEED_116", "Arbi Sabzi (colocasia)", "अरबी सब्जी", "vegetable", "PAN_INDIA", 95f, 2.5f, 17.5f, 2.5f, 2.0f, 150f, "1 bowl"),
        food("SEED_117", "Sem Phali Sabzi (flat beans)", "सेम फली", "vegetable", "PAN_INDIA", 48f, 3.0f, 8.5f, 0.5f, 4.0f, 100f, "½ cup"),
        food("SEED_118", "Gajar Matar Sabzi (carrot+peas)", "गाजर मटर", "vegetable", "NORTH", 72f, 3.0f, 11.5f, 1.5f, 3.5f, 150f, "1 bowl"),

        // ── SWEETS / DESSERTS ────────────────────────────────────────
        food("SEED_119", "Gulab Jamun (1 piece)", "गुलाब जामुन", "snack", "PAN_INDIA", 150f, 2.5f, 30.0f, 3.5f, 0.5f, 50f, "1 piece"),
        food("SEED_120", "Rasgulla (1 piece)", "रसगुल्ला", "snack", "EAST", 106f, 2.0f, 23.0f, 1.5f, 0f, 60f, "1 piece"),
        food("SEED_121", "Halwa (suji/semolina)", "हलवा", "snack", "PAN_INDIA", 185f, 3.5f, 30.0f, 7.0f, 1.0f, 100f, "½ cup"),
        food("SEED_122", "Payasam / Kheer (rice)", "खीर", "dairy", "PAN_INDIA", 130f, 4.0f, 22.0f, 3.5f, 0.5f, 150f, "½ cup"),
        food("SEED_123", "Jalebi (2 pieces)", "जलेबी", "snack", "PAN_INDIA", 200f, 1.5f, 42.0f, 4.5f, 0.5f, 60f, "2 pieces"),

        // ── INSTANT NOODLES (Maggi & variants) ──────────────────────
        // Values based on Nestlé Maggi 2-Minute Noodles pack label (per 100g dry weight ~385 kcal)
        // Prepared weight ~200g per 70g dry serving, so per serving ~270 kcal
        food("SEED_124", "Maggi Noodles (plain, cooked)", "मैगी नूडल्स", "snack", "PAN_INDIA", 380f, 9.0f, 56.0f, 13.0f, 2.0f, 70f, "1 pack (cooked)"),
        food("SEED_125", "Maggi Noodles with Egg", "एग मैगी", "snack", "PAN_INDIA", 420f, 17.0f, 55.0f, 14.5f, 2.0f, 120f, "1 pack + 1 egg"),
        food("SEED_126", "Maggi Vegetable Noodles", "वेजिटेबल मैगी", "snack", "PAN_INDIA", 340f, 8.5f, 54.0f, 11.0f, 3.5f, 130f, "1 pack + veggies"),
        food("SEED_127", "Top Ramen Noodles (cooked)", "टॉप रामेन", "snack", "PAN_INDIA", 375f, 8.5f, 54.5f, 12.5f, 1.5f, 70f, "1 pack"),
        food("SEED_128", "Yippee Noodles (cooked)", "यिप्पी नूडल्स", "snack", "PAN_INDIA", 370f, 8.0f, 55.0f, 12.0f, 2.0f, 70f, "1 pack"),
        food("SEED_129", "Maggi Atta Noodles (whole wheat)", "मैगी आटा नूडल्स", "snack", "PAN_INDIA", 360f, 10.5f, 58.0f, 10.0f, 4.0f, 70f, "1 pack"),
        food("SEED_130", "Cup Noodles (Nissin)", "कप नूडल्स", "snack", "PAN_INDIA", 400f, 8.0f, 55.0f, 16.0f, 1.5f, 75f, "1 cup")
    )

    private fun food(
        id: String, nameEn: String, nameHi: String, category: String, region: String,
        cal: Float, pro: Float, carb: Float, fat: Float, fibre: Float,
        serving: Float, servingName: String
    ) = FoodItemEntity(
        id = id, nameEn = nameEn, nameHi = nameHi, category = category, region = region,
        caloriesPer100g = cal, proteinPer100g = pro, carbsPer100g = carb, fatPer100g = fat,
        fibrePer100g = fibre, servingSizeG = serving, servingName = servingName,
        source = "IFCT_2017_APPROX"
    )
}

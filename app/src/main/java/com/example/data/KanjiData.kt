package com.example.data

object KanjiData {

    private fun s(vararg pts: Pair<Float, Float>): KanjiStroke =
        KanjiStroke(pts.map { StrokePt(it.first, it.second) })

    // 15 real JLPT N5 Kanji with accurate normalized [0..1] stroke order polylines
    val kanjiList: List<KanjiItem> = listOf(
        KanjiItem(
            id = "kj_ichi",
            level = JlptLevel.N5,
            unit = 1,
            char = "一",
            meaning = "Satu",
            onyomi = "イチ / イツ",
            kunyomi = "ひと(つ)",
            romaji = "ichi / hitotsu",
            strokeCount = 1,
            mnemonic = "Satu garis lurus mendatar melambangkan angka satu.",
            exampleWord = "一つ",
            exampleReading = "ひとつ",
            exampleMeaning = "satu buah",
            strokes = listOf(
                s(0.14f to 0.50f, 0.86f to 0.50f)
            )
        ),
        KanjiItem(
            id = "kj_ni",
            level = JlptLevel.N5,
            unit = 1,
            char = "二",
            meaning = "Dua",
            onyomi = "ニ",
            kunyomi = "ふた(つ)",
            romaji = "ni / futatsu",
            strokeCount = 2,
            mnemonic = "Dua garis mendatar: atas pendek, bawah lebih panjang.",
            exampleWord = "二月",
            exampleReading = "にがつ",
            exampleMeaning = "bulan Februari",
            strokes = listOf(
                s(0.24f to 0.34f, 0.76f to 0.34f),
                s(0.14f to 0.68f, 0.86f to 0.68f)
            )
        ),
        KanjiItem(
            id = "kj_san",
            level = JlptLevel.N5,
            unit = 1,
            char = "三",
            meaning = "Tiga",
            onyomi = "サン",
            kunyomi = "みっ(つ)",
            romaji = "san / mittsu",
            strokeCount = 3,
            mnemonic = "Tiga garis sejajar: langit, manusia, dan bumi.",
            exampleWord = "三日",
            exampleReading = "みっか",
            exampleMeaning = "tanggal 3 / tiga hari",
            strokes = listOf(
                s(0.22f to 0.25f, 0.78f to 0.25f),
                s(0.28f to 0.50f, 0.72f to 0.50f),
                s(0.14f to 0.76f, 0.86f to 0.76f)
            )
        ),
        KanjiItem(
            id = "kj_hito",
            level = JlptLevel.N5,
            unit = 1,
            char = "人",
            meaning = "Orang / Manusia",
            onyomi = "ジン / ニン",
            kunyomi = "ひと",
            romaji = "jin / nin / hito",
            strokeCount = 2,
            mnemonic = "Dua orang yang saling menopang membentuk siluet berdiri.",
            exampleWord = "日本人",
            exampleReading = "にほんじん",
            exampleMeaning = "orang Jepang",
            strokes = listOf(
                s(0.50f to 0.16f, 0.44f to 0.45f, 0.28f to 0.72f, 0.16f to 0.86f),
                s(0.46f to 0.40f, 0.62f to 0.64f, 0.84f to 0.86f)
            )
        ),
        KanjiItem(
            id = "kj_kuchi",
            level = JlptLevel.N5,
            unit = 1,
            char = "口",
            meaning = "Mulut / Pintu",
            onyomi = "コウ / ク",
            kunyomi = "くち",
            romaji = "kou / kuchi",
            strokeCount = 3,
            mnemonic = "Bentuk kotak menyerupai mulut yang terbuka.",
            exampleWord = "出口",
            exampleReading = "でぐち",
            exampleMeaning = "pintu keluar",
            strokes = listOf(
                s(0.22f to 0.24f, 0.22f to 0.78f),
                s(0.22f to 0.24f, 0.78f to 0.24f, 0.78f to 0.78f),
                s(0.22f to 0.78f, 0.78f to 0.78f)
            )
        ),
        KanjiItem(
            id = "kj_hi",
            level = JlptLevel.N5,
            unit = 1,
            char = "日",
            meaning = "Hari / Matahari",
            onyomi = "ニチ / ジツ",
            kunyomi = "ひ / か",
            romaji = "nichi / hi",
            strokeCount = 4,
            mnemonic = "Awalnya lingkaran matahari dengan titik di tengah.",
            exampleWord = "毎日",
            exampleReading = "まいにち",
            exampleMeaning = "setiap hari",
            strokes = listOf(
                s(0.26f to 0.18f, 0.26f to 0.84f),
                s(0.26f to 0.18f, 0.74f to 0.18f, 0.74f to 0.84f),
                s(0.26f to 0.50f, 0.74f to 0.50f),
                s(0.26f to 0.82f, 0.74f to 0.82f)
            )
        ),
        KanjiItem(
            id = "kj_tsuki",
            level = JlptLevel.N5,
            unit = 1,
            char = "月",
            meaning = "Bulan",
            onyomi = "ゲツ / ガツ",
            kunyomi = "つき",
            romaji = "getsu / tsuki",
            strokeCount = 4,
            mnemonic = "Bentuk bulan sabit yang ramping dengan dua garis di dalam.",
            exampleWord = "月曜日",
            exampleReading = "げつようび",
            exampleMeaning = "hari Senin",
            strokes = listOf(
                s(0.32f to 0.16f, 0.32f to 0.55f, 0.28f to 0.72f, 0.18f to 0.86f),
                s(0.32f to 0.18f, 0.70f to 0.18f, 0.70f to 0.82f, 0.58f to 0.78f),
                s(0.32f to 0.40f, 0.70f to 0.40f),
                s(0.31f to 0.60f, 0.70f to 0.60f)
            )
        ),
        KanjiItem(
            id = "kj_yama",
            level = JlptLevel.N5,
            unit = 1,
            char = "山",
            meaning = "Gunung",
            onyomi = "サン",
            kunyomi = "やま",
            romaji = "san / yama",
            strokeCount = 3,
            mnemonic = "Tiga puncak gunung dengan puncak tengah paling tinggi.",
            exampleWord = "富士山",
            exampleReading = "ふじさん",
            exampleMeaning = "Gunung Fuji",
            strokes = listOf(
                s(0.50f to 0.16f, 0.50f to 0.78f),
                s(0.20f to 0.40f, 0.20f to 0.80f, 0.80f to 0.78f),
                s(0.80f to 0.38f, 0.80f to 0.84f)
            )
        ),
        KanjiItem(
            id = "kj_kawa",
            level = JlptLevel.N5,
            unit = 1,
            char = "川",
            meaning = "Sungai",
            onyomi = "セン",
            kunyomi = "かわ",
            romaji = "sen / kawa",
            strokeCount = 3,
            mnemonic = "Tiga aliran air yang mengalir turun membentuk sungai.",
            exampleWord = "小川",
            exampleReading = "おがわ",
            exampleMeaning = "sungai kecil",
            strokes = listOf(
                s(0.28f to 0.22f, 0.28f to 0.58f, 0.20f to 0.84f),
                s(0.51f to 0.20f, 0.51f to 0.74f),
                s(0.76f to 0.16f, 0.76f to 0.86f)
            )
        ),
        KanjiItem(
            id = "kj_ki",
            level = JlptLevel.N5,
            unit = 1,
            char = "木",
            meaning = "Pohon / Kayu",
            onyomi = "モク / ボク",
            kunyomi = "き / こ",
            romaji = "moku / ki",
            strokeCount = 4,
            mnemonic = "Batang pohon tegak, dahan mendatar, dan akar ke kiri-kanan.",
            exampleWord = "木曜日",
            exampleReading = "もくようび",
            exampleMeaning = "hari Kamis",
            strokes = listOf(
                s(0.18f to 0.36f, 0.82f to 0.36f),
                s(0.50f to 0.14f, 0.50f to 0.88f),
                s(0.49f to 0.38f, 0.34f to 0.62f, 0.18f to 0.78f),
                s(0.51f to 0.38f, 0.66f to 0.62f, 0.84f to 0.78f)
            )
        ),
        KanjiItem(
            id = "kj_ka",
            level = JlptLevel.N5,
            unit = 1,
            char = "火",
            meaning = "Api",
            onyomi = "カ",
            kunyomi = "ひ / ほ",
            romaji = "ka / hi",
            strokeCount = 4,
            mnemonic = "Percikan api di kiri-kanan di sekitar kobaran tengah.",
            exampleWord = "火曜日",
            exampleReading = "かようび",
            exampleMeaning = "hari Selasa",
            strokes = listOf(
                s(0.24f to 0.34f, 0.30f to 0.50f),
                s(0.78f to 0.28f, 0.66f to 0.48f),
                s(0.50f to 0.16f, 0.48f to 0.48f, 0.34f to 0.72f, 0.18f to 0.86f),
                s(0.48f to 0.48f, 0.64f to 0.70f, 0.84f to 0.86f)
            )
        ),
        KanjiItem(
            id = "kj_mizu",
            level = JlptLevel.N5,
            unit = 1,
            char = "水",
            meaning = "Air",
            onyomi = "スイ",
            kunyomi = "みず",
            romaji = "sui / mizu",
            strokeCount = 4,
            mnemonic = "Aliran air di tengah dengan riak di kiri dan kanan.",
            exampleWord = "水曜日",
            exampleReading = "すいようび",
            exampleMeaning = "hari Rabu",
            strokes = listOf(
                s(0.50f to 0.14f, 0.50f to 0.84f, 0.40f to 0.78f),
                s(0.18f to 0.40f, 0.38f to 0.40f, 0.18f to 0.74f),
                s(0.78f to 0.28f, 0.58f to 0.48f),
                s(0.54f to 0.44f, 0.70f to 0.66f, 0.84f to 0.78f)
            )
        ),
        KanjiItem(
            id = "kj_tsuchi",
            level = JlptLevel.N5,
            unit = 1,
            char = "土",
            meaning = "Tanah",
            onyomi = "ド / ト",
            kunyomi = "つち",
            romaji = "do / tsuchi",
            strokeCount = 3,
            mnemonic = "Tunas yang tumbuh di atas permukaan tanah.",
            exampleWord = "土曜日",
            exampleReading = "どようび",
            exampleMeaning = "hari Sabtu",
            strokes = listOf(
                s(0.24f to 0.46f, 0.76f to 0.46f),
                s(0.50f to 0.16f, 0.50f to 0.82f),
                s(0.14f to 0.82f, 0.86f to 0.82f)
            )
        ),
        KanjiItem(
            id = "kj_dai",
            level = JlptLevel.N5,
            unit = 1,
            char = "大",
            meaning = "Besar",
            onyomi = "ダイ / タイ",
            kunyomi = "おお(きい)",
            romaji = "dai / ookii",
            strokeCount = 3,
            mnemonic = "Seseorang yang merentangkan kedua tangan untuk menunjukkan besar.",
            exampleWord = "大学",
            exampleReading = "だいがく",
            exampleMeaning = "universitas",
            strokes = listOf(
                s(0.16f to 0.38f, 0.84f to 0.38f),
                s(0.50f to 0.14f, 0.46f to 0.48f, 0.32f to 0.72f, 0.16f to 0.86f),
                s(0.49f to 0.40f, 0.64f to 0.66f, 0.84f to 0.86f)
            )
        ),
        KanjiItem(
            id = "kj_gaku",
            level = JlptLevel.N5,
            unit = 1,
            char = "学",
            meaning = "Belajar / Ilmu",
            onyomi = "ガク",
            kunyomi = "まな(ぶ)",
            romaji = "gaku / manabu",
            strokeCount = 8,
            mnemonic = "Anak (子) di bawah atap sekolah yang sedang menuntut ilmu.",
            exampleWord = "学生",
            exampleReading = "がくせい",
            exampleMeaning = "pelajar / mahasiswa",
            strokes = listOf(
                s(0.28f to 0.14f, 0.34f to 0.25f),
                s(0.47f to 0.12f, 0.50f to 0.24f),
                s(0.72f to 0.13f, 0.62f to 0.28f),
                s(0.18f to 0.32f, 0.18f to 0.45f),
                s(0.18f to 0.32f, 0.82f to 0.32f, 0.75f to 0.43f),
                s(0.32f to 0.46f, 0.68f to 0.46f, 0.50f to 0.60f),
                s(0.50f to 0.58f, 0.52f to 0.86f, 0.42f to 0.82f),
                s(0.16f to 0.68f, 0.84f to 0.68f)
            )
        )
    )
}

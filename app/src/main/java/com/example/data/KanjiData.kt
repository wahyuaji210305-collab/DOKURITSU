package com.example.data

object KanjiData {

    internal fun s(vararg pts: Pair<Float, Float>): KanjiStroke =
        KanjiStroke(pts.map { StrokePt(it.first, it.second) })

    // 28 Kanji from Minna no Nihongo I partitioned uniquely: N5 Unit 1 (15) & N5 Unit 2 (13)
    val minna1Kanji: List<KanjiItem> = listOf(
        KanjiItem("kj_ichi", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 1, "一", "Satu", "イチ / イツ", "ひと(つ)", "ichi / hitotsu", 1,
            "Satu garis lurus mendatar melambangkan angka satu.", "一つ", "ひとつ", "satu buah",
            listOf(s(0.14f to 0.50f, 0.86f to 0.50f))),
        KanjiItem("kj_ni", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 1, "二", "Dua", "ニ", "ふた(つ)", "ni / futatsu", 2,
            "Dua garis mendatar: atas pendek, bawah panjang.", "二月", "にがつ", "bulan Februari",
            listOf(s(0.24f to 0.34f, 0.76f to 0.34f), s(0.14f to 0.68f, 0.86f to 0.68f))),
        KanjiItem("kj_san", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 1, "三", "Tiga", "サン", "みっ(つ)", "san / mittsu", 3,
            "Tiga garis sejajar: langit, manusia, bumi.", "三日", "みっか", "tanggal 3 / tiga hari",
            listOf(s(0.22f to 0.25f, 0.78f to 0.25f), s(0.28f to 0.50f, 0.72f to 0.50f), s(0.14f to 0.76f, 0.86f to 0.76f))),
        KanjiItem("kj_yon", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 1, "四", "Empat", "シ", "よん / よっ(つ)", "yon / shi", 5,
            "Kotak bingkai luar, dua garis dalam, lalu tutup bawah.", "四月", "しがつ", "bulan April",
            listOf(
                s(0.18f to 0.24f, 0.22f to 0.78f),
                s(0.18f to 0.24f, 0.82f to 0.24f, 0.78f to 0.78f),
                s(0.41f to 0.24f, 0.39f to 0.44f, 0.30f to 0.60f),
                s(0.58f to 0.24f, 0.58f to 0.54f, 0.70f to 0.56f),
                s(0.22f to 0.76f, 0.78f to 0.76f)
            )),
        KanjiItem("kj_go", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 1, "五", "Lima", "ゴ", "いつ(つ)", "go / itsutsu", 4,
            "Atas mendatar, miring turun, siku kanan, tutup bawah.", "五円", "ごえん", "5 yen",
            listOf(
                s(0.22f to 0.22f, 0.78f to 0.22f),
                s(0.49f to 0.22f, 0.38f to 0.78f),
                s(0.28f to 0.48f, 0.68f to 0.48f, 0.66f to 0.78f),
                s(0.14f to 0.78f, 0.86f to 0.78f)
            )),
        KanjiItem("kj_roku", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 1, "六", "Enam", "ロク", "むっ(つ)", "roku / muttsu", 4,
            "Titik atas, atap mendatar, dua kaki ke kiri-kanan.", "六時", "ろくじ", "pukul enam",
            listOf(
                s(0.50f to 0.16f, 0.50f to 0.31f),
                s(0.16f to 0.36f, 0.84f to 0.36f),
                s(0.38f to 0.52f, 0.20f to 0.80f),
                s(0.62f to 0.52f, 0.80f to 0.80f)
            )),
        KanjiItem("kj_nana", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 1, "七", "Tujuh", "シチ", "なな(つ)", "nana / shichi", 2,
            "Garis mendatar agak naik lalu kait L melengkung.", "七日", "なのか", "tanggal 7 / tujuh hari",
            listOf(
                s(0.16f to 0.46f, 0.82f to 0.34f),
                s(0.44f to 0.16f, 0.44f to 0.72f, 0.50f to 0.80f, 0.78f to 0.80f, 0.80f to 0.68f)
            )),
        KanjiItem("kj_hachi", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 1, "八", "Delapan", "ハチ", "やっ(つ)", "hachi / yattsu", 2,
            "Dua garis miring terbuka ke bawah seperti angka delapan.", "八月", "はちがつ", "bulan Agustus",
            listOf(
                s(0.38f to 0.36f, 0.28f to 0.62f, 0.14f to 0.80f),
                s(0.56f to 0.22f, 0.66f to 0.56f, 0.86f to 0.80f)
            )),
        KanjiItem("kj_kyuu", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 1, "九", "Sembilan", "キュウ / ク", "ここの(つ)", "kyuu / kokonotsu", 2,
            "Coretan miring kiri dulu, lalu garis siku naik di ujung.", "九時", "くじ", "pukul sembilan",
            listOf(
                s(0.44f to 0.16f, 0.38f to 0.54f, 0.26f to 0.74f, 0.14f to 0.84f),
                s(0.16f to 0.38f, 0.66f to 0.34f, 0.64f to 0.70f, 0.70f to 0.80f, 0.86f to 0.80f, 0.86f to 0.66f)
            )),
        KanjiItem("kj_juu", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 1, "十", "Sepuluh", "ジュウ", "とお", "juu / too", 2,
            "Mendatar kiri ke kanan dahulu, baru tegak atas ke bawah.", "十円", "じゅうえん", "10 yen",
            listOf(s(0.14f to 0.48f, 0.86f to 0.48f), s(0.50f to 0.14f, 0.50f to 0.86f))),
        KanjiItem("kj_hyaku", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 2, "百", "Seratus", "ヒャク", "もも", "hyaku", 6,
            "Atap satu di atas kanji 白 (putih).", "百円", "ひゃくえん", "100 yen",
            listOf(
                s(0.16f to 0.20f, 0.84f to 0.20f),
                s(0.48f to 0.20f, 0.42f to 0.38f),
                s(0.26f to 0.38f, 0.26f to 0.84f),
                s(0.26f to 0.38f, 0.74f to 0.38f, 0.74f to 0.84f),
                s(0.26f to 0.60f, 0.74f to 0.60f),
                s(0.26f to 0.82f, 0.74f to 0.82f)
            )),
        KanjiItem("kj_sen", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 2, "千", "Seribu", "セン", "ち", "sen", 3,
            "Goresan pendek miring di atas, lalu salib 十.", "千円", "せんえん", "1.000 yen",
            listOf(
                s(0.68f to 0.16f, 0.46f to 0.24f, 0.24f to 0.28f),
                s(0.14f to 0.50f, 0.86f to 0.50f),
                s(0.50f to 0.24f, 0.50f to 0.86f)
            )),
        KanjiItem("kj_man", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 2, "万", "Sepuluh ribu", "マン / バン", "よろず", "man", 3,
            "Atas mendatar, lengkung kanan bawah, lalu miring kiri.", "一万円", "いちまんえん", "10.000 yen",
            listOf(
                s(0.14f to 0.22f, 0.86f to 0.22f),
                s(0.46f to 0.42f, 0.74f to 0.42f, 0.70f to 0.74f, 0.62f to 0.84f, 0.52f to 0.78f),
                s(0.46f to 0.22f, 0.40f to 0.56f, 0.20f to 0.82f)
            )),
        KanjiItem("kj_en", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 2, "円", "Yen / Bulat", "エン", "まる(い)", "en / marui", 4,
            "Bingkai 冂, garis tengah vertikal, lalu tutup tengah.", "千円", "せんえん", "seribu yen",
            listOf(
                s(0.20f to 0.20f, 0.20f to 0.84f),
                s(0.20f to 0.20f, 0.80f to 0.20f, 0.80f to 0.84f, 0.68f to 0.76f),
                s(0.50f to 0.20f, 0.50f to 0.50f),
                s(0.20f to 0.50f, 0.80f to 0.50f)
            )),
        KanjiItem("kj_hi", JlptLevel.N5, 1, MinnaVolume.MINNA_1, 4, "日", "Hari / Matahari", "ニチ / ジツ", "ひ / か", "nichi / hi", 4,
            "Bingkai kiri, atas-kanan, tengah mendatar, tutup bawah.", "毎日", "まいにち", "setiap hari",
            listOf(
                s(0.26f to 0.18f, 0.26f to 0.84f),
                s(0.26f to 0.18f, 0.74f to 0.18f, 0.74f to 0.84f),
                s(0.26f to 0.50f, 0.74f to 0.50f),
                s(0.26f to 0.82f, 0.74f to 0.82f)
            )),
        KanjiItem("kj_tsuki", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 4, "月", "Bulan", "ゲツ / ガツ", "つき", "getsu / tsuki", 4,
            "Bulan sabit ramping dengan dua garis di tengah.", "月曜日", "げつようび", "hari Senin",
            listOf(
                s(0.32f to 0.16f, 0.32f to 0.55f, 0.28f to 0.72f, 0.18f to 0.86f),
                s(0.32f to 0.18f, 0.70f to 0.18f, 0.70f to 0.82f, 0.58f to 0.78f),
                s(0.32f to 0.40f, 0.70f to 0.40f),
                s(0.31f to 0.60f, 0.70f to 0.60f)
            )),
        KanjiItem("kj_ka", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 4, "火", "Api", "カ", "ひ / ほ", "ka / hi", 4,
            "Dua percikan di kiri-kanan dulu, lalu kobaran tengah.", "火曜日", "かようび", "hari Selasa",
            listOf(
                s(0.24f to 0.34f, 0.30f to 0.50f),
                s(0.78f to 0.28f, 0.66f to 0.48f),
                s(0.50f to 0.16f, 0.48f to 0.48f, 0.34f to 0.72f, 0.18f to 0.86f),
                s(0.48f to 0.48f, 0.64f to 0.70f, 0.84f to 0.86f)
            )),
        KanjiItem("kj_mizu", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 4, "水", "Air", "スイ", "みず", "sui / mizu", 4,
            "Aliran tengah berkait, riak kiri, lalu dua coretan kanan.", "水曜日", "すいようび", "hari Rabu",
            listOf(
                s(0.50f to 0.14f, 0.50f to 0.84f, 0.40f to 0.78f),
                s(0.18f to 0.40f, 0.38f to 0.40f, 0.18f to 0.74f),
                s(0.78f to 0.28f, 0.58f to 0.48f),
                s(0.54f to 0.44f, 0.70f to 0.66f, 0.84f to 0.78f)
            )),
        KanjiItem("kj_ki", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 4, "木", "Pohon / Kayu", "モク / ボク", "き", "moku / ki", 4,
            "Dahan mendatar, batang tegak, lalu akar kiri dan kanan.", "木曜日", "もくようび", "hari Kamis",
            listOf(
                s(0.18f to 0.36f, 0.82f to 0.36f),
                s(0.50f to 0.14f, 0.50f to 0.88f),
                s(0.49f to 0.38f, 0.34f to 0.62f, 0.18f to 0.78f),
                s(0.51f to 0.38f, 0.66f to 0.62f, 0.84f to 0.78f)
            )),
        KanjiItem("kj_kin", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 4, "金", "Emas / Uang", "キン / コン", "かね", "kin / kane", 8,
            "Atap segitiga di atas, tiga garis, tiang tengah, butir emas, tutup dasar.", "金曜日", "きんようび", "hari Jumat",
            listOf(
                s(0.50f to 0.12f, 0.34f to 0.30f, 0.14f to 0.46f),
                s(0.50f to 0.12f, 0.66f to 0.30f, 0.86f to 0.46f),
                s(0.32f to 0.40f, 0.68f to 0.40f),
                s(0.24f to 0.56f, 0.76f to 0.56f),
                s(0.50f to 0.40f, 0.50f to 0.82f),
                s(0.30f to 0.64f, 0.36f to 0.76f),
                s(0.70f to 0.64f, 0.62f to 0.76f),
                s(0.16f to 0.82f, 0.84f to 0.82f)
            )),
        KanjiItem("kj_tsuchi", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 4, "土", "Tanah", "ド / ト", "つち", "do / tsuchi", 3,
            "Garis tengah pendek, tiang tegak, dasar panjang.", "土曜日", "どようび", "hari Sabtu",
            listOf(
                s(0.24f to 0.46f, 0.76f to 0.46f),
                s(0.50f to 0.16f, 0.50f to 0.82f),
                s(0.14f to 0.82f, 0.86f to 0.82f)
            )),
        KanjiItem("kj_yama", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 5, "山", "Gunung", "サン", "やま", "san / yama", 3,
            "Puncak tengah dulu, lalu dinding kiri-bawah, lalu dinding kanan.", "富士山", "ふじさん", "Gunung Fuji",
            listOf(
                s(0.50f to 0.16f, 0.50f to 0.78f),
                s(0.20f to 0.40f, 0.20f to 0.80f, 0.80f to 0.78f),
                s(0.80f to 0.38f, 0.80f to 0.84f)
            )),
        KanjiItem("kj_kawa", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 5, "川", "Sungai", "セン", "かわ", "sen / kawa", 3,
            "Tiga aliran sungai dari kiri ke kanan.", "小川", "おがわ", "sungai kecil",
            listOf(
                s(0.28f to 0.22f, 0.28f to 0.58f, 0.20f to 0.84f),
                s(0.51f to 0.20f, 0.51f to 0.74f),
                s(0.76f to 0.16f, 0.76f to 0.86f)
            )),
        KanjiItem("kj_ta", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 5, "田", "Sawah", "デン", "た", "den / ta", 5,
            "Bingkai luar, pematang tengah mendatar, tegak, lalu tutup bawah.", "田中さん", "たなかさん", "Sdr. Tanaka",
            listOf(
                s(0.20f to 0.22f, 0.20f to 0.82f),
                s(0.20f to 0.22f, 0.80f to 0.22f, 0.80f to 0.82f),
                s(0.50f to 0.22f, 0.50f to 0.80f),
                s(0.20f to 0.52f, 0.80f to 0.52f),
                s(0.20f to 0.80f, 0.80f to 0.80f)
            )),
        KanjiItem("kj_hito", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 1, "人", "Orang", "ジン / ニン", "ひと", "jin / hito", 2,
            "Coretan miring kiri dulu, lalu penopang kanan.", "日本人", "にほんじん", "orang Jepang",
            listOf(
                s(0.50f to 0.16f, 0.44f to 0.45f, 0.28f to 0.72f, 0.16f to 0.86f),
                s(0.46f to 0.40f, 0.62f to 0.64f, 0.84f to 0.86f)
            )),
        KanjiItem("kj_kuchi", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 6, "口", "Mulut / Pintu", "コウ / ク", "くち", "kuchi", 3,
            "Kiri turun, atas-kanan siku, lalu tutup dasar.", "出口", "でぐち", "pintu keluar",
            listOf(
                s(0.22f to 0.24f, 0.22f to 0.78f),
                s(0.22f to 0.24f, 0.78f to 0.24f, 0.78f to 0.78f),
                s(0.22f to 0.78f, 0.78f to 0.78f)
            )),
        KanjiItem("kj_me", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 6, "目", "Mata", "モク", "め", "moku / me", 5,
            "Bingkai tegak, dua garis dalam, lalu tutup bawah.", "一目", "ひとめ", "sekilas pandang",
            listOf(
                s(0.28f to 0.16f, 0.28f to 0.86f),
                s(0.28f to 0.16f, 0.72f to 0.16f, 0.72f to 0.86f),
                s(0.28f to 0.38f, 0.72f to 0.38f),
                s(0.28f to 0.60f, 0.72f to 0.60f),
                s(0.28f to 0.84f, 0.72f to 0.84f)
            )),
        KanjiItem("kj_te", JlptLevel.N5, 2, MinnaVolume.MINNA_1, 6, "手", "Tangan", "シュ", "て", "shu / te", 4,
            "Topi miring di atas, dua garis mendatar, lalu jari tengah berkait.", "手紙", "てがみ", "surat",
            listOf(
                s(0.72f to 0.16f, 0.48f to 0.24f, 0.24f to 0.28f),
                s(0.22f to 0.44f, 0.78f to 0.44f),
                s(0.14f to 0.62f, 0.86f to 0.62f),
                s(0.49f to 0.24f, 0.52f to 0.84f, 0.40f to 0.78f)
            ))
    )

    // Combined full catalog of 68 unique kanji (50 Minna I & II + 18 N3-N1) with zero overlap across units
    val kanjiList: List<KanjiItem> by lazy {
        minna1Kanji + KanjiDataPart2.minna2Kanji + KanjiDataUpper.upperKanji
    }

    fun kanjiFor(level: JlptLevel?, unit: Int? = null): List<KanjiItem> =
        kanjiList.filter { (level == null || it.level == level) && (unit == null || it.unit == unit) }

    fun availableUnitsFor(level: JlptLevel): List<Int> =
        kanjiList.filter { it.level == level }.map { it.unit }.distinct().sorted()
}

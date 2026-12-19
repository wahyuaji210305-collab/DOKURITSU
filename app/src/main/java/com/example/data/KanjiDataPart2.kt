package com.example.data

import com.example.data.KanjiData.s

object KanjiDataPart2 {

    // 22 additional Kanji from Minna no Nihongo I (lanjutan) & II with exact kakijun stroke order
    val minna2Kanji: List<KanjiItem> = listOf(
        KanjiItem("kj_dai", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 26, "大", "Besar", "ダイ / タイ", "おお(きい)", "dai / ookii", 3,
            "Garis mendatar, miring kiri dari atas, lalu kaki kanan.", "大学", "だいがく", "universitas",
            listOf(
                s(0.16f to 0.38f, 0.84f to 0.38f),
                s(0.50f to 0.14f, 0.46f to 0.48f, 0.32f to 0.72f, 0.16f to 0.86f),
                s(0.49f to 0.40f, 0.64f to 0.66f, 0.84f to 0.86f)
            )),
        KanjiItem("kj_shou", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 26, "小", "Kecil", "ショウ", "ちい(さい)", "shou / chiisai", 3,
            "Tiang tengah berkait dulu, baru titik kiri dan kanan.", "小学校", "しょうがっこう", "sekolah dasar",
            listOf(
                s(0.50f to 0.16f, 0.50f to 0.82f, 0.38f to 0.74f),
                s(0.30f to 0.42f, 0.16f to 0.66f),
                s(0.70f to 0.42f, 0.84f to 0.66f)
            )),
        KanjiItem("kj_chuu", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 26, "中", "Tengah / Dalam", "チュウ", "なか", "chuu / naka", 4,
            "Kotak 口 mendatar terlebih dulu, terakhir tiang tengah membelah.", "一日中", "いちにちじゅう", "sepanjang hari",
            listOf(
                s(0.18f to 0.32f, 0.22f to 0.64f),
                s(0.18f to 0.32f, 0.82f to 0.32f, 0.78f to 0.64f),
                s(0.22f to 0.62f, 0.78f to 0.62f),
                s(0.50f to 0.12f, 0.50f to 0.88f)
            )),
        KanjiItem("kj_ue", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 27, "上", "Atas", "ジョウ", "うえ / あ(がる)", "ue / ageru", 3,
            "Tiang tengah dulu, cabang kecil ke kanan, terakhir dasar.", "上手", "じょうず", "mahir / pandai",
            listOf(
                s(0.46f to 0.16f, 0.46f to 0.82f),
                s(0.46f to 0.44f, 0.78f to 0.44f),
                s(0.14f to 0.82f, 0.86f to 0.82f)
            )),
        KanjiItem("kj_shita", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 27, "下", "Bawah", "カ / ゲ", "した / さ(がる)", "shita / sagaru", 3,
            "Garis atap atas dulu, tiang tengah, lalu titik kanan.", "地下", "ちか", "bawah tanah",
            listOf(
                s(0.14f to 0.20f, 0.86f to 0.20f),
                s(0.48f to 0.20f, 0.48f to 0.86f),
                s(0.50f to 0.44f, 0.76f to 0.60f)
            )),
        KanjiItem("kj_hidari", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 28, "左", "Kiri", "サ", "ひだり", "hidari", 5,
            "Aturan Minna: mendatar dulu, lalu miring kiri, lalu エ (kayu tukang).", "左側", "ひだりがわ", "sisi kiri",
            listOf(
                s(0.16f to 0.30f, 0.84f to 0.30f),
                s(0.48f to 0.16f, 0.38f to 0.52f, 0.16f to 0.80f),
                s(0.38f to 0.56f, 0.78f to 0.56f),
                s(0.58f to 0.56f, 0.58f to 0.82f),
                s(0.30f to 0.82f, 0.86f to 0.82f)
            )),
        KanjiItem("kj_migi", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 28, "右", "Kanan", "ウ / ユウ", "みぎ", "migi", 5,
            "Aturan Minna: miring kiri dulu, baru mendatar, lalu 口 (mulut).", "右側", "みぎがわ", "sisi kanan",
            listOf(
                s(0.48f to 0.16f, 0.36f to 0.48f, 0.16f to 0.72f),
                s(0.16f to 0.34f, 0.84f to 0.34f),
                s(0.38f to 0.54f, 0.38f to 0.84f),
                s(0.38f to 0.54f, 0.78f to 0.54f, 0.78f to 0.84f),
                s(0.38f to 0.82f, 0.78f to 0.82f)
            )),
        KanjiItem("kj_hon", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 29, "本", "Buku / Asal", "ホン", "もと", "hon / moto", 5,
            "Kanji 木 (pohon) ditambah garis akar pendek di bagian bawah.", "日本語", "にほんご", "bahasa Jepang",
            listOf(
                s(0.18f to 0.34f, 0.82f to 0.34f),
                s(0.50f to 0.14f, 0.50f to 0.88f),
                s(0.49f to 0.36f, 0.32f to 0.62f, 0.16f to 0.76f),
                s(0.51f to 0.36f, 0.68f to 0.62f, 0.84f to 0.76f),
                s(0.30f to 0.70f, 0.70f to 0.70f)
            )),
        KanjiItem("kj_nen", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 30, "年", "Tahun", "ネン", "とし", "nen / toshi", 6,
            "Tiga langkah atas, garis kecil kiri, lantai dasar, lalu tiang tengah.", "今年", "ことし", "tahun ini",
            listOf(
                s(0.38f to 0.14f, 0.28f to 0.32f, 0.18f to 0.44f),
                s(0.32f to 0.28f, 0.80f to 0.28f),
                s(0.30f to 0.48f, 0.78f to 0.48f),
                s(0.30f to 0.48f, 0.30f to 0.68f),
                s(0.14f to 0.68f, 0.86f to 0.68f),
                s(0.54f to 0.28f, 0.54f to 0.88f)
            )),
        KanjiItem("kj_ko", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 31, "子", "Anak", "シ / ス", "こ", "ko", 3,
            "Kepala melengkung, badan berkait, terakhir kedua tangan mendatar.", "子供", "こども", "anak-anak",
            listOf(
                s(0.24f to 0.20f, 0.74f to 0.20f, 0.50f to 0.40f),
                s(0.50f to 0.38f, 0.52f to 0.84f, 0.38f to 0.78f),
                s(0.14f to 0.54f, 0.86f to 0.54f)
            )),
        KanjiItem("kj_onna", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 32, "女", "Perempuan", "ジョ / ニョ", "おんな", "onna", 3,
            "Goresan L miring, silang kanan ke kiri bawah, terakhir mendatar.", "女性", "じょせい", "wanita",
            listOf(
                s(0.46f to 0.16f, 0.34f to 0.54f, 0.74f to 0.84f),
                s(0.68f to 0.40f, 0.50f to 0.66f, 0.22f to 0.84f),
                s(0.14f to 0.42f, 0.86f to 0.42f)
            )),
        KanjiItem("kj_otoko", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 32, "男", "Laki-laki", "ダン / ナン", "おとこ", "otoko", 7,
            "Sawah 田 (5 coretan) di atas Tenaga 力 (2 coretan).", "男性", "だんせい", "pria",
            listOf(
                s(0.26f to 0.14f, 0.26f to 0.46f),
                s(0.26f to 0.14f, 0.74f to 0.14f, 0.74f to 0.46f),
                s(0.50f to 0.14f, 0.50f to 0.44f),
                s(0.26f to 0.30f, 0.74f to 0.30f),
                s(0.26f to 0.44f, 0.74f to 0.44f),
                s(0.22f to 0.60f, 0.78f to 0.60f, 0.72f to 0.82f, 0.60f to 0.78f),
                s(0.50f to 0.48f, 0.40f to 0.70f, 0.20f to 0.88f)
            )),
        KanjiItem("kj_chikara", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 33, "力", "Tenaga", "リョク / リキ", "ちから", "chikara", 2,
            "Garis siku kanan berkait dulu, baru garis miring memotong.", "努力", "どりょく", "usaha / kerja keras",
            listOf(
                s(0.18f to 0.34f, 0.78f to 0.34f, 0.72f to 0.78f, 0.56f to 0.74f),
                s(0.48f to 0.14f, 0.40f to 0.56f, 0.18f to 0.84f)
            )),
        KanjiItem("kj_yasu", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 34, "休", "Istirahat", "キュウ", "やす(む)", "yasumu", 6,
            "Radikal Orang 亻 (2) di kiri + Pohon 木 (4) di kanan.", "休み", "やすみ", "libur / istirahat",
            listOf(
                s(0.32f to 0.16f, 0.22f to 0.38f, 0.12f to 0.56f),
                s(0.24f to 0.38f, 0.24f to 0.86f),
                s(0.40f to 0.38f, 0.86f to 0.38f),
                s(0.62f to 0.14f, 0.62f to 0.86f),
                s(0.61f to 0.40f, 0.48f to 0.62f, 0.36f to 0.76f),
                s(0.63f to 0.40f, 0.76f to 0.62f, 0.88f to 0.76f)
            )),
        KanjiItem("kj_miru", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 35, "見", "Melihat", "ケン", "み(る)", "miru", 7,
            "Mata 目 (5 coretan) berdiri di atas dua kaki 儿 (2 coretan).", "見学", "けんがく", "kunjungan belajar",
            listOf(
                s(0.30f to 0.14f, 0.30f to 0.58f),
                s(0.30f to 0.14f, 0.70f to 0.14f, 0.70f to 0.58f),
                s(0.30f to 0.28f, 0.70f to 0.28f),
                s(0.30f to 0.42f, 0.70f to 0.42f),
                s(0.30f to 0.56f, 0.70f to 0.56f),
                s(0.42f to 0.58f, 0.34f to 0.76f, 0.18f to 0.86f),
                s(0.58f to 0.58f, 0.58f to 0.80f, 0.66f to 0.84f, 0.84f to 0.84f, 0.84f to 0.72f)
            )),
        KanjiItem("kj_iku", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 36, "行", "Pergi", "コウ / ギョウ", "い(く)", "iku", 6,
            "Dua goresan kiri-atas, tiang kiri, lalu dua mendatar kanan dan tiang berkait.", "旅行", "りょこう", "wisata / perjalanan",
            listOf(
                s(0.36f to 0.18f, 0.20f to 0.34f),
                s(0.38f to 0.38f, 0.18f to 0.58f),
                s(0.28f to 0.50f, 0.28f to 0.86f),
                s(0.50f to 0.24f, 0.82f to 0.24f),
                s(0.46f to 0.46f, 0.86f to 0.46f),
                s(0.70f to 0.46f, 0.70f to 0.84f, 0.58f to 0.78f)
            )),
        KanjiItem("kj_kuru", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 37, "来", "Datang", "ライ", "く(る)", "kuru", 7,
            "Mendatar atas, dua titik samping, mendatar tengah, tiang, lalu akar kiri-kanan.", "来年", "らいねん", "tahun depan",
            listOf(
                s(0.22f to 0.26f, 0.78f to 0.26f),
                s(0.26f to 0.34f, 0.34f to 0.46f),
                s(0.74f to 0.32f, 0.66f to 0.46f),
                s(0.14f to 0.52f, 0.86f to 0.52f),
                s(0.50f to 0.12f, 0.50f to 0.88f),
                s(0.48f to 0.52f, 0.32f to 0.72f, 0.16f to 0.84f),
                s(0.52f to 0.52f, 0.68f to 0.72f, 0.84f to 0.84f)
            )),
        KanjiItem("kj_deru", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 38, "出", "Keluar", "シュツ", "で(る) / だ(す)", "deru", 5,
            "Dua gunung bertumpuk: tiang tengah panjang, mangkuk atas, sisi kanan, mangkuk bawah, tutup kanan.", "出口", "でぐち", "pintu keluar",
            listOf(
                s(0.50f to 0.14f, 0.50f to 0.80f),
                s(0.24f to 0.28f, 0.24f to 0.48f, 0.76f to 0.48f),
                s(0.76f to 0.26f, 0.76f to 0.52f),
                s(0.20f to 0.60f, 0.20f to 0.82f, 0.80f to 0.82f),
                s(0.80f to 0.58f, 0.80f to 0.86f)
            )),
        KanjiItem("kj_hairu", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 39, "入", "Masuk", "ニュウ", "はい(る) / い(れる)", "hairu", 2,
            "Kebalikan visual 人: coretan miring kiri mulai dari bawah puncak kanan.", "入口", "いりぐち", "pintu masuk",
            listOf(
                s(0.48f to 0.38f, 0.30f to 0.66f, 0.14f to 0.84f),
                s(0.38f to 0.16f, 0.54f to 0.42f, 0.70f to 0.68f, 0.86f to 0.84f)
            )),
        KanjiItem("kj_umareru", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 40, "生", "Hidup / Lahir", "セイ / ショウ", "い(きる) / う(まれる)", "sei / ikiru", 5,
            "Miring kiri pendek, tiga mendatar berjajar, tiang tengah membelah.", "学生", "がくせい", "pelajar",
            listOf(
                s(0.34f to 0.18f, 0.26f to 0.38f, 0.18f to 0.48f),
                s(0.26f to 0.36f, 0.78f to 0.36f),
                s(0.50f to 0.14f, 0.50f to 0.82f),
                s(0.26f to 0.58f, 0.74f to 0.58f),
                s(0.14f to 0.82f, 0.86f to 0.82f)
            )),
        KanjiItem("kj_gaku", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 41, "学", "Belajar / Ilmu", "ガク", "まな(ぶ)", "gaku / manabu", 8,
            "Tiga titik atas, atap, lalu anak 子 di bawahnya.", "学校", "がっこう", "sekolah",
            listOf(
                s(0.28f to 0.14f, 0.34f to 0.25f),
                s(0.47f to 0.12f, 0.50f to 0.24f),
                s(0.72f to 0.13f, 0.62f to 0.28f),
                s(0.18f to 0.32f, 0.18f to 0.45f),
                s(0.18f to 0.32f, 0.82f to 0.32f, 0.75f to 0.43f),
                s(0.32f to 0.46f, 0.68f to 0.46f, 0.50f to 0.60f),
                s(0.50f to 0.58f, 0.52f to 0.86f, 0.42f to 0.82f),
                s(0.16f to 0.68f, 0.84f to 0.68f)
            )),
        KanjiItem("kj_saki", JlptLevel.N5, 2, MinnaVolume.MINNA_2, 42, "先", "Dahulu / Depan", "セン", "さき", "saki / sen", 6,
            "Bentuk dasar 土 di atas dua kaki 儿.", "先生", "せんせい", "guru",
            listOf(
                s(0.36f to 0.18f, 0.26f to 0.38f),
                s(0.30f to 0.32f, 0.76f to 0.32f),
                s(0.50f to 0.12f, 0.50f to 0.52f),
                s(0.16f to 0.52f, 0.84f to 0.52f),
                s(0.42f to 0.52f, 0.34f to 0.74f, 0.18f to 0.86f),
                s(0.58f to 0.52f, 0.58f to 0.78f, 0.66f to 0.84f, 0.84f to 0.84f, 0.84f to 0.72f)
            ))
    )
}

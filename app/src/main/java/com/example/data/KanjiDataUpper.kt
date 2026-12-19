package com.example.data

import com.example.data.KanjiData.s

object KanjiDataUpper {

    // 18 unique kanji for N3 (6), N2 (6), and N1 (6) with standard kakijun stroke order
    val upperKanji: List<KanjiItem> = listOf(
        // ===== N3 Unit 1 (6 kanji) =====
        KanjiItem("kj_kokoro", JlptLevel.N3, 1, MinnaVolume.MINNA_2, 43, "心", "Hati / Perasaan", "シン", "こころ", "shin / kokoro", 4,
            "Titik kiri, mangkuk melengkung berkait, titik tengah, titik kanan.", "安心", "あんしん", "tenang / lega",
            listOf(
                s(0.20f to 0.44f, 0.14f to 0.66f),
                s(0.30f to 0.36f, 0.34f to 0.68f, 0.46f to 0.78f, 0.72f to 0.78f, 0.76f to 0.60f),
                s(0.48f to 0.24f, 0.56f to 0.40f),
                s(0.76f to 0.34f, 0.88f to 0.52f)
            )),
        KanjiItem("kj_kou", JlptLevel.N3, 1, MinnaVolume.MINNA_2, 44, "公", "Publik / Umum", "コウ", "おおやけ", "kou", 4,
            "Atap delapan 八 di atas radikal ム (dua coretan).", "公園", "こうえん", "taman umum",
            listOf(
                s(0.38f to 0.18f, 0.26f to 0.36f, 0.14f to 0.48f),
                s(0.58f to 0.16f, 0.72f to 0.36f, 0.88f to 0.50f),
                s(0.52f to 0.42f, 0.30f to 0.78f, 0.76f to 0.74f),
                s(0.68f to 0.58f, 0.82f to 0.82f)
            )),
        KanjiItem("kj_hou", JlptLevel.N3, 1, MinnaVolume.MINNA_2, 45, "方", "Arah / Cara", "ホウ", "かた", "hou / kata", 4,
            "Titik atas, atap mendatar, lengan kanan berkait, lalu miring kiri.", "方法", "ほうほう", "cara / metode",
            listOf(
                s(0.50f to 0.14f, 0.50f to 0.28f),
                s(0.16f to 0.32f, 0.84f to 0.32f),
                s(0.48f to 0.48f, 0.74f to 0.48f, 0.68f to 0.78f, 0.58f to 0.86f, 0.48f to 0.78f),
                s(0.48f to 0.32f, 0.40f to 0.58f, 0.18f to 0.84f)
            )),
        KanjiItem("kj_ke", JlptLevel.N3, 1, MinnaVolume.MINNA_2, 46, "毛", "Bulu / Rambut", "モウ", "け", "mou / ke", 4,
            "Goresan pendek miring atas, dua garis mendatar naik, lalu tiang berkait.", "毛布", "もうふ", "selimut",
            listOf(
                s(0.68f to 0.16f, 0.44f to 0.24f, 0.24f to 0.28f),
                s(0.20f to 0.44f, 0.78f to 0.38f),
                s(0.14f to 0.64f, 0.84f to 0.56f),
                s(0.48f to 0.24f, 0.48f to 0.78f, 0.56f to 0.86f, 0.84f to 0.86f, 0.86f to 0.72f)
            )),
        KanjiItem("kj_setsu", JlptLevel.N3, 1, MinnaVolume.MINNA_2, 47, "切", "Memotong / Penting", "セツ", "き(る)", "setsu / kiru", 4,
            "Tujuh 七 di kiri (2 coretan) + Pedang 刀 di kanan (2 coretan).", "親切", "しんせつ", "ramah",
            listOf(
                s(0.14f to 0.44f, 0.46f to 0.36f),
                s(0.28f to 0.18f, 0.28f to 0.72f, 0.34f to 0.78f, 0.46f to 0.74f, 0.48f to 0.62f),
                s(0.50f to 0.24f, 0.84f to 0.24f, 0.80f to 0.78f, 0.68f to 0.84f, 0.60f to 0.74f),
                s(0.66f to 0.24f, 0.58f to 0.58f, 0.42f to 0.84f)
            )),
        KanjiItem("kj_han", JlptLevel.N3, 1, MinnaVolume.MINNA_2, 48, "反", "Lawan / Balik", "ハン / タン", "そ(る)", "han", 4,
            "Atap dan dinding kiri tebing, diikuti silang 又 di bawahnya.", "反対", "はんたい", "menolak / lawan",
            listOf(
                s(0.24f to 0.20f, 0.80f to 0.20f),
                s(0.26f to 0.20f, 0.24f to 0.56f, 0.16f to 0.84f),
                s(0.30f to 0.44f, 0.74f to 0.42f, 0.58f to 0.68f, 0.30f to 0.86f),
                s(0.36f to 0.48f, 0.56f to 0.68f, 0.86f to 0.86f)
            )),

        // ===== N2 Unit 1 (6 kanji) =====
        KanjiItem("kj_ji", JlptLevel.N2, 1, MinnaVolume.MINNA_2, 49, "示", "Menunjukkan", "ジ / シ", "しめ(す)", "ji / shimesu", 5,
            "Dua garis atas (pendek lalu panjang), tiang tengah berkait, dua titik samping.", "指示", "しじ", "instruksi",
            listOf(
                s(0.26f to 0.22f, 0.74f to 0.22f),
                s(0.14f to 0.42f, 0.86f to 0.42f),
                s(0.50f to 0.42f, 0.50f to 0.86f, 0.38f to 0.78f),
                s(0.32f to 0.58f, 0.18f to 0.78f),
                s(0.68f to 0.58f, 0.82f to 0.78f)
            )),
        KanjiItem("kj_mi", JlptLevel.N2, 1, MinnaVolume.MINNA_2, 49, "未", "Belum", "ミ", "いま(だ)", "mi", 5,
            "Kebalikan 末: garis mendatar atas lebih pendek daripada bawah.", "未来", "みらい", "masa depan",
            listOf(
                s(0.26f to 0.28f, 0.74f to 0.28f),
                s(0.14f to 0.48f, 0.86f to 0.48f),
                s(0.50f to 0.12f, 0.50f to 0.88f),
                s(0.48f to 0.50f, 0.32f to 0.70f, 0.16f to 0.84f),
                s(0.52f to 0.50f, 0.68f to 0.70f, 0.84f to 0.84f)
            )),
        KanjiItem("kj_matsu", JlptLevel.N2, 1, MinnaVolume.MINNA_2, 49, "末", "Akhir / Ujung", "マツ / バツ", "すえ", "matsu / sue", 5,
            "Garis mendatar atas lebih panjang daripada garis bawah.", "月末", "げつまつ", "akhir bulan",
            listOf(
                s(0.14f to 0.28f, 0.86f to 0.28f),
                s(0.26f to 0.48f, 0.74f to 0.48f),
                s(0.50f to 0.12f, 0.50f to 0.88f),
                s(0.48f to 0.50f, 0.32f to 0.70f, 0.16f to 0.84f),
                s(0.52f to 0.50f, 0.68f to 0.70f, 0.84f to 0.84f)
            )),
        KanjiItem("kj_shitsu", JlptLevel.N2, 1, MinnaVolume.MINNA_2, 50, "失", "Kehilangan / Gagal", "シツ", "うしな(う)", "shitsu", 5,
            "Goresan miring kecil kiri, dua garis mendatar, tiang kiri-bawah, lalu kaki kanan.", "失敗", "しっぱい", "kegagalan",
            listOf(
                s(0.34f to 0.18f, 0.22f to 0.42f),
                s(0.28f to 0.32f, 0.76f to 0.32f),
                s(0.14f to 0.52f, 0.86f to 0.52f),
                s(0.50f to 0.12f, 0.48f to 0.52f, 0.36f to 0.72f, 0.18f to 0.86f),
                s(0.50f to 0.52f, 0.66f to 0.72f, 0.86f to 0.86f)
            )),
        KanjiItem("kj_ou", JlptLevel.N2, 1, MinnaVolume.MINNA_2, 50, "央", "Pusat / Tengah", "オウ", "", "ou", 5,
            "Bingkai atas, garis dasar lebar, tiang membelah ke kiri, lalu kaki kanan.", "中央", "ちゅうおう", "pusat / sentral",
            listOf(
                s(0.26f to 0.34f, 0.26f to 0.62f),
                s(0.26f to 0.34f, 0.74f to 0.34f, 0.74f to 0.62f),
                s(0.14f to 0.62f, 0.86f to 0.62f),
                s(0.50f to 0.12f, 0.48f to 0.58f, 0.34f to 0.76f, 0.16f to 0.88f),
                s(0.52f to 0.62f, 0.68f to 0.76f, 0.86f to 0.88f)
            )),
        KanjiItem("kj_shin", JlptLevel.N2, 1, MinnaVolume.MINNA_2, 50, "申", "Menyatakan / Mengajukan", "シン", "もう(す)", "shin / mousu", 5,
            "Kotak 日 mendatar ditutup dulu, terakhir tiang tengah membelah atas-bawah.", "申請", "しんせい", "pengajuan",
            listOf(
                s(0.24f to 0.30f, 0.26f to 0.68f),
                s(0.24f to 0.30f, 0.76f to 0.30f, 0.74f to 0.68f),
                s(0.26f to 0.48f, 0.74f to 0.48f),
                s(0.26f to 0.66f, 0.74f to 0.66f),
                s(0.50f to 0.12f, 0.50f to 0.88f)
            )),

        // ===== N1 Unit 1 (6 kanji) =====
        KanjiItem("kj_gen", JlptLevel.N1, 1, MinnaVolume.MINNA_2, 50, "玄", "Mendalam / Misterius", "ゲン", "", "gen", 5,
            "Tutup 亠 di atas simpul tiga coretan 幺.", "玄関", "げんかん", "serambi pintu",
            listOf(
                s(0.50f to 0.12f, 0.50f to 0.26f),
                s(0.14f to 0.28f, 0.86f to 0.28f),
                s(0.48f to 0.28f, 0.30f to 0.50f, 0.54f to 0.54f),
                s(0.64f to 0.40f, 0.26f to 0.78f, 0.76f to 0.74f),
                s(0.66f to 0.60f, 0.82f to 0.84f)
            )),
        KanjiItem("kj_chou", JlptLevel.N1, 1, MinnaVolume.MINNA_2, 50, "兆", "Pertanda / Triliun", "チョウ", "きざ(し)", "chou / kizashi", 6,
            "Sisi kiri lengkung dan dua percikan, lalu sisi kanan berkait dan dua titik.", "兆候", "ちょうこう", "indikasi / gejala",
            listOf(
                s(0.40f to 0.16f, 0.40f to 0.56f, 0.30f to 0.74f, 0.18f to 0.86f),
                s(0.20f to 0.32f, 0.32f to 0.42f),
                s(0.16f to 0.66f, 0.34f to 0.54f),
                s(0.58f to 0.14f, 0.58f to 0.74f, 0.64f to 0.84f, 0.86f to 0.84f, 0.86f to 0.68f),
                s(0.80f to 0.26f, 0.64f to 0.42f),
                s(0.64f to 0.50f, 0.82f to 0.62f)
            )),
        KanjiItem("kj_satsu", JlptLevel.N1, 1, MinnaVolume.MINNA_2, 50, "冊", "Jilid / Satuan buku", "サツ", "", "satsu", 5,
            "Bingkai luar, dua papan bambu vertikal, lalu tali pengikat mendatar di tengah.", "一冊", "いっさつ", "satu jilid",
            listOf(
                s(0.24f to 0.20f, 0.24f to 0.84f),
                s(0.24f to 0.20f, 0.78f to 0.20f, 0.78f to 0.84f, 0.66f to 0.76f),
                s(0.42f to 0.20f, 0.42f to 0.82f),
                s(0.60f to 0.20f, 0.60f to 0.82f),
                s(0.12f to 0.52f, 0.88f to 0.52f)
            )),
        KanjiItem("kj_otsu", JlptLevel.N1, 1, MinnaVolume.MINNA_2, 50, "乙", "Kedua / Elegan", "オツ", "", "otsu", 1,
            "Satu tarikan sinambung berbentuk Z melengkung dengan kait naik di kanan.", "乙種", "おつしゅ", "kelas kedua",
            listOf(
                s(0.22f to 0.22f, 0.68f to 0.22f, 0.36f to 0.58f, 0.30f to 0.74f, 0.38f to 0.82f, 0.80f to 0.82f, 0.82f to 0.66f)
            )),
        KanjiItem("kj_ha", JlptLevel.N1, 1, MinnaVolume.MINNA_2, 50, "刃", "Mata bilah / Pisau", "ジン", "は", "ha / jin", 3,
            "Bentuk 刀 (2 coretan) ditambah satu titik tajam di sisi bilah kiri.", "刃物", "はもの", "benda tajam",
            listOf(
                s(0.20f to 0.22f, 0.78f to 0.22f, 0.72f to 0.76f, 0.58f to 0.84f, 0.48f to 0.74f),
                s(0.48f to 0.22f, 0.36f to 0.56f, 0.16f to 0.82f),
                s(0.28f to 0.46f, 0.44f to 0.60f)
            )),
        KanjiItem("kj_kan", JlptLevel.N1, 1, MinnaVolume.MINNA_2, 50, "干", "Kering / Mengeringkan", "カン", "ほ(す)", "kan / hosu", 3,
            "Garis mendatar pendek atas, garis panjang bawah, lalu tiang tengah.", "干渉", "かんしょう", "intervensi",
            listOf(
                s(0.22f to 0.22f, 0.78f to 0.22f),
                s(0.14f to 0.50f, 0.86f to 0.50f),
                s(0.50f to 0.22f, 0.50f to 0.86f)
            ))
    )
}

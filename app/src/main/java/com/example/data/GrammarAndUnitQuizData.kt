package com.example.data

object GrammarAndUnitQuizData {

    // 35 unique grammar rules partitioned across 7 distinct units (5 rules each, zero overlap)
    val allGrammar: List<GrammarItem> = listOf(
        // ===== N5 Unit 1 (5 rules) =====
        GrammarItem("gr_n5_u1_1", JlptLevel.N5, 1, "〜は 〜です", "wa ... desu", "Adalah (kalimat sopan)", "KB A + は + KB B + です", "Partikel は dibaca 'wa' untuk menandai topik pembicaraan.", "私はインドネシア人です。", "わたしは いんどねしあじん です。", "Saya adalah orang Indonesia."),
        GrammarItem("gr_n5_u1_2", JlptLevel.N5, 1, "〜を 〜ます", "wo ... masu", "Melakukan kata kerja pada objek", "Objek + を + Kata Kerja (masu)", "Partikel を (wo/o) menandai objek langsung dari kata kerja transitif.", "毎朝、コーヒーを飲みます。", "まいあさ、こーひーを のみます。", "Setiap pagi saya minum kopi."),
        GrammarItem("gr_n5_u1_3", JlptLevel.N5, 1, "〜に行きます / 来ます", "ni ikimasu", "Pergi / datang menuju tempat", "Tempat + に / へ + 行きます", "に menekankan tujuan akhir, へ menekankan arah gerak.", "七時に学校に行きます。", "しちじに がっこうに いきます。", "Pukul tujuh saya pergi ke sekolah."),
        GrammarItem("gr_n5_u1_4", JlptLevel.N5, 1, "〜で (tempat aktivitas)", "de", "Di (lokasi melakukan aksi)", "Tempat + で + Kata Kerja aksi", "Beda dengan に (keberadaan), で dipakai untuk lokasi aktivitas aktif.", "図書館で日本語を勉強します。", "としょかんで にほんごを べんきょうします。", "Saya belajar bahasa Jepang di perpustakaan."),
        GrammarItem("gr_n5_u1_5", JlptLevel.N5, 1, "〜ています", "te imasu", "Sedang melakukan / keadaan berlangsung", "KK Bentuk-Te + います", "Menyatakan aktivitas sedang berlangsung atau hasil keadaan menetap.", "今、漢字を書いています。", "いま、かんじを かいています。", "Sekarang saya sedang menulis kanji."),

        // ===== N5 Unit 2 (5 rules) =====
        GrammarItem("gr_n5_u2_1", JlptLevel.N5, 2, "〜があります / います", "ga arimasu / imasu", "Ada / terdapat (benda & makhluk)", "KB + が + あります (benda) / います (makhluk)", "あります untuk benda mati, います untuk manusia dan hewan.", "机の上に鍵があります。", "つくえの うえに かぎが あります。", "Di atas meja ada kunci."),
        GrammarItem("gr_n5_u2_2", JlptLevel.N5, 2, "〜から 〜まで", "kara ... made", "Dari ... sampai ...", "Waktu/Tempat A + から + B + まで", "Digunakan untuk rentang waktu kerja maupun jarak perjalanan.", "九時から五時まで働きます。", "くじから ごじまで はたらきます。", "Saya bekerja dari pukul sembilan sampai lima."),
        GrammarItem("gr_n5_u2_3", JlptLevel.N5, 2, "〜ませんか", "masen ka", "Maukah ~? (ajakan sopan)", "KK akar + ませんか", "Mengajak lawan bicara melakukan sesuatu sambil memberi pilihan menolak.", "一緒に昼ごはんを食べませんか。", "いっしょに ひるごはんを たべませんか。", "Maukah makan siang bersama?"),
        GrammarItem("gr_n5_u2_4", JlptLevel.N5, 2, "〜ましょう", "mashou", "Mari kita ~", "KK akar + ましょう", "Ajakan langsung untuk melakukan kegiatan bersama.", "少し休憩しましょう。", "すこし きゅうけい しましょう。", "Mari istirahat sebentar."),
        GrammarItem("gr_n5_u2_5", JlptLevel.N5, 2, "〜てください", "te kudasai", "Tolong ~ / Silakan ~", "KK Bentuk-Te + ください", "Permintaan sopan sehari-hari di rumah maupun tempat kerja.", "窓を開けてください。", "まどを あけてください。", "Tolong buka jendelanya."),

        // ===== N4 Unit 1 (5 rules) =====
        GrammarItem("gr_n4_u1_1", JlptLevel.N4, 1, "〜ことができます", "koto ga dekimasu", "Bisa / mampu melakukan", "KK Bentuk Kamus + ことができます", "Cara paling umum menyatakan kemampuan sebelum bentuk potensial.", "ひらがなを読むことができます。", "ひらがなを よむことが できます。", "Saya bisa membaca hiragana."),
        GrammarItem("gr_n4_u1_2", JlptLevel.N4, 1, "〜なければなりません", "nakereba narimasen", "Harus / wajib", "KK Bentuk-Nai (tanpa い) + ければなりません", "Ekspresi kewajiban formal yang sering muncul di tempat kerja Jepang.", "毎日、薬を飲まなければなりません。", "まいにち、くすりを のまなければなりません。", "Setiap hari harus minum obat."),
        GrammarItem("gr_n4_u1_3", JlptLevel.N4, 1, "〜てもいいですか", "te mo ii desu ka", "Bolehkah saya ~?", "KK Bentuk-Te + もいいですか", "Digunakan untuk meminta izin dengan sopan.", "ここに座ってもいいですか。", "ここに すわっても いいですか。", "Bolehkah saya duduk di sini?"),
        GrammarItem("gr_n4_u1_4", JlptLevel.N4, 1, "〜たことがあります", "ta koto ga arimasu", "Pernah melakukan", "KK Bentuk-Ta + ことがあります", "Menyatakan pengalaman hidup di masa lalu.", "富士山に登ったことがあります。", "ふじさんに のぼったことが あります。", "Saya pernah mendaki Gunung Fuji."),
        GrammarItem("gr_n4_u1_5", JlptLevel.N4, 1, "〜と思います", "to omoimasu", "Saya pikir / menurut saya", "Bentuk Biasa + と思います", "Menyatakan pendapat pribadi dengan nada sopan dan tidak memaksa.", "この方法は便利だと思います。", "このほうほうは べんりだと おもいます。", "Menurut saya metode ini praktis."),

        // ===== N4 Unit 2 (5 rules) =====
        GrammarItem("gr_n4_u2_1", JlptLevel.N4, 2, "〜たほうがいい", "ta hou ga ii", "Sebaiknya ~", "KK Bentuk-Ta / Nai + ほうがいい", "Memberikan saran yang kuat namun tetap sopan.", "早めに報告したほうがいいです。", "はやめに ほうこくした ほうがいいです。", "Sebaiknya segera melapor lebih awal."),
        GrammarItem("gr_n4_u2_2", JlptLevel.N4, 2, "〜ながら", "nagara", "Sambil ~", "KK akar (masu) + ながら", "Dua kegiatan dilakukan bersamaan oleh subjek yang sama.", "音楽を聞きながら資料を作ります。", "おんがくを ききながら しりょうを つくります。", "Saya membuat dokumen sambil mendengar musik."),
        GrammarItem("gr_n4_u2_3", JlptLevel.N4, 2, "〜てしまう", "te shimau", "Terlanjur / selesai sepenuhnya", "KK Bentuk-Te + しまう", "Menunjukkan penyesalan atau suatu tindakan yang tuntas dikerjakan.", "約束を忘れてしまいました。", "やくそくを わすれてしまいました。", "Saya terlanjur lupa akan janji itu."),
        GrammarItem("gr_n4_u2_4", JlptLevel.N4, 2, "〜つもりです", "tsumori desu", "Berencana / berniat untuk", "KK Kamus / Nai + つもりです", "Menyatakan niat tegas untuk tindakan di masa depan.", "来月からN3を受けるつもりです。", "らいげつから N3を うける つもりです。", "Bulan depan saya berencana mengikuti N3."),
        GrammarItem("gr_n4_u2_5", JlptLevel.N4, 2, "〜のに", "noni", "Padahal / meskipun", "Bentuk Biasa (na + な) + のに", "Menekankan hasil yang berlawanan dari harapan atau rasa kecewa.", "説明したのに、伝わらなかった。", "せつめいした のに、つたわらなかった。", "Padahal sudah dijelaskan, tetapi tidak tersampaikan."),

        // ===== N3 Unit 1 (5 rules) =====
        GrammarItem("gr_n3_u1_1", JlptLevel.N3, 1, "〜ようにする", "you ni suru", "Berusaha untuk / membiasakan", "KK Kamus / Nai + ようにする", "Menunjukkan upaya sadar membentuk kebiasaan baik.", "毎日二十分勉強するようにしています。", "まいにち にじゅっぷん べんきょうする ようにしています。", "Saya berusaha belajar 20 menit setiap hari."),
        GrammarItem("gr_n3_u1_2", JlptLevel.N3, 1, "〜ことにする", "koto ni suru", "Memutuskan untuk", "KK Kamus / Nai + ことにする", "Keputusan pribadi yang dibuat oleh pembicara sendiri.", "今日から早起きすることにしました。", "きょうから はやおきする ことにしました。", "Saya memutuskan untuk bangun pagi mulai hari ini."),
        GrammarItem("gr_n3_u1_3", JlptLevel.N3, 1, "〜せいで", "sei de", "Gara-gara / karena (negatif)", "KB の / Bentuk Biasa + せいで", "Menyatakan penyebab yang menimbulkan akibat buruk.", "雨のせいで電車が遅れました。", "あめの せいで でんしゃが おくれました。", "Karena hujan, kereta menjadi terlambat."),
        GrammarItem("gr_n3_u1_4", JlptLevel.N3, 1, "〜ために", "tame ni", "Demi / untuk tujuan", "KK Kamus / KB の + ために", "Menyatakan tujuan sadar atau alasan yang jelas.", "合格するために毎日復習します。", "ごうかくする ために まいにち ふくしゅうします。", "Saya mengulang setiap hari demi lulus."),
        GrammarItem("gr_n3_u1_5", JlptLevel.N3, 1, "〜ばかり", "bakari", "Hanya ~ melulu / baru saja", "KB + ばかり / KK-Ta + ばかり", "Setelah kata benda berarti melulu; setelah bentuk-Ta berarti baru saja.", "失敗ばかり気にしないでください。", "しっぱい ばかり きにしないでください。", "Jangan terlalu memikirkan kegagalan melulu."),

        // ===== N2 Unit 1 (5 rules) =====
        GrammarItem("gr_n2_u1_1", JlptLevel.N2, 1, "〜おかげで", "okage de", "Berkat ~ (hasil positif)", "KB の / Bentuk Biasa + おかげで", "Menyatakan sebab yang membawa hasil baik atau rasa syukur.", "努力したおかげで合格できました。", "どりょくした おかげで ごうかくできました。", "Berkat usaha keras saya bisa lulus."),
        GrammarItem("gr_n2_u1_2", JlptLevel.N2, 1, "〜に際して", "ni saishite", "Dalam rangka / pada saat", "KB / KK Kamus + に際して", "Dipakai dalam konteks bisnis/formal untuk momen penting.", "新制度の導入に際して説明します。", "しんせいどの どうにゅうに さいして せつめいします。", "Kami menjelaskan dalam rangka penerapan sistem baru."),
        GrammarItem("gr_n2_u1_3", JlptLevel.N2, 1, "〜にもかかわらず", "ni mo kakawarazu", "Meskipun / walaupun", "KB / Bentuk Biasa + にもかかわらず", "Nuansa formal yang kuat untuk kondisi berlawanan.", "忙しいにもかかわらずご参加ありがとうございます。", "いそがしい にもかかわらず ごさんか ありがとうございます。", "Terima kasih telah hadir meskipun sedang sibuk."),
        GrammarItem("gr_n2_u1_4", JlptLevel.N2, 1, "〜に応じて", "ni oujite", "Sesuai dengan / menyesuaikan", "KB + に応じて", "Menyatakan penyesuaian berdasarkan kondisi, tingkat, atau permintaan.", "経験に応じて担当業務を決めます。", "けいけんに おうじて たんとう ぎょうむを きめます。", "Kami menentukan tugas sesuai pengalaman."),
        GrammarItem("gr_n2_u1_5", JlptLevel.N2, 1, "〜をもとに", "o moto ni", "Berdasarkan / bersumber dari", "KB + をもとに", "Menunjukkan bahan acuan atau data dasar sebuah hasil.", "調査データをもとに改善案を作ります。", "ちょうさ でーたを もとに かいぜんあんを つくります。", "Membuat rancangan perbaikan berdasarkan data survei."),

        // ===== N1 Unit 1 (5 rules) =====
        GrammarItem("gr_n1_u1_1", JlptLevel.N1, 1, "〜に値する", "ni ataisuru", "Patut / layak untuk", "KB / KK Kamus + に値する", "Ungkapan formal N1 untuk menilai bobot prestasi atau tindakan.", "彼の努力は称賛に値する。", "かれの どりょくは しょうさんに あたいする。", "Usaha kerasnya layak mendapat pujian."),
        GrammarItem("gr_n1_u1_2", JlptLevel.N1, 1, "〜うとも", "u tomo", "Tidak peduli betapa pun ~", "KK Volisional + とも", "Gaya tulis/sastra N1 bermakna tidak akan goyah walau ada halangan.", "どんな困難があろうとも信念を貫く。", "どんな こんなんが あろうとも しんねんを つらぬく。", "Betapa pun berat rintangan, tetap memegang teguh keyakinan."),
        GrammarItem("gr_n1_u1_3", JlptLevel.N1, 1, "〜ざるを得ない", "zaru o enai", "Mau tidak mau harus ~", "KK Nai (tanpa ない) + ざるを得ない", "Menyatakan keterpaksaan karena keadaan yang tidak memungkinkan opsi lain.", "計画を見直さざるを得ない。", "けいかくを みなおさざるを えない。", "Mau tidak mau kita harus meninjau ulang rencana."),
        GrammarItem("gr_n1_u1_4", JlptLevel.N1, 1, "〜ならでは", "nara dewa", "Khas / hanya dimiliki oleh", "KB + ならでは (の)", "Menonjolkan keunggulan unik yang hanya ada pada pihak tersebut.", "長年培った技術ならではの品質だ。", "ながねん つちかった ぎじゅつ ならではの ひんしつだ。", "Kualitas khas dari keahlian yang ditempa bertahun-tahun."),
        GrammarItem("gr_n1_u1_5", JlptLevel.N1, 1, "〜を余儀なくされる", "o yoginaku sareru", "Terpaksa harus menghadapi", "KB + を余儀なくされる", "Digunakan dalam berita/laporan resmi ketika pihak terdampak terpaksa mengubah arah.", "悪天候のため計画変更を余儀なくされた。", "あくてんこうの ため けいかく へんこうを よぎなくされた。", "Karena cuaca buruk, terpaksa melakukan perubahan rencana.")
    )
}

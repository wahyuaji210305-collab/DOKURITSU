package com.example.data

object CurriculumData {

    // 20+ real JLPT N5 Kosakata (Unit 1) + extra items
    val n5Vocab: List<VocabItem> = listOf(
        VocabItem("n5_v01", JlptLevel.N5, 1, "食べる", "たべる", "taberu", "Makan", "毎日、朝ごはんを食べます。", "まいにち、あさごはんをたべます。", "Setiap hari saya makan sarapan.", "Kata Kerja"),
        VocabItem("n5_v02", JlptLevel.N5, 1, "飲む", "のむ", "nomu", "Minum", "熱いお茶を飲みましょう。", "あついおちゃをのみましょう。", "Mari minum teh hangat.", "Kata Kerja"),
        VocabItem("n5_v03", JlptLevel.N5, 1, "行く", "いく", "iku", "Pergi", "明日、東京へ行きます。", "あした、とうきょうへいきます。", "Besok saya pergi ke Tokyo.", "Kata Kerja"),
        VocabItem("n5_v04", JlptLevel.N5, 1, "来る", "くる", "kuru", "Datang", "友達が家に来ました。", "ともだちがいえにきました。", "Teman datang ke rumah.", "Kata Kerja"),
        VocabItem("n5_v05", JlptLevel.N5, 1, "見る", "みる", "miru", "Melihat / Menonton", "夜に日本の映画を見ます。", "よるににほんのえいがをみます。", "Malam hari saya menonton film Jepang.", "Kata Kerja"),
        VocabItem("n5_v06", JlptLevel.N5, 1, "聞く", "きく", "kiku", "Mendengar / Bertanya", "音楽を聞きながら勉強します。", "おんがくをききながらべんきょうします。", "Saya belajar sambil mendengarkan musik.", "Kata Kerja"),
        VocabItem("n5_v07", JlptLevel.N5, 1, "読む", "よむ", "yomu", "Membaca", "図書館で本を読みます。", "としょかんでほんをよみます。", "Saya membaca buku di perpustakaan.", "Kata Kerja"),
        VocabItem("n5_v08", JlptLevel.N5, 1, "書く", "かく", "kaku", "Menulis", "ノートに漢字を書きます。", "のーとにかんじをかきます。", "Saya menulis kanji di buku catatan.", "Kata Kerja"),
        VocabItem("n5_v09", JlptLevel.N5, 1, "話す", "はなす", "hanasu", "Berbicara", "先生と日本語で話します。", "せんせいとにほんごではなします。", "Saya berbicara bahasa Jepang dengan guru.", "Kata Kerja"),
        VocabItem("n5_v10", JlptLevel.N5, 1, "買う", "かう", "kau", "Membeli", "コンビニでパンを買いました。", "こんびにでぱんをかいました。", "Saya membeli roti di minimarket.", "Kata Kerja"),
        VocabItem("n5_v11", JlptLevel.N5, 1, "学校", "がっこう", "gakkou", "Sekolah", "学校まで歩いて十分です。", "がっこうまであるいてじゅっぷんです。", "Jalan kaki ke sekolah sepuluh menit.", "Kata Benda"),
        VocabItem("n5_v12", JlptLevel.N5, 1, "先生", "せんせい", "sensei", "Guru", "田中先生は親切です。", "たなかせんせいはしんせつです。", "Pak Tanaka guru yang ramah.", "Kata Benda"),
        VocabItem("n5_v13", JlptLevel.N5, 1, "学生", "がくせい", "gakusei", "Pelajar / Mahasiswa", "私はインドネシアの学生です。", "わたしはいんどねしあのがくせいです。", "Saya pelajar dari Indonesia.", "Kata Benda"),
        VocabItem("n5_v14", JlptLevel.N5, 1, "友達", "ともだち", "tomodachi", "Teman", "日曜日に友達と会います。", "にちようびにともだちとあいます。", "Hari Minggu saya bertemu teman.", "Kata Benda"),
        VocabItem("n5_v15", JlptLevel.N5, 1, "時間", "じかん", "jikan", "Waktu / Jam", "今日は時間がありません。", "きょうはじかんがありません。", "Hari ini saya tidak punya waktu.", "Kata Benda"),
        VocabItem("n5_v16", JlptLevel.N5, 1, "今日", "きょう", "kyou", "Hari ini", "今日はとてもいい天気です。", "きょうはとてもいいてんきです。", "Hari ini cuacanya sangat cerah.", "Kata Benda"),
        VocabItem("n5_v17", JlptLevel.N5, 1, "明日", "あした", "ashita", "Besok", "明日、テストがあります。", "あした、てすとがあります。", "Besok ada ujian.", "Kata Benda"),
        VocabItem("n5_v18", JlptLevel.N5, 1, "電車", "でんしゃ", "densha", "Kereta listrik", "電車で会社へ行きます。", "でんしゃでかいしゃへいきます。", "Saya pergi ke kantor naik kereta.", "Kata Benda"),
        VocabItem("n5_v19", JlptLevel.N5, 1, "駅", "えき", "eki", "Stasiun", "駅の近くに店があります。", "えきのちかくにみせがあります。", "Di dekat stasiun ada toko.", "Kata Benda"),
        VocabItem("n5_v20", JlptLevel.N5, 1, "水", "みず", "mizu", "Air", "冷たい水をください。", "つめたいみずをください。", "Minta air dingin, tolong.", "Kata Benda"),
        VocabItem("n5_v21", JlptLevel.N5, 2, "朝", "あさ", "asa", "Pagi", "毎朝六時に起きます。", "まいあさろくじにおきます。", "Setiap pagi saya bangun pukul enam.", "Kata Benda"),
        VocabItem("n5_v22", JlptLevel.N5, 2, "夜", "よる", "yoru", "Malam", "夜は静かで勉強しやすいです。", "よるはしずかでべんきょうしやすいです。", "Malam hari tenang sehingga mudah belajar.", "Kata Benda")
    )

    // 20+ real JLPT N4 Kosakata (Unit 1 — Syarat Tokutei)
    val n4Vocab: List<VocabItem> = listOf(
        VocabItem("n4_v01", JlptLevel.N4, 1, "準備", "じゅんび", "junbi", "Persiapan", "会議の準備は終わりましたか。", "かいぎのじゅんびはおわりましたか。", "Apakah persiapan rapat sudah selesai?", "Kata Benda / Kerja"),
        VocabItem("n4_v02", JlptLevel.N4, 1, "予定", "よてい", "yotei", "Rencana / Jadwal", "来月の予定を確認します。", "らいげつのよていをかくにんします。", "Saya memeriksa jadwal bulan depan.", "Kata Benda"),
        VocabItem("n4_v03", JlptLevel.N4, 1, "経験", "けいけん", "keiken", "Pengalaman", "日本で働く経験があります。", "にほんではたらくけいけんがあります。", "Saya punya pengalaman bekerja di Jepang.", "Kata Benda"),
        VocabItem("n4_v04", JlptLevel.N4, 1, "習慣", "しゅうかん", "shuukan", "Kebiasaan", "毎日復習する習慣をつけましょう。", "まいにちふくしゅうするしゅうかんをつけましょう。", "Biasakan mengulang pelajaran setiap hari.", "Kata Benda"),
        VocabItem("n4_v05", JlptLevel.N4, 1, "説明", "せつめい", "setsumei", "Penjelasan", "もう一度説明していただけますか。", "もういちどせつめいしていただけますか。", "Bisakah Anda jelaskan sekali lagi?", "Kata Benda / Kerja"),
        VocabItem("n4_v06", JlptLevel.N4, 1, "連絡", "れんらく", "renraku", "Kontak / Menghubungi", "遅れるときは必ず連絡してください。", "おくれるときはかならずれんらくしてください。", "Kalau terlambat, wajib menghubungi.", "Kata Benda / Kerja"),
        VocabItem("n4_v07", JlptLevel.N4, 1, "約束", "やくそく", "yakusoku", "Janji", "部長との約束を忘れないでください。", "ぶちょうとのやくそくをわすれないでください。", "Jangan lupakan janji dengan manajer.", "Kata Benda"),
        VocabItem("n4_v08", JlptLevel.N4, 1, "安全", "あんぜん", "anzen", "Aman / Keselamatan", "工場では安全が一番大切です。", "こうじょうではあんぜんがいちばんたいせつです。", "Di pabrik, keselamatan adalah hal utama.", "Kata Sifat-na"),
        VocabItem("n4_v09", JlptLevel.N4, 1, "危険", "きけん", "kiken", "Berbahaya", "この機械は危険なので注意してください。", "このきかいはきけんなのでちゅういしてください。", "Mesin ini berbahaya, harap berhati-hati.", "Kata Sifat-na"),
        VocabItem("n4_v10", JlptLevel.N4, 1, "確認", "かくにん", "kakunin", "Konfirmasi / Cek", "仕事の前に手順を確認します。", "しごとのまえにてじゅんをかくにんします。", "Sebelum bekerja, saya cek prosedurnya.", "Kata Benda / Kerja"),
        VocabItem("n4_v11", JlptLevel.N4, 1, "始める", "はじめる", "hajimeru", "Memulai", "九時から作業を始めます。", "くじからさぎょうをはじめます。", "Pekerjaan dimulai pukul sembilan.", "Kata Kerja"),
        VocabItem("n4_v12", JlptLevel.N4, 1, "続ける", "つづける", "tsuzukeru", "Melanjutkan", "諦めずに勉強を続けます。", "あきらめずにべんきょうをつづけます。", "Saya terus belajar tanpa menyerah.", "Kata Kerja"),
        VocabItem("n4_v13", JlptLevel.N4, 1, "決める", "きめる", "kimeru", "Memutuskan", "試験の日程を決めました。", "しけんのにっていをきめました。", "Saya sudah menentukan jadwal ujian.", "Kata Kerja"),
        VocabItem("n4_v14", JlptLevel.N4, 1, "調べる", "しらべる", "shiraberu", "Mencari tahu / Memeriksa", "分からない言葉を辞書で調べます。", "わからないことばをじしょでしらべます。", "Saya mencari kata yang tidak tahu di kamus.", "Kata Kerja"),
        VocabItem("n4_v15", JlptLevel.N4, 1, "手伝う", "てつだう", "tetsudau", "Membantu", "荷物を運ぶのを手伝いましょうか。", "にもつをはこぶのをてつだいましょうか。", "Perlu saya bantu membawa barangnya?", "Kata Kerja"),
        VocabItem("n4_v16", JlptLevel.N4, 1, "遅れる", "おくれる", "okureru", "Terlambat", "電車が止まって五分遅れました。", "でんしゃがとまってごふんおくれました。", "Kereta berhenti sehingga saya terlambat 5 menit.", "Kata Kerja"),
        VocabItem("n4_v17", JlptLevel.N4, 1, "間に合う", "まにあう", "maniau", "Tepat waktu", "走ったら会議に間に合いました。", "はしったらかいぎにまにあいました。", "Karena berlari, saya tepat waktu ke rapat.", "Kata Kerja"),
        VocabItem("n4_v18", JlptLevel.N4, 1, "壊れる", "こわれる", "kowareru", "Rusak", "パソコンが急に壊れてしまいました。", "ぱそこんがきゅうにこわれてしまいました。", "Komputernya tiba-tiba rusak.", "Kata Kerja"),
        VocabItem("n4_v19", JlptLevel.N4, 1, "直す", "なおす", "naosu", "Memperbaiki", "間違いを赤ペンで直します。", "まちがいをあかぺんでなおします。", "Saya memperbaiki kesalahan dengan pena merah.", "Kata Kerja"),
        VocabItem("n4_v20", JlptLevel.N4, 1, "特別", "とくべつ", "tokubetsu", "Istimewa / Khusus", "今日は特別な日です。", "きょうはとくべつなひです。", "Hari ini adalah hari yang istimewa.", "Kata Sifat-na")
    )

    // Real sample Unit 1 items for N3, N2, N1 so Unit 1 is ALWAYS playable & free across all levels
    val upperVocab: List<VocabItem> = listOf(
        // N3 Unit 1
        VocabItem("n3_v01", JlptLevel.N3, 1, "解決", "かいけつ", "kaiketsu", "Penyelesaian / Solusi", "問題を早く解決したいです。", "もんだいをはやくかいけつしたいです。", "Saya ingin segera menyelesaikan masalah.", "Kata Benda / Kerja"),
        VocabItem("n3_v02", JlptLevel.N3, 1, "影響", "えいきょう", "eikyou", "Pengaruh / Dampak", "天気は仕事に影響します。", "てんきはしごとにえいきょうします。", "Cuaca memengaruhi pekerjaan.", "Kata Benda / Kerja"),
        VocabItem("n3_v03", JlptLevel.N3, 1, "目標", "もくひょう", "mokuhyou", "Target / Tujuan", "今年の目標はJLPT合格です。", "ことしのもくひょうはJLPTごうかくです。", "Target tahun ini adalah lulus JLPT.", "Kata Benda"),
        VocabItem("n3_v04", JlptLevel.N3, 1, "努力", "どりょく", "doryoku", "Usaha / Kerja keras", "毎日の努力が結果につながります。", "まいにちのどりょくがけっかにつながります。", "Usaha setiap hari menghasilkan buah.", "Kata Benda / Kerja"),
        VocabItem("n3_v05", JlptLevel.N3, 1, "独立", "どくりつ", "dokuritsu", "Mandiri / Independen", "自分で考えて独立して学びます。", "じぶんでかんがえてどくりつしてまなびます。", "Berpikir sendiri dan belajar secara mandiri.", "Kata Benda / Kerja"),
        // N2 Unit 1
        VocabItem("n2_v01", JlptLevel.N2, 1, "改善", "かいぜん", "kaizen", "Perbaikan berkelanjutan", "業務の効率を改善します。", "ぎょうむのこうりつをかいぜんします。", "Meningkatkan efisiensi kerja secara bertahap.", "Kata Benda / Kerja"),
        VocabItem("n2_v02", JlptLevel.N2, 1, "検討", "けんとう", "kentou", "Pertimbangan / Kajian", "新しい提案を検討しております。", "あたらしいていあんをけんとうしております。", "Kami sedang mempertimbangkan proposal baru.", "Kata Benda / Kerja"),
        VocabItem("n2_v03", JlptLevel.N2, 1, "把握", "はあく", "haaku", "Memahami secara utuh", "現場の状況を正確に把握する。", "げんばのじょうきょうをせいかくにはあくする。", "Memahami situasi lapangan secara akurat.", "Kata Benda / Kerja"),
        VocabItem("n2_v04", JlptLevel.N2, 1, "交渉", "こうしょう", "koushou", "Negosiasi", "取引先と価格を交渉します。", "とりひきさきとかかくをこうしょうします。", "Bernegosiasi harga dengan mitra bisnis.", "Kata Benda / Kerja"),
        // N1 Unit 1
        VocabItem("n1_v01", JlptLevel.N1, 1, "貫く", "つらぬく", "tsuranuku", "Memegang teguh / Menembus", "自分の信念を最後まで貫く。", "じぶんのしんねんをさいごまでつらぬく。", "Memegang teguh keyakinan hingga akhir.", "Kata Kerja"),
        VocabItem("n1_v02", JlptLevel.N1, 1, "網羅", "もうら", "moura", "Mencakup keseluruhan", "全範囲を網羅した教材です。", "ぜんはんいをもうらしたきょうざいです。", "Materi yang mencakup seluruh cakupan ujian.", "Kata Benda / Kerja"),
        VocabItem("n1_v03", JlptLevel.N1, 1, "顕著", "けんちょ", "kencho", "Menyolok / Sangat jelas", "練習の効果が顕著に表れた。", "れんしゅうのこうかがけんちょにあらわれた。", "Efek latihan tampak sangat jelas.", "Kata Sifat-na")
    )

    val allVocab: List<VocabItem> = n5Vocab + n4Vocab + upperVocab

    // 10+ real Grammar items across N5–N3
    val allGrammar: List<GrammarItem> = listOf(
        GrammarItem("gr_01", JlptLevel.N5, 1, "〜は 〜です", "wa ... desu", "Adalah (kalimat sopan)", "Kata Benda A + は + Kata Benda B + です", "Partikel は dibaca 'wa' untuk menandai topik pembicaraan.", "私はインドネシア人です。", "わたしは いんどねしあじん です。", "Saya adalah orang Indonesia."),
        GrammarItem("gr_02", JlptLevel.N5, 1, "〜を 〜ます", "wo ... masu", "Melakukan kata kerja pada objek", "Objek + を + Kata Kerja (masu)", "Partikel を (wo/o) menandai objek langsung dari kata kerja transitif.", "毎朝、コーヒーを飲みます。", "まいあさ、こーひーを のみます。", "Setiap pagi saya minum kopi."),
        GrammarItem("gr_03", JlptLevel.N5, 1, "〜に行きます / 来ます", "ni ikimasu", "Pergi / datang menuju tempat", "Tempat + に / へ + 行きます", "に menekankan tujuan akhir, へ menekankan arah gerak.", "七時に学校に行きます。", "しちじに がっこうに いきます。", "Pukul tujuh saya pergi ke sekolah."),
        GrammarItem("gr_04", JlptLevel.N5, 1, "〜で (tempat aktivitas)", "de", "Di (lokasi melakukan aksi)", "Tempat + で + Kata Kerja aksi", "Beda dengan に (keberadaan), で dipakai untuk lokasi aktivitas aktif.", "図書館で日本語を勉強します。", "としょかんで にほんごを べんきょうします。", "Saya belajar bahasa Jepang di perpustakaan."),
        GrammarItem("gr_05", JlptLevel.N5, 1, "〜ています", "te imasu", "Sedang melakukan / keadaan berlangsung", "KK Bentuk-Te + います", "Menyatakan aktivitas sedang berlangsung atau hasil keadaan menetap.", "今、漢字を書いています。", "いま、かんじを かいています。", "Sekarang saya sedang menulis kanji."),
        GrammarItem("gr_06", JlptLevel.N4, 1, "〜ことができます", "koto ga dekimasu", "Bisa / mampu melakukan", "KK Bentuk Kamus + ことができます", "Cara paling umum menyatakan kemampuan sebelum bentuk potensial.", "ひらがなを読むことができます。", "ひらがなを よむことが できます。", "Saya bisa membaca hiragana."),
        GrammarItem("gr_07", JlptLevel.N4, 1, "〜なければなりません", "nakereba narimasen", "Harus / wajib", "KK Bentuk-Nai (tanpa い) + ければなりません", "Ekspresi kewajiban formal yang sering muncul di tempat kerja Jepang.", "毎日、薬を飲まなければなりません。", "まいにち、くすりを のまなければなりません。", "Setiap hari harus minum obat."),
        GrammarItem("gr_08", JlptLevel.N4, 1, "〜てもいいですか", "te mo ii desu ka", "Bolehkah saya ~?", "KK Bentuk-Te + もいいですか", "Digunakan untuk meminta izin dengan sopan.", "ここに座ってもいいですか。", "ここに すわっても いいですか。", "Bolehkah saya duduk di sini?"),
        GrammarItem("gr_09", JlptLevel.N4, 1, "〜たことがあります", "ta koto ga arimasu", "Pernah melakukan", "KK Bentuk-Ta + ことがあります", "Menyatakan pengalaman hidup di masa lalu.", "富士山に登ったことがあります。", "ふじさんに のぼったことが あります。", "Saya pernah mendaki Gunung Fuji."),
        GrammarItem("gr_10", JlptLevel.N4, 1, "〜と思います", "to omoimasu", "Saya pikir / menurut saya", "Bentuk Biasa + と思います", "Menyatakan pendapat pribadi dengan nada sopan dan tidak memaksa.", "この方法は便利だと思います。", "このほうほうは べんりだと おもいます。", "Menurut saya metode ini praktis."),
        GrammarItem("gr_11", JlptLevel.N3, 1, "〜ようにする", "you ni suru", "Berusaha untuk / membiasakan", "KK Kamus / Nai + ようにする", "Menunjukkan upaya sadar membentuk kebiasaan baik.", "毎日二十分勉強するようにしています。", "まいにち にじゅっぷん べんきょうする ようにしています。", "Saya berusaha belajar 20 menit setiap hari."),
        GrammarItem("gr_12", JlptLevel.N2, 1, "〜おかげで", "okage de", "Berkat ~ (hasil positif)", "KB の / Bentuk Biasa + おかげで", "Menyatakan sebab yang membawa hasil baik atau rasa syukur.", "努力したおかげで合格できました。", "どりょくした おかげで ごうかくできました。", "Berkat usaha keras saya bisa lulus.")
    )

    fun vocabFor(level: JlptLevel, unit: Int? = null): List<VocabItem> =
        allVocab.filter { it.level == level && (unit == null || it.unit == unit) }

    fun grammarFor(level: JlptLevel, unit: Int? = null): List<GrammarItem> =
        allGrammar.filter { it.level == level && (unit == null || it.unit == unit) }

    fun buildUnitsForLevel(level: JlptLevel, hasFullAccess: Boolean): List<StudyUnitInfo> {
        if (level == JlptLevel.KANA) {
            return listOf(
                StudyUnitInfo("kana_h_1", level, UnitCategory.VOCAB, 1, "Hiragana Gojuon", 46, true, true),
                StudyUnitInfo("kana_h_2", level, UnitCategory.VOCAB, 2, "Hiragana Dakuten", 25, true, true),
                StudyUnitInfo("kana_h_3", level, UnitCategory.VOCAB, 3, "Hiragana Yoon", 33, true, true),
                StudyUnitInfo("kana_k_1", level, UnitCategory.VOCAB, 4, "Katakana Gojuon", 46, true, true),
                StudyUnitInfo("kana_k_2", level, UnitCategory.VOCAB, 5, "Katakana Dakuten", 25, true, true),
                StudyUnitInfo("kana_k_3", level, UnitCategory.VOCAB, 6, "Katakana Yoon", 33, true, true)
            )
        }
        val list = mutableListOf<StudyUnitInfo>()
        // Kosakata units (show first 6 units concisely + indicator of full curriculum count)
        val vocabShown = minOf(level.vocabUnits, 6)
        for (u in 1..vocabShown) {
            val unlocked = u == 1 || level.isFreeAll || hasFullAccess
            val hasData = vocabFor(level, u).isNotEmpty()
            list += StudyUnitInfo(
                id = "${level.id}_vocab_$u",
                level = level,
                category = UnitCategory.VOCAB,
                unitNumber = u,
                title = "Kosakata Unit $u",
                itemCount = 20,
                isUnlocked = unlocked,
                hasFullContent = hasData
            )
        }
        // Kanji units
        val kanjiShown = minOf(level.kanjiUnits, 4)
        for (u in 1..kanjiShown) {
            val unlocked = u == 1 || level.isFreeAll || hasFullAccess
            val hasData = level == JlptLevel.N5 && u == 1
            list += StudyUnitInfo(
                id = "${level.id}_kanji_$u",
                level = level,
                category = UnitCategory.KANJI,
                unitNumber = u,
                title = "Kanji Unit $u",
                itemCount = 20,
                isUnlocked = unlocked,
                hasFullContent = hasData
            )
        }
        // Grammar units (15 items per unit)
        val grammarShown = minOf(level.grammarUnits, 4)
        for (u in 1..grammarShown) {
            val unlocked = u == 1 || level.isFreeAll || hasFullAccess
            val hasData = grammarFor(level, u).isNotEmpty()
            list += StudyUnitInfo(
                id = "${level.id}_grammar_$u",
                level = level,
                category = UnitCategory.GRAMMAR,
                unitNumber = u,
                title = "Tata Bahasa Unit $u",
                itemCount = 15,
                isUnlocked = unlocked,
                hasFullContent = hasData
            )
        }
        return list
    }
}

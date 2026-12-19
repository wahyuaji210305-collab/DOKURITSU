package com.example.data

object KanaData {

    // Exactly 104 Hiragana (46 Gojuon + 25 Dakuten/Handakuten + 33 Yoon)
    // + Exactly 104 Katakana (46 Gojuon + 25 Dakuten/Handakuten + 33 Yoon)
    // = 208 real Kana items
    val allKana: List<KanaItem> by lazy {
        buildHiragana() + buildKatakana()
    }

    val hiraganaList: List<KanaItem> by lazy { allKana.filter { it.script == KanaScript.HIRAGANA } }
    val katakanaList: List<KanaItem> by lazy { allKana.filter { it.script == KanaScript.KATAKANA } }

    private fun buildHiragana(): List<KanaItem> {
        val gojuon = listOf(
            // A
            KanaItem("h_a", KanaScript.HIRAGANA, KanaGroup.GOJUON, "あ", "a", "a", "あさ", "asa", "pagi"),
            KanaItem("h_i", KanaScript.HIRAGANA, KanaGroup.GOJUON, "い", "i", "a", "いぬ", "inu", "anjing"),
            KanaItem("h_u", KanaScript.HIRAGANA, KanaGroup.GOJUON, "う", "u", "a", "うみ", "umi", "laut"),
            KanaItem("h_e", KanaScript.HIRAGANA, KanaGroup.GOJUON, "え", "e", "a", "えき", "eki", "stasiun"),
            KanaItem("h_o", KanaScript.HIRAGANA, KanaGroup.GOJUON, "お", "o", "a", "おちゃ", "ocha", "teh"),
            // K
            KanaItem("h_ka", KanaScript.HIRAGANA, KanaGroup.GOJUON, "か", "ka", "k", "かわ", "kawa", "sungai"),
            KanaItem("h_ki", KanaScript.HIRAGANA, KanaGroup.GOJUON, "き", "ki", "k", "き", "ki", "pohon"),
            KanaItem("h_ku", KanaScript.HIRAGANA, KanaGroup.GOJUON, "く", "ku", "k", "くも", "kumo", "awan"),
            KanaItem("h_ke", KanaScript.HIRAGANA, KanaGroup.GOJUON, "け", "ke", "k", "けさ", "kesa", "pagi ini"),
            KanaItem("h_ko", KanaScript.HIRAGANA, KanaGroup.GOJUON, "こ", "ko", "k", "こえ", "koe", "suara"),
            // S
            KanaItem("h_sa", KanaScript.HIRAGANA, KanaGroup.GOJUON, "さ", "sa", "s", "さくら", "sakura", "bunga sakura"),
            KanaItem("h_shi", KanaScript.HIRAGANA, KanaGroup.GOJUON, "し", "shi", "s", "しろ", "shiro", "putih"),
            KanaItem("h_su", KanaScript.HIRAGANA, KanaGroup.GOJUON, "す", "su", "s", "すし", "sushi", "sushi"),
            KanaItem("h_se", KanaScript.HIRAGANA, KanaGroup.GOJUON, "せ", "se", "s", "せかい", "sekai", "dunia"),
            KanaItem("h_so", KanaScript.HIRAGANA, KanaGroup.GOJUON, "そ", "so", "s", "そら", "sora", "langit"),
            // T
            KanaItem("h_ta", KanaScript.HIRAGANA, KanaGroup.GOJUON, "た", "ta", "t", "たべる", "taberu", "makan"),
            KanaItem("h_chi", KanaScript.HIRAGANA, KanaGroup.GOJUON, "ち", "chi", "t", "ちず", "chizu", "peta"),
            KanaItem("h_tsu", KanaScript.HIRAGANA, KanaGroup.GOJUON, "つ", "tsu", "t", "つき", "tsuki", "bulan"),
            KanaItem("h_te", KanaScript.HIRAGANA, KanaGroup.GOJUON, "て", "te", "t", "てがみ", "tegami", "surat"),
            KanaItem("h_to", KanaScript.HIRAGANA, KanaGroup.GOJUON, "と", "to", "t", "とり", "tori", "burung"),
            // N
            KanaItem("h_na", KanaScript.HIRAGANA, KanaGroup.GOJUON, "な", "na", "n", "なつ", "natsu", "musim panas"),
            KanaItem("h_ni", KanaScript.HIRAGANA, KanaGroup.GOJUON, "に", "ni", "n", "にく", "niku", "daging"),
            KanaItem("h_nu", KanaScript.HIRAGANA, KanaGroup.GOJUON, "ぬ", "nu", "n", "ぬの", "nuno", "kain"),
            KanaItem("h_ne", KanaScript.HIRAGANA, KanaGroup.GOJUON, "ね", "ne", "n", "ねこ", "neko", "kucing"),
            KanaItem("h_no", KanaScript.HIRAGANA, KanaGroup.GOJUON, "の", "no", "n", "のむ", "nomu", "minum"),
            // H
            KanaItem("h_ha", KanaScript.HIRAGANA, KanaGroup.GOJUON, "は", "ha", "h", "はな", "hana", "bunga"),
            KanaItem("h_hi", KanaScript.HIRAGANA, KanaGroup.GOJUON, "ひ", "hi", "h", "ひと", "hito", "orang"),
            KanaItem("h_fu", KanaScript.HIRAGANA, KanaGroup.GOJUON, "ふ", "fu", "h", "ふゆ", "fuyu", "musim dingin"),
            KanaItem("h_he", KanaScript.HIRAGANA, KanaGroup.GOJUON, "へ", "he", "h", "へや", "heya", "kamar"),
            KanaItem("h_ho", KanaScript.HIRAGANA, KanaGroup.GOJUON, "ほ", "ho", "h", "ほし", "hoshi", "bintang"),
            // M
            KanaItem("h_ma", KanaScript.HIRAGANA, KanaGroup.GOJUON, "ま", "ma", "m", "まち", "machi", "kota"),
            KanaItem("h_mi", KanaScript.HIRAGANA, KanaGroup.GOJUON, "み", "mi", "m", "みず", "mizu", "air"),
            KanaItem("h_mu", KanaScript.HIRAGANA, KanaGroup.GOJUON, "む", "mu", "m", "むし", "mushi", "serangga"),
            KanaItem("h_me", KanaScript.HIRAGANA, KanaGroup.GOJUON, "め", "me", "m", "め", "me", "mata"),
            KanaItem("h_mo", KanaScript.HIRAGANA, KanaGroup.GOJUON, "も", "mo", "m", "もり", "mori", "hutan"),
            // Y
            KanaItem("h_ya", KanaScript.HIRAGANA, KanaGroup.GOJUON, "や", "ya", "y", "やま", "yama", "gunung"),
            KanaItem("h_yu", KanaScript.HIRAGANA, KanaGroup.GOJUON, "ゆ", "yu", "y", "ゆき", "yuki", "salju"),
            KanaItem("h_yo", KanaScript.HIRAGANA, KanaGroup.GOJUON, "よ", "yo", "y", "よる", "yoru", "malam"),
            // R
            KanaItem("h_ra", KanaScript.HIRAGANA, KanaGroup.GOJUON, "ら", "ra", "r", "らいねん", "rainen", "tahun depan"),
            KanaItem("h_ri", KanaScript.HIRAGANA, KanaGroup.GOJUON, "り", "ri", "r", "りんご", "ringo", "apel"),
            KanaItem("h_ru", KanaScript.HIRAGANA, KanaGroup.GOJUON, "る", "ru", "r", "るす", "rusu", "tidak di rumah"),
            KanaItem("h_re", KanaScript.HIRAGANA, KanaGroup.GOJUON, "れ", "re", "r", "れきし", "rekishi", "sejarah"),
            KanaItem("h_ro", KanaScript.HIRAGANA, KanaGroup.GOJUON, "ろ", "ro", "r", "ろく", "roku", "enam"),
            // W + N
            KanaItem("h_wa", KanaScript.HIRAGANA, KanaGroup.GOJUON, "わ", "wa", "w", "わたし", "watashi", "saya"),
            KanaItem("h_wo", KanaScript.HIRAGANA, KanaGroup.GOJUON, "を", "wo", "w", "ほんを", "hon wo", "partikel objek"),
            KanaItem("h_n", KanaScript.HIRAGANA, KanaGroup.GOJUON, "ん", "n", "w", "ほん", "hon", "buku")
        )

        val dakuten = listOf(
            KanaItem("h_ga", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "が", "ga", "g", "がくせい", "gakusei", "pelajar"),
            KanaItem("h_gi", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぎ", "gi", "g", "ぎんこう", "ginkou", "bank"),
            KanaItem("h_gu", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぐ", "gu", "g", "ぐあい", "guai", "kondisi"),
            KanaItem("h_ge", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "げ", "ge", "g", "げんき", "genki", "sehat"),
            KanaItem("h_go", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ご", "go", "g", "ごはん", "gohan", "nasi"),
            KanaItem("h_za", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ざ", "za", "z", "ざっし", "zasshi", "majalah"),
            KanaItem("h_ji", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "じ", "ji", "z", "じかん", "jikan", "waktu"),
            KanaItem("h_zu", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ず", "zu", "z", "ずいぶん", "zuibun", "sangat"),
            KanaItem("h_ze", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぜ", "ze", "z", "ぜろ", "zero", "nol"),
            KanaItem("h_zo", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぞ", "zo", "z", "ぞう", "zou", "gajah"),
            KanaItem("h_da", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "だ", "da", "d", "だいがく", "daigaku", "universitas"),
            KanaItem("h_dji", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぢ", "ji", "d", "はなぢ", "hanaji", "mimisan"),
            KanaItem("h_dzu", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "づ", "zu", "d", "つづく", "tsuzuku", "berlanjut"),
            KanaItem("h_de", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "で", "de", "d", "でんしゃ", "densha", "kereta"),
            KanaItem("h_do", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ど", "do", "d", "どれ", "dore", "yang mana"),
            KanaItem("h_ba", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ば", "ba", "b", "ばしょ", "basho", "tempat"),
            KanaItem("h_bi", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "び", "bi", "b", "びょういん", "byouin", "rumah sakit"),
            KanaItem("h_bu", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぶ", "bu", "b", "ぶんか", "bunka", "budaya"),
            KanaItem("h_be", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "べ", "be", "b", "べんきょう", "benkyou", "belajar"),
            KanaItem("h_bo", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぼ", "bo", "b", "ぼうし", "boushi", "topi"),
            KanaItem("h_pa", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぱ", "pa", "p", "ぱん", "pan", "roti"),
            KanaItem("h_pi", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぴ", "pi", "p", "ぴかぴか", "pikapika", "berkilau"),
            KanaItem("h_pu", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぷ", "pu", "p", "てんぷら", "tenpura", "tempura"),
            KanaItem("h_pe", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぺ", "pe", "p", "ぺこぺこ", "pekopeko", "lapar"),
            KanaItem("h_po", KanaScript.HIRAGANA, KanaGroup.DAKUTEN, "ぽ", "po", "p", "さんぽ", "sanpo", "jalan santai")
        )

        val yoon = listOf(
            KanaItem("h_kya", KanaScript.HIRAGANA, KanaGroup.YOON, "きゃ", "kya", "ky", "きゃく", "kyaku", "tamu"),
            KanaItem("h_kyu", KanaScript.HIRAGANA, KanaGroup.YOON, "きゅ", "kyu", "ky", "きゅうり", "kyuuri", "mentimun"),
            KanaItem("h_kyo", KanaScript.HIRAGANA, KanaGroup.YOON, "きょ", "kyo", "ky", "きょう", "kyou", "hari ini"),
            KanaItem("h_sha", KanaScript.HIRAGANA, KanaGroup.YOON, "しゃ", "sha", "sh", "しゃしん", "shashin", "foto"),
            KanaItem("h_shu", KanaScript.HIRAGANA, KanaGroup.YOON, "しゅ", "shu", "sh", "しゅみ", "shumi", "hobi"),
            KanaItem("h_sho", KanaScript.HIRAGANA, KanaGroup.YOON, "しょ", "sho", "sh", "しょくじ", "shokuji", "makan bersama"),
            KanaItem("h_cha", KanaScript.HIRAGANA, KanaGroup.YOON, "ちゃ", "cha", "ch", "おちゃ", "ocha", "teh"),
            KanaItem("h_chu", KanaScript.HIRAGANA, KanaGroup.YOON, "ちゅ", "chu", "ch", "ちゅうい", "chuui", "perhatian"),
            KanaItem("h_cho", KanaScript.HIRAGANA, KanaGroup.YOON, "ちょ", "cho", "ch", "ちょっと", "chotto", "sebentar"),
            KanaItem("h_nya", KanaScript.HIRAGANA, KanaGroup.YOON, "にゃ", "nya", "ny", "にゃあ", "nyaa", "meong"),
            KanaItem("h_nyu", KanaScript.HIRAGANA, KanaGroup.YOON, "にゅ", "nyu", "ny", "にゅうがく", "nyuugaku", "masuk sekolah"),
            KanaItem("h_nyo", KanaScript.HIRAGANA, KanaGroup.YOON, "にょ", "nyo", "ny", "にょろにょろ", "nyoronyoro", "meliuk"),
            KanaItem("h_hya", KanaScript.HIRAGANA, KanaGroup.YOON, "ひゃ", "hya", "hy", "ひゃく", "hyaku", "seratus"),
            KanaItem("h_hyu", KanaScript.HIRAGANA, KanaGroup.YOON, "ひゅ", "hyu", "hy", "ひゅうが", "hyuuga", "sinar mentari"),
            KanaItem("h_hyo", KanaScript.HIRAGANA, KanaGroup.YOON, "ひょ", "hyo", "hy", "ひょう", "hyou", "tabel"),
            KanaItem("h_mya", KanaScript.HIRAGANA, KanaGroup.YOON, "みゃ", "mya", "my", "みゃく", "myaku", "denyut nadi"),
            KanaItem("h_myu", KanaScript.HIRAGANA, KanaGroup.YOON, "みゅ", "myu", "my", "みゅーじっく", "myuujikku", "musik"),
            KanaItem("h_myo", KanaScript.HIRAGANA, KanaGroup.YOON, "みょ", "myo", "my", "みょうじ", "myouji", "nama keluarga"),
            KanaItem("h_rya", KanaScript.HIRAGANA, KanaGroup.YOON, "りゃ", "rya", "ry", "りゃくご", "ryakugo", "singkatan"),
            KanaItem("h_ryu", KanaScript.HIRAGANA, KanaGroup.YOON, "りゅ", "ryu", "ry", "りゅう", "ryuu", "naga"),
            KanaItem("h_ryo", KanaScript.HIRAGANA, KanaGroup.YOON, "りょ", "ryo", "ry", "りょこう", "ryokou", "wisata"),
            KanaItem("h_gya", KanaScript.HIRAGANA, KanaGroup.YOON, "ぎゃ", "gya", "gy", "ぎゃく", "gyaku", "kebalikan"),
            KanaItem("h_gyu", KanaScript.HIRAGANA, KanaGroup.YOON, "ぎゅ", "gyu", "gy", "ぎゅうにく", "gyuuniku", "daging sapi"),
            KanaItem("h_gyo", KanaScript.HIRAGANA, KanaGroup.YOON, "ぎょ", "gyo", "gy", "ぎょうざ", "gyouza", "gyoza"),
            KanaItem("h_ja", KanaScript.HIRAGANA, KanaGroup.YOON, "じゃ", "ja", "j", "じゃあ", "jaa", "kalau begitu"),
            KanaItem("h_ju", KanaScript.HIRAGANA, KanaGroup.YOON, "じゅ", "ju", "j", "じゅう", "juu", "sepuluh"),
            KanaItem("h_jo", KanaScript.HIRAGANA, KanaGroup.YOON, "じょ", "jo", "j", "じょうず", "jouzu", "mahir"),
            KanaItem("h_bya", KanaScript.HIRAGANA, KanaGroup.YOON, "びゃ", "bya", "by", "さんびゃく", "sanbyaku", "tiga ratus"),
            KanaItem("h_byu", KanaScript.HIRAGANA, KanaGroup.YOON, "びゅ", "byu", "by", "びゅう", "byuu", "hembusan"),
            KanaItem("h_byo", KanaScript.HIRAGANA, KanaGroup.YOON, "びょ", "byo", "by", "びょうき", "byouki", "sakit"),
            KanaItem("h_pya", KanaScript.HIRAGANA, KanaGroup.YOON, "ぴゃ", "pya", "py", "ろっぴゃく", "roppyaku", "enam ratus"),
            KanaItem("h_pyu", KanaScript.HIRAGANA, KanaGroup.YOON, "ぴゅ", "pyu", "py", "ぴゅあ", "pyua", "murni"),
            KanaItem("h_pyo", KanaScript.HIRAGANA, KanaGroup.YOON, "ぴょ", "pyo", "py", "ぴょん", "pyon", "lompat")
        )

        return gojuon + dakuten + yoon
    }

    private fun buildKatakana(): List<KanaItem> {
        val gojuon = listOf(
            KanaItem("k_a", KanaScript.KATAKANA, KanaGroup.GOJUON, "ア", "a", "a", "アイス", "aisu", "es krim"),
            KanaItem("k_i", KanaScript.KATAKANA, KanaGroup.GOJUON, "イ", "i", "a", "インドネシア", "indoneshia", "Indonesia"),
            KanaItem("k_u", KanaScript.KATAKANA, KanaGroup.GOJUON, "ウ", "u", "a", "ウェブ", "webu", "web"),
            KanaItem("k_e", KanaScript.KATAKANA, KanaGroup.GOJUON, "エ", "e", "a", "エアコン", "eakon", "AC"),
            KanaItem("k_o", KanaScript.KATAKANA, KanaGroup.GOJUON, "オ", "o", "a", "オレンジ", "orenji", "jeruk"),
            KanaItem("k_ka", KanaScript.KATAKANA, KanaGroup.GOJUON, "カ", "ka", "k", "カメラ", "kamera", "kamera"),
            KanaItem("k_ki", KanaScript.KATAKANA, KanaGroup.GOJUON, "キ", "ki", "k", "キー", "kii", "kunci"),
            KanaItem("k_ku", KanaScript.KATAKANA, KanaGroup.GOJUON, "ク", "ku", "k", "クラス", "kurasu", "kelas"),
            KanaItem("k_ke", KanaScript.KATAKANA, KanaGroup.GOJUON, "ケ", "ke", "k", "ケーキ", "keeki", "kue"),
            KanaItem("k_ko", KanaScript.KATAKANA, KanaGroup.GOJUON, "コ", "ko", "k", "コーヒー", "koohii", "kopi"),
            KanaItem("k_sa", KanaScript.KATAKANA, KanaGroup.GOJUON, "サ", "sa", "s", "サッカー", "sakkaa", "sepak bola"),
            KanaItem("k_shi", KanaScript.KATAKANA, KanaGroup.GOJUON, "シ", "shi", "s", "シャツ", "shatsu", "kemeja"),
            KanaItem("k_su", KanaScript.KATAKANA, KanaGroup.GOJUON, "ス", "su", "s", "スマホ", "sumaho", "ponsel"),
            KanaItem("k_se", KanaScript.KATAKANA, KanaGroup.GOJUON, "セ", "se", "s", "セーター", "seetaa", "sweter"),
            KanaItem("k_so", KanaScript.KATAKANA, KanaGroup.GOJUON, "ソ", "so", "s", "ソファ", "sofa", "sofa"),
            KanaItem("k_ta", KanaScript.KATAKANA, KanaGroup.GOJUON, "タ", "ta", "t", "タクシー", "takushii", "taksi"),
            KanaItem("k_chi", KanaScript.KATAKANA, KanaGroup.GOJUON, "チ", "chi", "t", "チーム", "chiimu", "tim"),
            KanaItem("k_tsu", KanaScript.KATAKANA, KanaGroup.GOJUON, "ツ", "tsu", "t", "ツアー", "tsuaa", "tur"),
            KanaItem("k_te", KanaScript.KATAKANA, KanaGroup.GOJUON, "テ", "te", "t", "テレビ", "terebi", "televisi"),
            KanaItem("k_to", KanaScript.KATAKANA, KanaGroup.GOJUON, "ト", "to", "t", "トマト", "tomato", "tomat"),
            KanaItem("k_na", KanaScript.KATAKANA, KanaGroup.GOJUON, "ナ", "na", "n", "ナイフ", "naifu", "pisau"),
            KanaItem("k_ni", KanaScript.KATAKANA, KanaGroup.GOJUON, "ニ", "ni", "n", "ニュース", "nyuusu", "berita"),
            KanaItem("k_nu", KanaScript.KATAKANA, KanaGroup.GOJUON, "ヌ", "nu", "n", "ヌードル", "nuudoru", "mi"),
            KanaItem("k_ne", KanaScript.KATAKANA, KanaGroup.GOJUON, "ネ", "ne", "n", "ネクタイ", "nekutai", "dasi"),
            KanaItem("k_no", KanaScript.KATAKANA, KanaGroup.GOJUON, "ノ", "no", "n", "ノート", "nooto", "buku catatan"),
            KanaItem("k_ha", KanaScript.KATAKANA, KanaGroup.GOJUON, "ハ", "ha", "h", "ハンカチ", "hankachi", "sapu tangan"),
            KanaItem("k_hi", KanaScript.KATAKANA, KanaGroup.GOJUON, "ヒ", "hi", "h", "ヒント", "hinto", "petunjuk"),
            KanaItem("k_fu", KanaScript.KATAKANA, KanaGroup.GOJUON, "フ", "fu", "h", "フォーク", "fooku", "garpu"),
            KanaItem("k_he", KanaScript.KATAKANA, KanaGroup.GOJUON, "ヘ", "he", "h", "ヘルメット", "herumetto", "helm"),
            KanaItem("k_ho", KanaScript.KATAKANA, KanaGroup.GOJUON, "ホ", "ho", "h", "ホテル", "hoteru", "hotel"),
            KanaItem("k_ma", KanaScript.KATAKANA, KanaGroup.GOJUON, "マ", "ma", "m", "マスク", "masuku", "masker"),
            KanaItem("k_mi", KanaScript.KATAKANA, KanaGroup.GOJUON, "ミ", "mi", "m", "ミルク", "miruku", "susu"),
            KanaItem("k_mu", KanaScript.KATAKANA, KanaGroup.GOJUON, "ム", "mu", "m", "ムード", "muudo", "suasana"),
            KanaItem("k_me", KanaScript.KATAKANA, KanaGroup.GOJUON, "メ", "me", "m", "メール", "meeru", "surel"),
            KanaItem("k_mo", KanaScript.KATAKANA, KanaGroup.GOJUON, "モ", "mo", "m", "メモ", "memo", "catatan"),
            KanaItem("k_ya", KanaScript.KATAKANA, KanaGroup.GOJUON, "ヤ", "ya", "y", "ヤシ", "yashi", "kelapa"),
            KanaItem("k_yu", KanaScript.KATAKANA, KanaGroup.GOJUON, "ユ", "yu", "y", "ユーロ", "yuuro", "euro"),
            KanaItem("k_yo", KanaScript.KATAKANA, KanaGroup.GOJUON, "ヨ", "yo", "y", "ヨーグルト", "yooguruto", "yogurt"),
            KanaItem("k_ra", KanaScript.KATAKANA, KanaGroup.GOJUON, "ラ", "ra", "r", "ラーメン", "raamen", "ramen"),
            KanaItem("k_ri", KanaScript.KATAKANA, KanaGroup.GOJUON, "リ", "ri", "r", "リズム", "rizumu", "irama"),
            KanaItem("k_ru", KanaScript.KATAKANA, KanaGroup.GOJUON, "ル", "ru", "r", "ルール", "ruuru", "aturan"),
            KanaItem("k_re", KanaScript.KATAKANA, KanaGroup.GOJUON, "レ", "re", "r", "レストラン", "resutoran", "restoran"),
            KanaItem("k_ro", KanaScript.KATAKANA, KanaGroup.GOJUON, "ロ", "ro", "r", "ロボット", "robotto", "robot"),
            KanaItem("k_wa", KanaScript.KATAKANA, KanaGroup.GOJUON, "ワ", "wa", "w", "ワイン", "wain", "anggur"),
            KanaItem("k_wo", KanaScript.KATAKANA, KanaGroup.GOJUON, "ヲ", "wo", "w", "ヲタク", "wotaku", "otaku (lama)"),
            KanaItem("k_n", KanaScript.KATAKANA, KanaGroup.GOJUON, "ン", "n", "w", "パン", "pan", "roti")
        )

        val dakuten = listOf(
            KanaItem("k_ga", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ガ", "ga", "g", "ガイド", "gaido", "pemandu"),
            KanaItem("k_gi", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ギ", "gi", "g", "ギター", "gitaa", "gitar"),
            KanaItem("k_gu", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "グ", "gu", "g", "グラス", "gurasu", "gelas"),
            KanaItem("k_ge", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ゲ", "ge", "g", "ゲーム", "geemu", "permainan"),
            KanaItem("k_go", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ゴ", "go", "g", "ゴール", "gooru", "tujuan"),
            KanaItem("k_za", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ザ", "za", "z", "ザ・", "za", "partikel asing"),
            KanaItem("k_ji", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ジ", "ji", "z", "ジーンズ", "jiinzu", "jins"),
            KanaItem("k_zu", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ズ", "zu", "z", "ズボン", "zubon", "celana"),
            KanaItem("k_ze", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ゼ", "ze", "z", "ゼミ", "zemi", "seminar"),
            KanaItem("k_zo", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ゾ", "zo", "z", "ゾーン", "zoon", "zona"),
            KanaItem("k_da", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ダ", "da", "d", "ダンス", "dansu", "tarian"),
            KanaItem("k_dji", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ヂ", "ji", "d", "ヂャ", "jya", "bunyi jarang"),
            KanaItem("k_dzu", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ヅ", "zu", "d", "ヅ", "zu", "bunyi jarang"),
            KanaItem("k_de", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "デ", "de", "d", "デスク", "desuku", "meja"),
            KanaItem("k_do", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ド", "do", "d", "ドア", "doa", "pintu"),
            KanaItem("k_ba", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "バ", "ba", "b", "バス", "basu", "bus"),
            KanaItem("k_bi", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ビ", "bi", "b", "ビル", "biru", "gedung"),
            KanaItem("k_bu", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ブ", "bu", "b", "ブック", "bukku", "buku"),
            KanaItem("k_be", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ベ", "be", "b", "ベッド", "beddo", "tempat tidur"),
            KanaItem("k_bo", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ボ", "bo", "b", "ボール", "booru", "bola"),
            KanaItem("k_pa", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "パ", "pa", "p", "パソコン", "pasokon", "komputer"),
            KanaItem("k_pi", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ピ", "pi", "p", "ピアノ", "piano", "piano"),
            KanaItem("k_pu", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "プ", "pu", "p", "プール", "puuru", "kolam renang"),
            KanaItem("k_pe", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ペ", "pe", "p", "ペン", "pen", "pena"),
            KanaItem("k_po", KanaScript.KATAKANA, KanaGroup.DAKUTEN, "ポ", "po", "p", "ポスト", "posuto", "kotak pos")
        )

        val yoon = listOf(
            KanaItem("k_kya", KanaScript.KATAKANA, KanaGroup.YOON, "キャ", "kya", "ky", "キャンプ", "kyanpu", "berkemah"),
            KanaItem("k_kyu", KanaScript.KATAKANA, KanaGroup.YOON, "キュ", "kyu", "ky", "キュー", "kyuu", "antrean"),
            KanaItem("k_kyo", KanaScript.KATAKANA, KanaGroup.YOON, "キョ", "kyo", "ky", "キョウト", "kyouto", "Kyoto"),
            KanaItem("k_sha", KanaScript.KATAKANA, KanaGroup.YOON, "シャ", "sha", "sh", "シャワー", "shawaa", "shower"),
            KanaItem("k_shu", KanaScript.KATAKANA, KanaGroup.YOON, "シュ", "shu", "sh", "シューズ", "shuuzu", "sepatu"),
            KanaItem("k_sho", KanaScript.KATAKANA, KanaGroup.YOON, "ショ", "sho", "sh", "ショップ", "shoppu", "toko"),
            KanaItem("k_cha", KanaScript.KATAKANA, KanaGroup.YOON, "チャ", "cha", "ch", "チャンス", "chansu", "kesempatan"),
            KanaItem("k_chu", KanaScript.KATAKANA, KanaGroup.YOON, "チュ", "chu", "ch", "チューリップ", "chuurippu", "tulip"),
            KanaItem("k_cho", KanaScript.KATAKANA, KanaGroup.YOON, "チョ", "cho", "ch", "チョコ", "choko", "cokelat"),
            KanaItem("k_nya", KanaScript.KATAKANA, KanaGroup.YOON, "ニャ", "nya", "ny", "ニャー", "nyaa", "meong"),
            KanaItem("k_nyu", KanaScript.KATAKANA, KanaGroup.YOON, "ニュ", "nyu", "ny", "ニュース", "nyuusu", "berita"),
            KanaItem("k_nyo", KanaScript.KATAKANA, KanaGroup.YOON, "ニョ", "nyo", "ny", "ニョッキ", "nyokki", "gnocchi"),
            KanaItem("k_hya", KanaScript.KATAKANA, KanaGroup.YOON, "ヒャ", "hya", "hy", "ヒャク", "hyaku", "seratus"),
            KanaItem("k_hyu", KanaScript.KATAKANA, KanaGroup.YOON, "ヒュ", "hyu", "hy", "ヒューズ", "hyuuzu", "sekring"),
            KanaItem("k_hyo", KanaScript.KATAKANA, KanaGroup.YOON, "ヒョ", "hyo", "hy", "ヒョウ", "hyou", "macan tutul"),
            KanaItem("k_mya", KanaScript.KATAKANA, KanaGroup.YOON, "ミャ", "mya", "my", "ミャンマー", "myanmaa", "Myanmar"),
            KanaItem("k_myu", KanaScript.KATAKANA, KanaGroup.YOON, "ミュ", "myu", "my", "ミュージアム", "myuujiamu", "museum"),
            KanaItem("k_myo", KanaScript.KATAKANA, KanaGroup.YOON, "ミョ", "myo", "my", "ミョウガ", "myouga", "jahe jepang"),
            KanaItem("k_rya", KanaScript.KATAKANA, KanaGroup.YOON, "リャ", "rya", "ry", "リャク", "ryaku", "singkatan"),
            KanaItem("k_ryu", KanaScript.KATAKANA, KanaGroup.YOON, "リュ", "ryu", "ry", "リュック", "ryukku", "ransel"),
            KanaItem("k_ryo", KanaScript.KATAKANA, KanaGroup.YOON, "リョ", "ryo", "ry", "リョウ", "ryou", "asrama"),
            KanaItem("k_gya", KanaScript.KATAKANA, KanaGroup.YOON, "ギャ", "gya", "gy", "ギャグ", "gyagu", "lelucon"),
            KanaItem("k_gyu", KanaScript.KATAKANA, KanaGroup.YOON, "ギュ", "gyu", "gy", "ギュット", "gyutto", "erat"),
            KanaItem("k_gyo", KanaScript.KATAKANA, KanaGroup.YOON, "ギョ", "gyo", "gy", "ギョーザ", "gyooza", "gyoza"),
            KanaItem("k_ja", KanaScript.KATAKANA, KanaGroup.YOON, "ジャ", "ja", "j", "ジャパン", "japan", "Jepang"),
            KanaItem("k_ju", KanaScript.KATAKANA, KanaGroup.YOON, "ジュ", "ju", "j", "ジュース", "juusu", "jus"),
            KanaItem("k_jo", KanaScript.KATAKANA, KanaGroup.YOON, "ジョ", "jo", "j", "ジョギング", "jogingu", "joging"),
            KanaItem("k_bya", KanaScript.KATAKANA, KanaGroup.YOON, "ビャ", "bya", "by", "ビャク", "byaku", "putih"),
            KanaItem("k_byu", KanaScript.KATAKANA, KanaGroup.YOON, "ビュ", "byu", "by", "ビュー", "byuu", "pemandangan"),
            KanaItem("k_byo", KanaScript.KATAKANA, KanaGroup.YOON, "ビョ", "byo", "by", "ビョウ", "byou", "detik"),
            KanaItem("k_pya", KanaScript.KATAKANA, KanaGroup.YOON, "ピャ", "pya", "py", "ピャン", "pyan", "bunyi"),
            KanaItem("k_pyu", KanaScript.KATAKANA, KanaGroup.YOON, "ピュ", "pyu", "py", "ピューマ", "pyuuma", "puma"),
            KanaItem("k_pyo", KanaScript.KATAKANA, KanaGroup.YOON, "ピョ", "pyo", "py", "ピョン", "pyon", "loncat")
        )

        return gojuon + dakuten + yoon
    }
}

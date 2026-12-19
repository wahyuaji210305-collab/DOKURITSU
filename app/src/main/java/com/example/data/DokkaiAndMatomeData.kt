package com.example.data

object DokkaiAndMatomeData {

    // All Dokkai passages are 100% open & free from launch
    val dokkaiList: List<DokkaiPassage> = listOf(
        DokkaiPassage(
            id = "dk_01",
            level = JlptLevel.N5,
            title = "朝の習慣 (Kebiasaan Pagi)",
            subtitle = "Rutinitas harian seorang pelajar mandiri sebelum bekerja.",
            minutesRead = 2,
            tokens = listOf(
                DokkaiToken("私", "わたし", true, "watashi", "Saya", "Kata ganti orang pertama sopan"),
                DokkaiToken("は"),
                DokkaiToken("毎日", "まいにち", true, "mainichi", "Setiap hari", "Keterangan frekuensi waktu"),
                DokkaiToken("、"),
                DokkaiToken("六時", "ろくじ", true, "rokuji", "Pukul enam", "Angka jam: ろく + じ"),
                DokkaiToken("に"),
                DokkaiToken("起きます", "おきます", true, "okimasu", "Bangun tidur", "Bentuk kamus: 起きる (okiru)"),
                DokkaiToken("。"),
                DokkaiToken("冷たい", "つめたい", true, "tsumetai", "Dingin", "Kata sifat-i untuk benda/minuman"),
                DokkaiToken("水", "みず", true, "mizu", "Air", "Kanji dasar N5"),
                DokkaiToken("を"),
                DokkaiToken("飲んで", "のんで", true, "nonde", "Minum lalu...", "Bentuk-Te dari 飲む"),
                DokkaiToken("、"),
                DokkaiToken("三十分", "さんじゅっぷん", true, "sanjuppun", "30 menit", "Perhatikan bunyi ぷん"),
                DokkaiToken("漢字", "かんじ", true, "kanji", "Kanji", "Huruf serapan Tiongkok"),
                DokkaiToken("を"),
                DokkaiToken("勉強します", "べんきょうします", true, "benkyou shimasu", "Belajar", "Bentuk sopan dari 勉強する"),
                DokkaiToken("。"),
                DokkaiToken("少しずつ", "すこしずつ", true, "sukoshi zutsu", "Sedikit demi sedikit", "Pola ~ずつ = bertahap"),
                DokkaiToken("続ける", "つづける", true, "tsuzukeru", "Melanjutkan", "Kunci konsistensi belajar"),
                DokkaiToken("こと"),
                DokkaiToken("が"),
                DokkaiToken("一番", "いちばん", true, "ichiban", "Paling / Nomor satu", "Superlatif"),
                DokkaiToken("大切", "たいせつ", true, "taisetsu", "Penting", "Kata sifat-na"),
                DokkaiToken("です"),
                DokkaiToken("。")
            ),
            fullTranslation = "Setiap hari saya bangun pukul enam. Setelah minum air dingin, saya belajar kanji selama tiga puluh menit. Melanjutkan sedikit demi sedikit adalah hal yang paling penting.",
            question = "この人は毎朝どのくらい漢字を勉強しますか。",
            options = listOf("十分 (10 menit)", "二十分 (20 menit)", "三十分 (30 menit)", "一時間 (1 jam)"),
            correctIndex = 2,
            explanation = "Di dalam bacaan tertulis 「三十分漢字を勉強します」 yang berarti belajar kanji selama 30 menit setiap pagi."
        ),
        DokkaiPassage(
            id = "dk_02",
            level = JlptLevel.N4,
            title = "工場の安全ルール",
            subtitle = "Memo keselamatan kerja harian di Jepang standar JFT-Basic.",
            minutesRead = 3,
            tokens = listOf(
                DokkaiToken("作業", "さぎょう", true, "sagyou", "Pekerjaan / Operasi", "Istilah kerja pabrik"),
                DokkaiToken("を"),
                DokkaiToken("始める", "はじめる", true, "hajimeru", "Memulai", "Kata kerja transitif Grup 2"),
                DokkaiToken("前", "まえ", true, "mae", "Sebelum", "Pola ~前に"),
                DokkaiToken("に"),
                DokkaiToken("、"),
                DokkaiToken("必ず", "かならず", true, "kanarazu", "Pasti / Wajib", "Menekankan keharusan"),
                DokkaiToken("機械", "きかい", true, "kikai", "Mesin", "Kanji penting tempat kerja"),
                DokkaiToken("の"),
                DokkaiToken("状態", "じょうたい", true, "joutai", "Kondisi / Keadaan", "Kata benda formal"),
                DokkaiToken("を"),
                DokkaiToken("確認", "かくにん", true, "kakunin", "Konfirmasi / Periksa", "Sering dipakai di tempat kerja"),
                DokkaiToken("して"),
                DokkaiToken("ください"),
                DokkaiToken("。"),
                DokkaiToken("もし"),
                DokkaiToken("異常", "いじょう", true, "ijou", "Ketidaknormalan", "Anomali atau kerusakan"),
                DokkaiToken("を"),
                DokkaiToken("見つけたら", "みつけたら", true, "mitsuketara", "Jika menemukan", "Bentuk-tara dari 見つける"),
                DokkaiToken("、"),
                DokkaiToken("自分", "じぶん", true, "jibun", "Diri sendiri", "Kata ganti refleksif"),
                DokkaiToken("で"),
                DokkaiToken("直さず", "なおさず", true, "naosazu", "Tanpa memperbaiki", "Bentuk-zu = tanpa melakukan"),
                DokkaiToken("に"),
                DokkaiToken("、"),
                DokkaiToken("すぐ"),
                DokkaiToken("責任者", "せきにんしゃ", true, "sekininsha", "Penanggung jawab", "Supervisor / mandor"),
                DokkaiToken("に"),
                DokkaiToken("連絡", "れんらく", true, "renraku", "Menghubungi", "Melapor / mengabarkan"),
                DokkaiToken("しましょう"),
                DokkaiToken("。")
            ),
            fullTranslation = "Sebelum memulai pekerjaan, wajib periksa kondisi mesin terlebih dahulu. Jika menemukan kejanggalan, jangan diperbaiki sendiri — segera laporkan kepada penanggung jawab.",
            question = "機械に異常を見つけたら、まず何をしますか。",
            options = listOf("自分で直す", "そのまま続ける", "責任者に連絡する", "家に帰る"),
            correctIndex = 2,
            explanation = "Teks menegaskan 「自分で直さずに、すぐ責任者に連絡しましょう」 (jangan perbaiki sendiri, segera hubungi penanggung jawab)."
        ),
        DokkaiPassage(
            id = "dk_03",
            level = JlptLevel.N3,
            title = "独学で合格するコツ",
            subtitle = "Strategi lulus JLPT secara mandiri dengan metode DOKURITSU.",
            minutesRead = 4,
            tokens = listOf(
                DokkaiToken("独学", "どくがく", true, "dokugaku", "Belajar otodidak", "Belajar mandiri tanpa guru"),
                DokkaiToken("で"),
                DokkaiToken("日本語", "にほんご", true, "nihongo", "Bahasa Jepang", "Kata majemuk dasar"),
                DokkaiToken("を"),
                DokkaiToken("学ぶ", "まなぶ", true, "manabu", "Mempelajari", "Kunyomi kanji 学"),
                DokkaiToken("人", "ひと", true, "hito", "Orang", "Kata benda dasar"),
                DokkaiToken("は"),
                DokkaiToken("、"),
                DokkaiToken("目標", "もくひょう", true, "mokuhyou", "Target / Sasaran", "Tujuan terukur"),
                DokkaiToken("を"),
                DokkaiToken("小さく", "ちいさく", true, "chiisaku", "Menjadi kecil", "Adverbia dari 小さい"),
                DokkaiToken("分ける", "わける", true, "wakeru", "Membagi / Memecah", "Kata kerja Grup 2"),
                DokkaiToken("こと"),
                DokkaiToken("が"),
                DokkaiToken("重要", "じゅうよう", true, "juuyou", "Sangat penting", "Lebih formal dari 大切"),
                DokkaiToken("だ"),
                DokkaiToken("。"),
                DokkaiToken("一度", "いちど", true, "ichido", "Sekali waktu", "Keterangan jumlah"),
                DokkaiToken("に"),
                DokkaiToken("全部", "ぜんぶ", true, "zenbu", "Semuanya", "Seluruhnya"),
                DokkaiToken("覚えよう", "おぼえよう", true, "oboeyou", "Berusaha menghafal", "Bentuk volisional 覚える"),
                DokkaiToken("と"),
                DokkaiToken("する"),
                DokkaiToken("より"),
                DokkaiToken("、"),
                DokkaiToken("復習", "ふくしゅう", true, "fukushuu", "Pengulangan / Review", "Lawan kata dari 予習"),
                DokkaiToken("を"),
                DokkaiToken("繰り返す", "くりかえす", true, "kurikaesu", "Mengulang berkali-kali", "Kunci retensi memori"),
                DokkaiToken("方", "ほう", true, "hou", "Lebih baik / Sisi", "Pola perbandingan 〜方が"),
                DokkaiToken("が"),
                DokkaiToken("効果的", "こうかてき", true, "koukateki", "Efektif", "Kata sifat-na"),
                DokkaiToken("である"),
                DokkaiToken("。")
            ),
            fullTranslation = "Bagi pembelajar bahasa Jepang secara otodidak, memecah target menjadi kecil-kecil itu sangat penting. Daripada mencoba menghafal semuanya sekaligus, mengulang materi berkali-kali jauh lebih efektif.",
            question = "筆者によると、効果的な独学の方法はどれですか。",
            options = listOf("一度に全部覚える", "復習を繰り返す", "目標を作らない", "毎日五時間だけ読む"),
            correctIndex = 1,
            explanation = "Kalimat terakhir menyatakan 「復習を繰り返す方が効果的である」 — mengulang review berkali-kali lebih efektif daripada menghafal semuanya sekaligus."
        )
    )

    // 25 progressive Matome no Mondai questions (5 per level: N5 → N4 → N3 → N2 → N1)
    // Following JFT-Basic standard rising smoothly from daily/workplace basics to native mastery
    val matomeQuestions: List<MatomeQuestion> = listOf(
        // ===== N5 (JFT-Basic Dasar) =====
        MatomeQuestion(
            id = "mt_n5_1", level = JlptLevel.N5, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Dasar · Kehidupan Sehari-hari",
            promptJp = "毎日、朝ごはんを 【食べます】。",
            promptHint = "Pilih cara baca yang benar untuk kata di dalam kurung.",
            options = listOf("のみます", "たべます", "かいます", "みます"), correctIndex = 1,
            explanation = "Kanji 食 dibaca た pada kata kerja 食べる (makan) -> たべます."
        ),
        MatomeQuestion(
            id = "mt_n5_2", level = JlptLevel.N5, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Dasar · Jadwal & Kerja",
            promptJp = "【月曜日】に 仕事が 始まります。",
            promptHint = "Apa cara baca yang tepat untuk hari Senin?",
            options = listOf("かようび", "すいようび", "げつようび", "もくようび"), correctIndex = 2,
            explanation = "月曜日 (げつようび) = Senin, 火曜日 = Selasa, 水曜日 = Rabu, 木曜日 = Kamis."
        ),
        MatomeQuestion(
            id = "mt_n5_3", level = JlptLevel.N5, type = QuestionType.FILL_BLANK,
            jftStandardNote = "JFT-Basic Dasar · Partikel Tempat",
            promptJp = "図書館 （　　） 日本語を 勉強します。",
            promptHint = "Pilih partikel yang tepat untuk lokasi aktivitas.",
            options = listOf("へ", "を", "で", "から"), correctIndex = 2,
            explanation = "Partikel で menandai tempat dilakukannya aktivitas aktif seperti 勉強します."
        ),
        MatomeQuestion(
            id = "mt_n5_4", level = JlptLevel.N5, type = QuestionType.FILL_BLANK,
            jftStandardNote = "JFT-Basic Dasar · Transportasi",
            promptJp = "会社まで 電車 （　　） 行きます。",
            promptHint = "Pilih partikel alat transportasi.",
            options = listOf("に", "で", "が", "の"), correctIndex = 1,
            explanation = "Partikel で setelah nama kendaraan menyatakan 'naik (alat transportasi)'."
        ),
        MatomeQuestion(
            id = "mt_n5_5", level = JlptLevel.N5, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "JFT-Basic Dasar · Kalimat Dasar",
            promptJp = "Susun potongan berikut menjadi kalimat yang benar:",
            promptHint = "Arti: 'Saya pergi ke Jepang bersama teman.'",
            options = emptyList(),
            orderTokens = listOf("友達と", "日本へ", "私は", "行きます。"),
            correctOrder = listOf(2, 0, 1, 3),
            explanation = "Urutan alami: Subjek (私は) + Bersama siapa (友達と) + Tujuan (日本へ) + Kata kerja (行きます。)."
        ),

        // ===== N4 (JFT-Basic Lanjutan — naik satu tingkat dari N5) =====
        MatomeQuestion(
            id = "mt_n4_1", level = JlptLevel.N4, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Lanjutan · Situasi Kerja",
            promptJp = "会議の 【準備】は もう 終わりました。",
            promptHint = "Pilih cara baca untuk 'persiapan'.",
            options = listOf("じゅんび", "よてい", "かくにん", "れんらく"), correctIndex = 0,
            explanation = "準備 dibaca じゅんび (persiapan). 予定 = rencana, 確認 = konfirmasi, 連絡 = menghubungi."
        ),
        MatomeQuestion(
            id = "mt_n4_2", level = JlptLevel.N4, type = QuestionType.FILL_BLANK,
            jftStandardNote = "JFT-Basic Lanjutan · Kewajiban Kerja",
            promptJp = "工場では 毎日 安全を 確認 （　　　　）。",
            promptHint = "Pilih bentuk kewajiban yang tepat.",
            options = listOf("してもいいです", "しなければなりません", "したことがあります", "したほうがいいません"), correctIndex = 1,
            explanation = "Pola 〜なければなりません menyatakan keharusan/kewajiban di tempat kerja."
        ),
        MatomeQuestion(
            id = "mt_n4_3", level = JlptLevel.N4, type = QuestionType.FILL_BLANK,
            jftStandardNote = "JFT-Basic Lanjutan · Etika Kerja",
            promptJp = "遅れる ときは 必ず 部長に （　　） してください。",
            promptHint = "Kosakata yang cocok saat akan terlambat:",
            options = listOf("約束", "経験", "連絡", "習慣"), correctIndex = 2,
            explanation = "連絡する (renraku suru) artinya menghubungi atau memberi kabar."
        ),
        MatomeQuestion(
            id = "mt_n4_4", level = JlptLevel.N4, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Lanjutan · Pengalaman",
            promptJp = "日本で 働く 【経験】が あります。",
            promptHint = "Apa cara baca kata 'pengalaman'?",
            options = listOf("けいかく", "けいけん", "けんきゅう", "けっこん"), correctIndex = 1,
            explanation = "経験 dibaca けいけん (keiken) yang artinya pengalaman kerja atau hidup."
        ),
        MatomeQuestion(
            id = "mt_n4_5", level = JlptLevel.N4, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "JFT-Basic Lanjutan · Pola Pengalaman",
            promptJp = "Susun potongan berikut menjadi kalimat yang benar:",
            promptHint = "Arti: 'Saya pernah mendaki Gunung Fuji.'",
            options = emptyList(),
            orderTokens = listOf("ことが", "富士山に", "あります。", "登った"),
            correctOrder = listOf(1, 3, 0, 2),
            explanation = "Pola pengalaman: Tempat + に + KK Bentuk-Ta (登った) + ことがあります."
        ),

        // ===== N3 (JFT-Basic Menengah / Pro) =====
        MatomeQuestion(
            id = "mt_n3_1", level = JlptLevel.N3, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · Naik dari N4 (N3)",
            promptJp = "自分で 【独立】して 日本語を 学びます。",
            promptHint = "Apa cara baca dan arti kanji nama aplikasi ini?",
            options = listOf("どくりつ (mandiri)", "どりょく (usaha)", "どくがく (otodidak)", "とくべつ (istimewa)"), correctIndex = 0,
            explanation = "独立 dibaca どくりつ (dokuritsu), yang berarti mandiri atau independen."
        ),
        MatomeQuestion(
            id = "mt_n3_2", level = JlptLevel.N3, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic · Kebiasaan Mandiri",
            promptJp = "毎日 少しずつ 復習する （　　　） しています。",
            promptHint = "Pola menyatakan upaya membentuk kebiasaan:",
            options = listOf("ために", "ように", "おかげで", "ことに"), correctIndex = 1,
            explanation = "Pola 〜ようにしている menyatakan upaya sadar dan berkelanjutan untuk menjaga kebiasaan baik."
        ),
        MatomeQuestion(
            id = "mt_n3_3", level = JlptLevel.N3, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · Problem Solving",
            promptJp = "チームで 問題を 早く 【解決】しました。",
            promptHint = "Cara baca kata 'penyelesaian':",
            options = listOf("かいけつ", "かいてき", "かいつう", "かいしゅう"), correctIndex = 0,
            explanation = "解決 dibaca かいけつ (kaiketsu) artinya penyelesaian atau solusi masalah."
        ),
        MatomeQuestion(
            id = "mt_n3_4", level = JlptLevel.N3, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic · Perubahan Situasi",
            promptJp = "雨の （　　　） で、作業が 止まりました。",
            promptHint = "Pilih ungkapan sebab negatif:",
            options = listOf("おかげ", "せい", "ためか", "はず"), correctIndex = 1,
            explanation = "〜せいで dipakai untuk sebab yang mengakibatkan hal kurang baik / terganggu."
        ),
        MatomeQuestion(
            id = "mt_n3_5", level = JlptLevel.N3, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "Standar JFT-Basic · Tata Bahasa N3",
            promptJp = "Susun potongan berikut menjadi kalimat yang benar:",
            promptHint = "Arti: 'Berkat berusaha setiap hari, saya mulai mengerti.'",
            options = emptyList(),
            orderTokens = listOf("わかるように", "毎日努力した", "おかげで、", "なりました。"),
            correctOrder = listOf(1, 2, 0, 3),
            explanation = "Struktur: Sebab positif (毎日努力した おかげで) + Perubahan kemampuan (わかるように なりました)."
        ),

        // ===== N2 (JFT-Basic Menengah Atas / Bisnis) =====
        MatomeQuestion(
            id = "mt_n2_1", level = JlptLevel.N2, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · Bisnis N2",
            promptJp = "新しい 業務の 提案を 【検討】して おります。",
            promptHint = "Istilah bisnis JLPT N2:",
            options = listOf("かいぜん", "はあく", "けんとう", "こうしょう"), correctIndex = 2,
            explanation = "検討 dibaca けんとう (kentou), artinya meninjau atau mempertimbangkan usulan secara matang."
        ),
        MatomeQuestion(
            id = "mt_n2_2", level = JlptLevel.N2, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · Evaluasi Kerja",
            promptJp = "現場の 状況を 正確に 【把握】してください。",
            promptHint = "Cara baca untuk 'memahami secara utuh':",
            options = listOf("はあく", "はいしゃく", "はんえい", "はっき"), correctIndex = 0,
            explanation = "把握 dibaca はあく (haaku), sering digunakan dalam pelaporan manajemen."
        ),
        MatomeQuestion(
            id = "mt_n2_3", level = JlptLevel.N2, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic · Formal N2",
            promptJp = "スケジュールを 決める （　　　）、予算を 確認しましょう。",
            promptHint = "Ungkapan formal 'dalam rangka / ketika melakukan':",
            options = listOf("に際して", "にもかかわらず", "をはじめ", "に沿って"), correctIndex = 0,
            explanation = "〜に際して dipakai dalam konteks formal bisnis untuk menyatakan 'pada saat / dalam rangka'."
        ),
        MatomeQuestion(
            id = "mt_n2_4", level = JlptLevel.N2, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic · Kontras N2",
            promptJp = "忙しい （　　　　　）、ご参加いただき ありがとう ございます。",
            promptHint = "Sapaan sopan 'meskipun sedang sibuk':",
            options = listOf("どころか", "にもかかわらず", "おかげで", "に応じて"), correctIndex = 1,
            explanation = "〜にもかかわらず bermakna 'walaupun / meskipun' dengan nuansa menghargai usaha lawan bicara."
        ),
        MatomeQuestion(
            id = "mt_n2_5", level = JlptLevel.N2, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "Standar JFT-Basic · Proposal Bisnis",
            promptJp = "Susun potongan berikut menjadi kalimat bisnis yang benar:",
            promptHint = "Arti: 'Mari memperbaiki prosedur kerja agar tidak terjadi kesalahan.'",
            options = emptyList(),
            orderTokens = listOf("改善しましょう。", "業務手順を", "ミスが起きないように", "早急に"),
            correctOrder = listOf(2, 3, 1, 0),
            explanation = "Tujuan (ミスが起きないように) + Adverbia (早急に) + Objek (業務手順を) + Ajakan (改善しましょう)."
        ),

        // ===== N1 (JFT-Basic Level Tertinggi / Native) =====
        MatomeQuestion(
            id = "mt_n1_1", level = JlptLevel.N1, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic Tertinggi · N1",
            promptJp = "練習の 効果が 【顕著】に 表れた。",
            promptHint = "Pilih bacaan untuk 'menyolok / sangat jelas':",
            options = listOf("けんちょ", "けんきょ", "けんこう", "けんそん"), correctIndex = 0,
            explanation = "顕著 (けんちょ) berarti sangat jelas atau mencolok. Jangan tertukar dengan 謙虚 (けんきょ = rendah hati)."
        ),
        MatomeQuestion(
            id = "mt_n1_2", level = JlptLevel.N1, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic Tertinggi · N1",
            promptJp = "全範囲を 【網羅】した 教材である。",
            promptHint = "Arti: mencakup keseluruhan secara menyeluruh.",
            options = listOf("もうら", "まきこむ", "網掛け", "もうふ"), correctIndex = 0,
            explanation = "網羅 dibaca もうら (moura) yang berarti merangkum atau mencakup seluruh cakupan."
        ),
        MatomeQuestion(
            id = "mt_n1_3", level = JlptLevel.N1, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic Tertinggi · Wacana N1",
            promptJp = "彼の 努力は 称賛に （　　　）。",
            promptHint = "Ungkapan N1 'layak untuk dipuji':",
            options = listOf("値する", "限らない", "至らない", "過ぎない"), correctIndex = 0,
            explanation = "〜に値する (ni ataisuru) adalah pola N1 bermakna 'patut / layak untuk mendapatkan'."
        ),
        MatomeQuestion(
            id = "mt_n1_4", level = JlptLevel.N1, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic Tertinggi · Gaya Tulis N1",
            promptJp = "どんな 困難が （　　　　）、自分の 信念を 貫く。",
            promptHint = "Pola sastra/formal 'tidak peduli seberat apa pun':",
            options = listOf("あろうとも", "あるまじき", "ありつつも", "あればこそ"), correctIndex = 0,
            explanation = "〜うとも / あろうとも menyatakan 'meskipun ada / betapa pun ... tidak akan berubah'."
        ),
        MatomeQuestion(
            id = "mt_n1_5", level = JlptLevel.N1, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "Standar JFT-Basic Tertinggi · Nuansa Native",
            promptJp = "Susun potongan berikut menjadi kalimat tingkat N1:",
            promptHint = "Arti: 'Tidak dapat disangkal bahwa pengulangan harian menghasilkan hasil besar.'",
            options = emptyList(),
            orderTokens = listOf("生むことは", "日々の積み重ねが", "否めない。", "大きな成果を"),
            correctOrder = listOf(1, 3, 0, 2),
            explanation = "Struktur N1: Subjek (日々の積み重ねが) + Objek (大きな成果を) + Nominalisasi (生むことは) + Predikat (否めない = tak dapat disangkal)."
        )
    )
}

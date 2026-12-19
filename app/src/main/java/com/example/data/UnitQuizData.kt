package com.example.data

object UnitQuizData {

    // 44 strictly unique Matome / Unit Quiz questions (4 per vocab unit × 11 vocab units)
    // ZERO duplicate ids or promptJp strings anywhere across units or levels.
    // Follows JFT-Basic progression: N5 U1 easiest -> N5 U2 -> N5 U3 -> N4 -> N3 -> N2 -> N1 U2 hardest.
    val allQuestions: List<MatomeQuestion> = listOf(
        // ===== N5 Unit 1 (4 questions — Dasar: makan, minum, pergi, sekolah, waktu) =====
        MatomeQuestion(
            id = "qz_n5_u1_1", level = JlptLevel.N5, unit = 1, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 1",
            promptJp = "毎日、朝ごはんを 【食べます】。",
            promptHint = "Pilih cara baca yang benar untuk kata di dalam kurung.",
            options = listOf("のみます", "たべます", "かいます", "みます"), correctIndex = 1,
            explanation = "Kanji 食 dibaca た pada kata kerja 食べる (makan) -> たべます."
        ),
        MatomeQuestion(
            id = "qz_n5_u1_2", level = JlptLevel.N5, unit = 1, type = QuestionType.FILL_BLANK,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 1",
            promptJp = "図書館 （　　） 日本語を 勉強します。",
            promptHint = "Pilih partikel yang tepat untuk lokasi aktivitas.",
            options = listOf("へ", "を", "で", "から"), correctIndex = 2,
            explanation = "Partikel で menandai tempat dilakukannya aktivitas aktif seperti 勉強します."
        ),
        MatomeQuestion(
            id = "qz_n5_u1_3", level = JlptLevel.N5, unit = 1, type = QuestionType.FILL_BLANK,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 1",
            promptJp = "会社まで 電車 （　　） 行きます。",
            promptHint = "Pilih partikel alat transportasi.",
            options = listOf("に", "で", "が", "の"), correctIndex = 1,
            explanation = "Partikel で setelah nama kendaraan menyatakan 'naik (alat transportasi)'."
        ),
        MatomeQuestion(
            id = "qz_n5_u1_4", level = JlptLevel.N5, unit = 1, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 1",
            promptJp = "Susun kalimat N5 U1: 'Saya pergi ke sekolah bersama teman.'",
            promptHint = "Ketuk potongan kata sesuai urutan alami bahasa Jepang.",
            options = emptyList(),
            orderTokens = listOf("友達と", "学校へ", "私は", "行きます。"),
            correctOrder = listOf(2, 0, 1, 3),
            explanation = "Urutan alami: Subjek (私は) + Bersama siapa (友達と) + Tujuan (学校へ) + Kata kerja (行きます。)."
        ),

        // ===== N5 Unit 2 (4 questions — Rutinitas harian: bangun, kerja, kamar, mandi, kunci) =====
        MatomeQuestion(
            id = "qz_n5_u2_1", level = JlptLevel.N5, unit = 2, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 2",
            promptJp = "毎朝 六時に 【起きます】。",
            promptHint = "Apa cara baca kata kerja 'bangun tidur'?",
            options = listOf("ねます", "おきます", "やすみます", "かえります"), correctIndex = 1,
            explanation = "起きる dibaca おきる (bangun tidur), bentuk sopannya おきます."
        ),
        MatomeQuestion(
            id = "qz_n5_u2_2", level = JlptLevel.N5, unit = 2, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 2",
            promptJp = "土曜日に 部屋を 【掃除】します。",
            promptHint = "Pilih bacaan yang benar untuk 'bersih-bersih'.",
            options = listOf("そうじ", "せんたく", "りょうり", "かいもの"), correctIndex = 0,
            explanation = "掃除 dibaca そうじ (souji) artinya membersihkan / bersih-bersih."
        ),
        MatomeQuestion(
            id = "qz_n5_u2_3", level = JlptLevel.N5, unit = 2, type = QuestionType.FILL_BLANK,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 2",
            promptJp = "暑いので、窓を （　　　） ください。",
            promptHint = "Pilih kata kerja untuk 'membuka' jendela.",
            options = listOf("しめて", "あけて", "あらって", "つかって"), correctIndex = 1,
            explanation = "開ける (あける) berarti membuka; bentuk-Te + ください menjadi あけてください."
        ),
        MatomeQuestion(
            id = "qz_n5_u2_4", level = JlptLevel.N5, unit = 2, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 2",
            promptJp = "Susun kalimat N5 U2: 'Sebelum makan saya mencuci tangan.'",
            promptHint = "Rangkai empat potongan sesuai urutan waktu.",
            options = emptyList(),
            orderTokens = listOf("手を", "食事の", "洗います。", "前に"),
            correctOrder = listOf(1, 3, 0, 2),
            explanation = "Pola 〜の前に (sebelum): 食事の前に + Objek (手を) + Kata kerja (洗います。)."
        ),

        // ===== N5 Unit 3 (4 questions — Waktu, tempat umum, cuaca) =====
        MatomeQuestion(
            id = "qz_n5_u3_1", level = JlptLevel.N5, unit = 3, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 3",
            promptJp = "頭が 痛いので 【病院】へ 行きます。",
            promptHint = "Pilih cara baca untuk 'rumah sakit'.",
            options = listOf("びょういん", "ぎんこう", "くうこう", "としょかん"), correctIndex = 0,
            explanation = "病院 dibaca びょういん (byouin). Perhatikan panjang vokal おう."
        ),
        MatomeQuestion(
            id = "qz_n5_u3_2", level = JlptLevel.N5, unit = 3, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 3",
            promptJp = "切手を 買うために 【郵便局】へ 行きました。",
            promptHint = "Apa bacaan yang tepat untuk 'kantor pos'?",
            options = listOf("ゆうびんきょく", "こうえん", "がっこう", "びょういん"), correctIndex = 0,
            explanation = "郵便局 dibaca ゆうびんきょく (yuubinkyoku) = kantor pos."
        ),
        MatomeQuestion(
            id = "qz_n5_u3_3", level = JlptLevel.N5, unit = 3, type = QuestionType.FILL_BLANK,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 3",
            promptJp = "北海道で 初めて （　　） を 見ました。",
            promptHint = "Cuaca musim dingin khas Hokkaido:",
            options = listOf("あめ", "ゆき", "かぜ", "はれ"), correctIndex = 1,
            explanation = "雪 (ゆき) berarti salju, sedangkan 雨 = hujan, 風 = angin, 晴れ = cerah."
        ),
        MatomeQuestion(
            id = "qz_n5_u3_4", level = JlptLevel.N5, unit = 3, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "JFT-Basic Dasar · N5 Unit 3",
            promptJp = "Susun kalimat N5 U3: 'Besok ramalan cuacanya cerah.'",
            promptHint = "Susun dari keterangan waktu ke predikat.",
            options = emptyList(),
            orderTokens = listOf("予報です。", "明日は", "晴れの", "天気"),
            correctOrder = listOf(1, 2, 3, 0),
            explanation = "Kalimat lengkap: 明日は 晴れの 天気予報です。"
        ),

        // ===== N4 Unit 1 (4 questions — Kerja harian: persiapan, pengalaman, keselamatan, cek) =====
        MatomeQuestion(
            id = "qz_n4_u1_1", level = JlptLevel.N4, unit = 1, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Lanjutan · N4 Unit 1",
            promptJp = "会議の 【準備】は もう 終わりました。",
            promptHint = "Pilih cara baca untuk 'persiapan'.",
            options = listOf("じゅんび", "よてい", "かくにん", "れんらく"), correctIndex = 0,
            explanation = "準備 dibaca じゅんび (persiapan). 予定 = rencana, 確認 = konfirmasi, 連絡 = menghubungi."
        ),
        MatomeQuestion(
            id = "qz_n4_u1_2", level = JlptLevel.N4, unit = 1, type = QuestionType.FILL_BLANK,
            jftStandardNote = "JFT-Basic Lanjutan · N4 Unit 1",
            promptJp = "工場では 毎日 安全を 確認 （　　　　）。",
            promptHint = "Pilih bentuk kewajiban yang tepat.",
            options = listOf("してもいいです", "しなければなりません", "したことがあります", "したほうがいいません"), correctIndex = 1,
            explanation = "Pola 〜なければなりません menyatakan keharusan/kewajiban di tempat kerja."
        ),
        MatomeQuestion(
            id = "qz_n4_u1_3", level = JlptLevel.N4, unit = 1, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Lanjutan · N4 Unit 1",
            promptJp = "日本で 働く 【経験】が あります。",
            promptHint = "Apa cara baca kata 'pengalaman'?",
            options = listOf("けいかく", "けいけん", "けんきゅう", "けっこん"), correctIndex = 1,
            explanation = "経験 dibaca けいけん (keiken) yang artinya pengalaman kerja atau hidup."
        ),
        MatomeQuestion(
            id = "qz_n4_u1_4", level = JlptLevel.N4, unit = 1, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "JFT-Basic Lanjutan · N4 Unit 1",
            promptJp = "Susun kalimat N4 U1: 'Saya pernah bekerja di pabrik Jepang.'",
            promptHint = "Gunakan pola pengalaman 〜たことがあります.",
            options = emptyList(),
            orderTokens = listOf("ことが", "日本の工場で", "あります。", "働いた"),
            correctOrder = listOf(1, 3, 0, 2),
            explanation = "Pola pengalaman: Lokasi + KK Bentuk-Ta (働いた) + ことがあります."
        ),

        // ===== N4 Unit 2 (4 questions — Diskusi, rapat, dokumen, aturan, opini) =====
        MatomeQuestion(
            id = "qz_n4_u2_1", level = JlptLevel.N4, unit = 2, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Lanjutan · N4 Unit 2",
            promptJp = "先輩に 【相談】したい ことが あります。",
            promptHint = "Pilih bacaan untuk 'berdiskusi / berkonsultasi'.",
            options = listOf("しょうたい", "そうだん", "おうえん", "さんせい"), correctIndex = 1,
            explanation = "相談 dibaca そうだん (soudan) = konsultasi / berdiskusi."
        ),
        MatomeQuestion(
            id = "qz_n4_u2_2", level = JlptLevel.N4, unit = 2, type = QuestionType.FILL_BLANK,
            jftStandardNote = "JFT-Basic Lanjutan · N4 Unit 2",
            promptJp = "上司に 今日の 結果を （　　） します。",
            promptHint = "Kata yang tepat untuk menyampaikan laporan kerja:",
            options = listOf("予約", "報告", "輸入", "反対"), correctIndex = 1,
            explanation = "報告する (ほうこくする) artinya melaporkan hasil pekerjaan kepada atasan."
        ),
        MatomeQuestion(
            id = "qz_n4_u2_3", level = JlptLevel.N4, unit = 2, type = QuestionType.KANJI_READING,
            jftStandardNote = "JFT-Basic Lanjutan · N4 Unit 2",
            promptJp = "日本は 自動車を 外国へ 【輸出】しています。",
            promptHint = "Pilih cara baca untuk 'ekspor'.",
            options = listOf("ゆにゅう", "ゆしゅつ", "りょこう", "あんない"), correctIndex = 1,
            explanation = "輸出 (ゆしゅつ) = ekspor; lawannya adalah 輸入 (ゆにゅう) = impor."
        ),
        MatomeQuestion(
            id = "qz_n4_u2_4", level = JlptLevel.N4, unit = 2, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "JFT-Basic Lanjutan · N4 Unit 2",
            promptJp = "Susun kalimat N4 U2: 'Mari menaati peraturan tempat kerja.'",
            promptHint = "Susun empat potongan kata menjadi ajakan sopan.",
            options = emptyList(),
            orderTokens = listOf("守りましょう。", "職場の", "規則を", "みんな"),
            correctOrder = listOf(3, 1, 2, 0),
            explanation = "Urutan alami: みんな 職場の 規則を 守りましょう。"
        ),

        // ===== N3 Unit 1 (4 questions — Mandiri, solusi, tanggung jawab, prosedur) =====
        MatomeQuestion(
            id = "qz_n3_u1_1", level = JlptLevel.N3, unit = 1, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · N3 Unit 1",
            promptJp = "自分で 【独立】して 日本語を 学びます。",
            promptHint = "Apa cara baca dan arti kanji nama aplikasi ini?",
            options = listOf("どくりつ (mandiri)", "どりょく (usaha)", "どくがく (otodidak)", "とくべつ (istimewa)"), correctIndex = 0,
            explanation = "独立 dibaca どくりつ (dokuritsu), yang berarti mandiri atau independen."
        ),
        MatomeQuestion(
            id = "qz_n3_u1_2", level = JlptLevel.N3, unit = 1, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · N3 Unit 1",
            promptJp = "チームで 問題を 早く 【解決】しました。",
            promptHint = "Cara baca kata 'penyelesaian':",
            options = listOf("かいけつ", "かいてき", "かいつう", "かいしゅう"), correctIndex = 0,
            explanation = "解決 dibaca かいけつ (kaiketsu) artinya penyelesaian atau solusi masalah."
        ),
        MatomeQuestion(
            id = "qz_n3_u1_3", level = JlptLevel.N3, unit = 1, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic · N3 Unit 1",
            promptJp = "毎日 少しずつ 復習する （　　　） しています。",
            promptHint = "Pola N3 menyatakan upaya membentuk kebiasaan:",
            options = listOf("ために", "ように", "おかげで", "ことに"), correctIndex = 1,
            explanation = "Pola 〜ようにしている menyatakan upaya sadar dan berkelanjutan untuk menjaga kebiasaan baik."
        ),
        MatomeQuestion(
            id = "qz_n3_u1_4", level = JlptLevel.N3, unit = 1, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "Standar JFT-Basic · N3 Unit 1",
            promptJp = "Susun kalimat N3 U1: 'Berkat berusaha setiap hari, saya mulai mengerti.'",
            promptHint = "Susun klausa sebab positif diikuti perubahan kemampuan.",
            options = emptyList(),
            orderTokens = listOf("わかるように", "毎日努力した", "おかげで、", "なりました。"),
            correctOrder = listOf(1, 2, 0, 3),
            explanation = "Struktur: Sebab positif (毎日努力した おかげで) + Perubahan (わかるように なりました)."
        ),

        // ===== N3 Unit 2 (4 questions — Lingkungan, ekonomi, teknologi, kontrak, survei) =====
        MatomeQuestion(
            id = "qz_n3_u2_1", level = JlptLevel.N3, unit = 2, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · N3 Unit 2",
            promptJp = "働きやすい 【環境】を 整えます。",
            promptHint = "Pilih bacaan yang benar untuk 'lingkungan'.",
            options = listOf("かんきょう", "けいざい", "ぶんか", "ぎじゅつ"), correctIndex = 0,
            explanation = "環境 dibaca かんきょう (kankyou) yang berarti lingkungan."
        ),
        MatomeQuestion(
            id = "qz_n3_u2_2", level = JlptLevel.N3, unit = 2, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · N3 Unit 2",
            promptJp = "データを 詳しく 【分析】しました。",
            promptHint = "Apa cara baca kata 'analisis'?",
            options = listOf("ぶんせき", "ひかく", "ひょうか", "きろく"), correctIndex = 0,
            explanation = "分析 dibaca ぶんせき (bunseki) = analisis data."
        ),
        MatomeQuestion(
            id = "qz_n3_u2_3", level = JlptLevel.N3, unit = 2, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic · N3 Unit 2",
            promptJp = "ビザの 更新を （　　） します。",
            promptHint = "Kata yang tepat untuk 'mengajukan permohonan':",
            options = listOf("普及", "伝統", "申請", "比較"), correctIndex = 2,
            explanation = "申請する (しんせいする) berarti mengajukan permohonan resmi seperti visa atau dokumen."
        ),
        MatomeQuestion(
            id = "qz_n3_u2_4", level = JlptLevel.N3, unit = 2, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "Standar JFT-Basic · N3 Unit 2",
            promptJp = "Susun kalimat N3 U2: 'Saya membaca isi kontrak dengan saksama.'",
            promptHint = "Rangkai objek, keterangan cara, dan kata kerja.",
            options = emptyList(),
            orderTokens = listOf("読みます。", "よく", "契約内容を", "事前に"),
            correctOrder = listOf(3, 2, 1, 0),
            explanation = "Kalimat utuh: 事前に 契約内容を よく 読みます。"
        ),

        // ===== N2 Unit 1 (4 questions — Bisnis, kajian, anggaran, tenggat, kualitas) =====
        MatomeQuestion(
            id = "qz_n2_u1_1", level = JlptLevel.N2, unit = 1, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · Bisnis N2 Unit 1",
            promptJp = "新しい 業務の 提案を 【検討】して おります。",
            promptHint = "Istilah bisnis JLPT N2:",
            options = listOf("かいぜん", "はあく", "けんとう", "こうしょう"), correctIndex = 2,
            explanation = "検討 dibaca けんとう (kentou), artinya meninjau atau mempertimbangkan usulan secara matang."
        ),
        MatomeQuestion(
            id = "qz_n2_u1_2", level = JlptLevel.N2, unit = 1, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · Bisnis N2 Unit 1",
            promptJp = "現場の 状況を 正確に 【把握】してください。",
            promptHint = "Cara baca untuk 'memahami secara utuh':",
            options = listOf("はあく", "はいしゃく", "はんえい", "はっき"), correctIndex = 0,
            explanation = "把握 dibaca はあく (haaku), sering digunakan dalam pelaporan manajemen."
        ),
        MatomeQuestion(
            id = "qz_n2_u1_3", level = JlptLevel.N2, unit = 1, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic · Bisnis N2 Unit 1",
            promptJp = "スケジュールを 決める （　　　）、予算を 確認しましょう。",
            promptHint = "Ungkapan formal 'dalam rangka / ketika melakukan':",
            options = listOf("に際して", "にもかかわらず", "をはじめ", "に沿って"), correctIndex = 0,
            explanation = "〜に際して dipakai dalam konteks formal bisnis untuk menyatakan 'pada saat / dalam rangka'."
        ),
        MatomeQuestion(
            id = "qz_n2_u1_4", level = JlptLevel.N2, unit = 1, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "Standar JFT-Basic · Bisnis N2 Unit 1",
            promptJp = "Susun kalimat N2 U1: 'Mari memperbaiki prosedur kerja agar bebas kesalahan.'",
            promptHint = "Tujuan diikuti adverbia, objek, dan ajakan bisnis.",
            options = emptyList(),
            orderTokens = listOf("改善しましょう。", "業務手順を", "ミスが起きないように", "早急に"),
            correctOrder = listOf(2, 3, 1, 0),
            explanation = "Tujuan (ミスが起きないように) + 早急に + 業務手順を + 改善しましょう。"
        ),

        // ===== N2 Unit 2 (4 questions — Operasional, regulasi, kebijakan, kemitraan) =====
        MatomeQuestion(
            id = "qz_n2_u2_1", level = JlptLevel.N2, unit = 2, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · Bisnis N2 Unit 2",
            promptJp = "法令を 厳格に 【遵守】します。",
            promptHint = "Pilih cara baca untuk 'kepatuhan terhadap aturan'.",
            options = listOf("じゅんしゅ", "ふっきゅう", "ていけつ", "かいせい"), correctIndex = 0,
            explanation = "遵守 dibaca じゅんしゅ (junshu) yang berarti mematuhi peraturan secara ketat."
        ),
        MatomeQuestion(
            id = "qz_n2_u2_2", level = JlptLevel.N2, unit = 2, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic · Bisnis N2 Unit 2",
            promptJp = "システム障害が 一時間以内に 【復旧】しました。",
            promptHint = "Pilih bacaan untuk 'pemulihan sistem'.",
            options = listOf("ふっきゅう", "ほしゅ", "どうにゅう", "かくだい"), correctIndex = 0,
            explanation = "復旧 dibaca ふっきゅう (fukkyuu), berbeda dengan 保守 (ほしゅ = pemeliharaan)."
        ),
        MatomeQuestion(
            id = "qz_n2_u2_3", level = JlptLevel.N2, unit = 2, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic · Bisnis N2 Unit 2",
            promptJp = "再発防止の ため、新しい （　　） を 立てました。",
            promptHint = "Istilah N2 untuk 'langkah penanggulangan':",
            options = listOf("傾向", "根拠", "対策", "見通し"), correctIndex = 2,
            explanation = "対策を立てる (たいさくを たてる) artinya merumuskan langkah penanggulangan."
        ),
        MatomeQuestion(
            id = "qz_n2_u2_4", level = JlptLevel.N2, unit = 2, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "Standar JFT-Basic · Bisnis N2 Unit 2",
            promptJp = "Susun kalimat N2 U2: 'Kedua pihak telah menyepakati isi perjanjian.'",
            promptHint = "Gunakan subjek, objek, dan kata kerja formal.",
            options = emptyList(),
            orderTokens = listOf("合意しました。", "双方が", "内容に", "基本契約の"),
            correctOrder = listOf(1, 3, 2, 0),
            explanation = "Urutan resmi: 双方が 基本契約の 内容に 合意しました。"
        ),

        // ===== N1 Unit 1 (4 questions — Wacana tinggi: 顕著, 網羅, 妥協, 信念) =====
        MatomeQuestion(
            id = "qz_n1_u1_1", level = JlptLevel.N1, unit = 1, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic Tertinggi · N1 Unit 1",
            promptJp = "練習の 効果が 【顕著】に 表れた。",
            promptHint = "Pilih bacaan untuk 'menyolok / sangat jelas':",
            options = listOf("けんちょ", "けんきょ", "けんこう", "けんそん"), correctIndex = 0,
            explanation = "顕著 (けんちょ) berarti sangat jelas atau mencolok. Jangan tertukar dengan 謙虚 (けんきょ = rendah hati)."
        ),
        MatomeQuestion(
            id = "qz_n1_u1_2", level = JlptLevel.N1, unit = 1, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic Tertinggi · N1 Unit 1",
            promptJp = "全範囲を 【網羅】した 教材である。",
            promptHint = "Arti: mencakup keseluruhan secara menyeluruh.",
            options = listOf("もうら", "まきこむ", "あみかけ", "もうふ"), correctIndex = 0,
            explanation = "網羅 dibaca もうら (moura) yang berarti merangkum atau mencakup seluruh cakupan."
        ),
        MatomeQuestion(
            id = "qz_n1_u1_3", level = JlptLevel.N1, unit = 1, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic Tertinggi · N1 Unit 1",
            promptJp = "どんな 困難が （　　　　）、自分の 信念を 貫く。",
            promptHint = "Pola sastra/formal 'tidak peduli seberat apa pun':",
            options = listOf("あろうとも", "あるまじき", "ありつつも", "あればこそ"), correctIndex = 0,
            explanation = "〜うとも / あろうとも menyatakan 'meskipun ada / betapa pun ... tidak akan berubah'."
        ),
        MatomeQuestion(
            id = "qz_n1_u1_4", level = JlptLevel.N1, unit = 1, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "Standar JFT-Basic Tertinggi · N1 Unit 1",
            promptJp = "Susun kalimat N1 U1: 'Tidak dapat disangkal bahwa konsistensi melahirkan hasil besar.'",
            promptHint = "Gunakan struktur nominalisasi formal N1.",
            options = emptyList(),
            orderTokens = listOf("生むことは", "日々の積み重ねが", "否めない。", "大きな成果を"),
            correctOrder = listOf(1, 3, 0, 2),
            explanation = "Struktur N1: 日々の積み重ねが 大きな成果を 生むことは 否めない。"
        ),

        // ===== N1 Unit 2 (4 questions — Nuansa native: 凌駕, 払拭, 是正, 邁進) =====
        MatomeQuestion(
            id = "qz_n1_u2_1", level = JlptLevel.N1, unit = 2, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic Tertinggi · N1 Unit 2",
            promptJp = "今年の 記録は 前年を 【凌駕】した。",
            promptHint = "Pilih cara baca untuk 'melampaui jauh'.",
            options = listOf("りょうが", "とうしゅう", "けねん", "とんざ"), correctIndex = 0,
            explanation = "凌駕 dibaca りょうが (ryouga) = melampaui jauh melesat di atas."
        ),
        MatomeQuestion(
            id = "qz_n1_u2_2", level = JlptLevel.N1, unit = 2, type = QuestionType.KANJI_READING,
            jftStandardNote = "Standar JFT-Basic Tertinggi · N1 Unit 2",
            promptJp = "チームの 不安を 完全に 【払拭】した。",
            promptHint = "Pilih cara baca untuk 'menghapus bersih keraguan'.",
            options = listOf("ふっしょく", "まんえん", "あつれき", "ゆうよ"), correctIndex = 0,
            explanation = "払拭 dibaca ふっしょく (fusshoku) = menyingkirkan atau menghapus keraguan sepenuhnya."
        ),
        MatomeQuestion(
            id = "qz_n1_u2_3", level = JlptLevel.N1, unit = 2, type = QuestionType.FILL_BLANK,
            jftStandardNote = "Standar JFT-Basic Tertinggi · N1 Unit 2",
            promptJp = "部門間の 軋轢を 解消し、格差の （　　） に 取り組む。",
            promptHint = "Pilih kata N1 untuk 'koreksi ketimpangan':",
            options = listOf("是正", "踏襲", "頓挫", "猶予"), correctIndex = 0,
            explanation = "是正 (ぜせい) berarti mengoreksi ketimpangan atau kesalahan menuju kondisi semestinya."
        ),
        MatomeQuestion(
            id = "qz_n1_u2_4", level = JlptLevel.N1, unit = 2, type = QuestionType.SENTENCE_ORDER,
            jftStandardNote = "Standar JFT-Basic Tertinggi · N1 Unit 2",
            promptJp = "Susun kalimat N1 U2: 'Menimbang pelajaran masa lalu, kita melaju ke tujuan.'",
            promptHint = "Gunakan pola N1 〜に鑑みて.",
            options = emptyList(),
            orderTokens = listOf("邁進する。", "過去の教訓に", "目標に向けて", "鑑みて、"),
            correctOrder = listOf(1, 3, 2, 0),
            explanation = "Kalimat utuh N1: 過去の教訓に 鑑みて、目標に向けて 邁進する。"
        )
    )

    fun questionsFor(level: JlptLevel?, unit: Int? = null): List<MatomeQuestion> =
        allQuestions.filter {
            (level == null || it.level == level) && (unit == null || it.unit == unit)
        }
}

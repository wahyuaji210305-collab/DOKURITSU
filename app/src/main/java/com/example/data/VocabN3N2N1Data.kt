package com.example.data

object VocabN3N2N1Data {

    // N3: 2 distinct units × 20 unique items = 40 unique words (JFT-Basic Menengah/Pro)
    val n3Unit1: List<VocabItem> = listOf(
        VocabItem("n3_u1_01", JlptLevel.N3, 1, "解決", "かいけつ", "kaiketsu", "Penyelesaian", "問題を早く解決したいです。", "もんだいをはやくかいけつしたいです。", "Saya ingin segera menyelesaikan masalah.", "Kata Benda / Kerja"),
        VocabItem("n3_u1_02", JlptLevel.N3, 1, "影響", "えいきょう", "eikyou", "Pengaruh / Dampak", "天気は仕事に影響します。", "てんきはしごとにえいきょうします。", "Cuaca memengaruhi pekerjaan.", "Kata Benda / Kerja"),
        VocabItem("n3_u1_03", JlptLevel.N3, 1, "目標", "もくひょう", "mokuhyou", "Target", "今年の目標は合格です。", "ことしのもくひょうはごうかくです。", "Target tahun ini adalah lulus.", "Kata Benda"),
        VocabItem("n3_u1_04", JlptLevel.N3, 1, "努力", "どりょく", "doryoku", "Usaha keras", "毎日の努力が実を結びます。", "まいにちのどりょくがみをむすびます。", "Usaha harian akan membuahkan hasil.", "Kata Benda / Kerja"),
        VocabItem("n3_u1_05", JlptLevel.N3, 1, "独立", "どくりつ", "dokuritsu", "Mandiri", "独立して日本語を学びます。", "どくりつしてにほんごをまなびます。", "Belajar bahasa Jepang secara mandiri.", "Kata Benda / Kerja"),
        VocabItem("n3_u1_06", JlptLevel.N3, 1, "成長", "せいちょう", "seichou", "Pertumbuhan", "一年で大きく成長しました。", "いちねんでおおきくせいちょうしました。", "Berkembang pesat dalam setahun.", "Kata Benda / Kerja"),
        VocabItem("n3_u1_07", JlptLevel.N3, 1, "協力", "きょうりょく", "kyouryoku", "Kerja sama", "チーム全員で協力します。", "ちーむぜんいんできょうりょくします。", "Seluruh tim bekerja sama.", "Kata Benda / Kerja"),
        VocabItem("n3_u1_08", JlptLevel.N3, 1, "責任", "せきにん", "sekinin", "Tanggung jawab", "最後まで責任を持ちます。", "さいごまでせきにんをもちます。", "Bertanggung jawab sampai akhir.", "Kata Benda"),
        VocabItem("n3_u1_09", JlptLevel.N3, 1, "信頼", "しんらい", "shinrai", "Kepercayaan", "同僚から信頼されています。", "どうりょうからしんらいされています。", "Dipercaya oleh rekan kerja.", "Kata Benda / Kerja"),
        VocabItem("n3_u1_10", JlptLevel.N3, 1, "課題", "かだい", "kadai", "Tantangan / Tugas", "残った課題を整理します。", "のこったかだいをせいりします。", "Merapikan tantangan yang tersisa.", "Kata Benda"),
        VocabItem("n3_u1_11", JlptLevel.N3, 1, "機会", "きかい", "kikai", "Kesempatan", "貴重な機会を逃さない。", "きちょうなきかいをのがさない。", "Jangan lewatkan kesempatan berharga.", "Kata Benda"),
        VocabItem("n3_u1_12", JlptLevel.N3, 1, "状況", "じょうきょう", "joukyou", "Situasi / Kondisi", "現在の状況を確認中です。", "げんざいのじょうきょうをかくにんちゅうです。", "Sedang mengecek situasi terkini.", "Kata Benda"),
        VocabItem("n3_u1_13", JlptLevel.N3, 1, "結果", "けっか", "kekka", "Hasil", "努力の結果が出ました。", "どりょくのけっかがでました。", "Hasil kerja keras sudah terlihat.", "Kata Benda"),
        VocabItem("n3_u1_14", JlptLevel.N3, 1, "原因", "げんいん", "genin", "Penyebab", "故障の原因を探しています。", "こしょうのげんいんをさがしています。", "Mencari penyebab kerusakan.", "Kata Benda"),
        VocabItem("n3_u1_15", JlptLevel.N3, 1, "条件", "じょうけん", "jouken", "Syarat / Kondisi", "契約の条件を読みます。", "けいやくのじょうけんをよみます。", "Membaca syarat kontrak.", "Kata Benda"),
        VocabItem("n3_u1_16", JlptLevel.N3, 1, "基準", "きじゅん", "kijun", "Standar", "安全基準を満たしています。", "あんぜんきじゅんをみたしています。", "Memenuhi standar keselamatan.", "Kata Benda"),
        VocabItem("n3_u1_17", JlptLevel.N3, 1, "手順", "てじゅん", "tejun", "Prosedur", "作業の手順を覚えます。", "さぎょうのてじゅんをおぼえます。", "Menghafal prosedur kerja.", "Kata Benda"),
        VocabItem("n3_u1_18", JlptLevel.N3, 1, "効果", "こうか", "kouka", "Efek / Hasil guna", "復習の効果は大きいです。", "ふくしゅうのこうかはおおきいです。", "Efek mengulang pelajaran sangat besar.", "Kata Benda"),
        VocabItem("n3_u1_19", JlptLevel.N3, 1, "判断", "はんだん", "handan", "Pertimbangan / Putusan", "状況を見て判断します。", "じょうきょうをみてはんだんします。", "Memutuskan setelah melihat situasi.", "Kata Benda / Kerja"),
        VocabItem("n3_u1_20", JlptLevel.N3, 1, "表現", "ひょうげん", "hyougen", "Ekspresi", "丁寧な表現を使いましょう。", "ていねいなひょうげんをつかいましょう。", "Gunakan ekspresi yang sopan.", "Kata Benda / Kerja")
    )

    val n3Unit2: List<VocabItem> = listOf(
        VocabItem("n3_u2_01", JlptLevel.N3, 2, "環境", "かんきょう", "kankyou", "Lingkungan", "働きやすい環境を整えます。", "はたらきやすいかんきょうをととのえます。", "Menyiapkan lingkungan kerja yang nyaman.", "Kata Benda"),
        VocabItem("n3_u2_02", JlptLevel.N3, 2, "資源", "しげん", "shigen", "Sumber daya", "資源を大切に使いましょう。", "しげんをたいせつにつかいましょう。", "Mari hemat sumber daya.", "Kata Benda"),
        VocabItem("n3_u2_03", JlptLevel.N3, 2, "経済", "けいざい", "keizai", "Ekonomi", "世界の経済を学んでいます。", "せかいのけいざいをまなんでいます。", "Sedang mempelajari ekonomi dunia.", "Kata Benda"),
        VocabItem("n3_u2_04", JlptLevel.N3, 2, "政治", "せいじ", "seiji", "Politik", "政治のニュースを見ます。", "せいじのにゅーすをみます。", "Menonton berita politik.", "Kata Benda"),
        VocabItem("n3_u2_05", JlptLevel.N3, 2, "文化", "ぶんか", "bunka", "Budaya", "日本の文化に興味があります。", "にほんのぶんかにきょうみがあります。", "Tertarik pada budaya Jepang.", "Kata Benda"),
        VocabItem("n3_u2_06", JlptLevel.N3, 2, "伝統", "でんとう", "dentou", "Tradisi", "伝統を守ることも大切です。", "でんとうをまもることもたいせつです。", "Menjaga tradisi juga penting.", "Kata Benda"),
        VocabItem("n3_u2_07", JlptLevel.N3, 2, "情報", "じょうほう", "jouhou", "Informasi", "正しい情報を集めます。", "ただしいじょうほうをあつめます。", "Mengumpulkan informasi yang tepat.", "Kata Benda"),
        VocabItem("n3_u2_08", JlptLevel.N3, 2, "通信", "つうしん", "tsuushin", "Komunikasi", "通信の状態が良くなりました。", "つうしんのじょうたいがよくなりました。", "Kualitas komunikasi membaik.", "Kata Benda"),
        VocabItem("n3_u2_09", JlptLevel.N3, 2, "技術", "ぎじゅつ", "gijutsu", "Teknologi / Teknik", "新しい技術を身につけます。", "あたらしいぎじゅつをみにつけます。", "Menguasai keterampilan teknis baru.", "Kata Benda"),
        VocabItem("n3_u2_10", JlptLevel.N3, 2, "開発", "かいはつ", "kaihatsu", "Pengembangan", "新製品を開発しています。", "しんせいひんをかいはつしています。", "Sedang mengembangkan produk baru.", "Kata Benda / Kerja"),
        VocabItem("n3_u2_11", JlptLevel.N3, 2, "普及", "ふきゅう", "fukyuu", "Penyebarluasan", "スマホが全国に普及した。", "すまほがぜんこくにふきゅうした。", "Ponsel tersebar luas ke seluruh negeri.", "Kata Benda / Kerja"),
        VocabItem("n3_u2_12", JlptLevel.N3, 2, "調査", "ちょうさ", "chousa", "Survei / Investigasi", "アンケート調査を行います。", "あんけーとちょうさをおこないます。", "Melaksanakan survei kuesioner.", "Kata Benda / Kerja"),
        VocabItem("n3_u2_13", JlptLevel.N3, 2, "分析", "ぶんせき", "bunseki", "Analisis", "データを詳しく分析します。", "でーたをくわしくぶんせきします。", "Menganalisis data secara rinci.", "Kata Benda / Kerja"),
        VocabItem("n3_u2_14", JlptLevel.N3, 2, "評価", "ひょうか", "hyouka", "Evaluasi", "彼の提案は高く評価された。", "かれのていあんはたかくひょうかされた。", "Usulannya mendapat evaluasi tinggi.", "Kata Benda / Kerja"),
        VocabItem("n3_u2_15", JlptLevel.N3, 2, "比較", "ひかく", "hikaku", "Perbandingan", "二つの案を比較しましょう。", "ふたつのあんをひかくしましょう。", "Mari bandingkan kedua rencana.", "Kata Benda / Kerja"),
        VocabItem("n3_u2_16", JlptLevel.N3, 2, "記録", "きろく", "kiroku", "Catatan / Rekam", "日々の勉強を記録します。", "ひびのべんきょうをきろくします。", "Mencatat belajar harian.", "Kata Benda / Kerja"),
        VocabItem("n3_u2_17", JlptLevel.N3, 2, "登録", "とうろく", "touroku", "Pendaftaran", "必要事項を登録してください。", "ひつようじこうをとうろくしてください。", "Silakan daftarkan informasi wajib.", "Kata Benda / Kerja"),
        VocabItem("n3_u2_18", JlptLevel.N3, 2, "契約", "けいやく", "keiyaku", "Kontrak", "契約内容をよく読みます。", "けいやくないようをよくよみます。", "Membaca isi kontrak dengan cermat.", "Kata Benda / Kerja"),
        VocabItem("n3_u2_19", JlptLevel.N3, 2, "保証", "ほしょう", "hoshou", "Jaminan / Garansi", "一年間の保証があります。", "いちねんかんのほしょうがあります。", "Tersedia garansi satu tahun.", "Kata Benda / Kerja"),
        VocabItem("n3_u2_20", JlptLevel.N3, 2, "申請", "しんせい", "shinsei", "Pengajuan", "ビザの更新を申請します。", "びざのこうしんをしんせいします。", "Mengajukan perpanjangan visa.", "Kata Benda / Kerja")
    )

    // N2: 2 distinct units × 20 unique items = 40 unique words (JFT-Basic Menengah Atas/Bisnis)
    val n2Unit1: List<VocabItem> = listOf(
        VocabItem("n2_u1_01", JlptLevel.N2, 1, "改善", "かいぜん", "kaizen", "Perbaikan bertahap", "業務の効率を改善します。", "ぎょうむのこうりつをかいぜんします。", "Meningkatkan efisiensi kerja.", "Kata Benda / Kerja"),
        VocabItem("n2_u1_02", JlptLevel.N2, 1, "検討", "けんとう", "kentou", "Kajian / Pertimbangan", "新しい提案を検討しております。", "あたらしいていあんをけんとうしております。", "Sedang mengkaji usulan baru.", "Kata Benda / Kerja"),
        VocabItem("n2_u1_03", JlptLevel.N2, 1, "把握", "はあく", "haaku", "Memahami utuh", "現場の状況を把握する。", "げんばのじょうきょうをはあくする。", "Memahami kondisi lapangan.", "Kata Benda / Kerja"),
        VocabItem("n2_u1_04", JlptLevel.N2, 1, "交渉", "こうしょう", "koushou", "Negosiasi", "取引先と価格を交渉します。", "とりひきさきとかかくをこうしょうします。", "Menegosiasikan harga dengan mitra.", "Kata Benda / Kerja"),
        VocabItem("n2_u1_05", JlptLevel.N2, 1, "調整", "ちょうせい", "chousei", "Penyesuaian", "日程を調整していただけますか。", "にっていをちょうせいしていただけますか。", "Bisakah menyesuaikan jadwalnya?", "Kata Benda / Kerja"),
        VocabItem("n2_u1_06", JlptLevel.N2, 1, "承認", "しょうにん", "shounin", "Persetujuan resmi", "部長の承認が必要です。", "ぶちょうのしょうにんがひつようです。", "Diperlukan persetujuan manajer.", "Kata Benda / Kerja"),
        VocabItem("n2_u1_07", JlptLevel.N2, 1, "実施", "じっし", "jisshi", "Pelaksanaan", "来週テストを実施します。", "らいしゅうてすとをじっしします。", "Minggu depan dilaksanakan tes.", "Kata Benda / Kerja"),
        VocabItem("n2_u1_08", JlptLevel.N2, 1, "展開", "てんかい", "tenkai", "Ekspansi / Penerapan", "全国へサービスを展開する。", "ぜんこくへさーびすをてんかいする。", "Memperluas layanan ke seluruh negeri.", "Kata Benda / Kerja"),
        VocabItem("n2_u1_09", JlptLevel.N2, 1, "統合", "とうごう", "tougou", "Integrasi", "二つの部署を統合しました。", "ふたつのぶしょをとうごうしました。", "Menggabungkan dua divisi.", "Kata Benda / Kerja"),
        VocabItem("n2_u1_10", JlptLevel.N2, 1, "最適化", "さいてきか", "saitekika", "Optimalisasi", "工程の最適化を進めます。", "こうていのさいてきかをすすめます。", "Mendorong optimalisasi proses.", "Kata Benda / Kerja"),
        VocabItem("n2_u1_11", JlptLevel.N2, 1, "収益", "しゅうえき", "shuueki", "Pendapatan", "今期の収益が伸びました。", "こんきのしゅうえきがのびました。", "Pendapatan periode ini meningkat.", "Kata Benda"),
        VocabItem("n2_u1_12", JlptLevel.N2, 1, "投資", "とうし", "toushi", "Investasi", "設備に大きく投資します。", "せつびにおおきくとうしします。", "Berinvestasi besar pada fasilitas.", "Kata Benda / Kerja"),
        VocabItem("n2_u1_13", JlptLevel.N2, 1, "予算", "よさん", "yosan", "Anggaran", "予算の範囲内で進めます。", "よさんのはんいないですすめます。", "Menjalankan dalam batas anggaran.", "Kata Benda"),
        VocabItem("n2_u1_14", JlptLevel.N2, 1, "経費", "けいひ", "keihi", "Biaya operasional", "無駄な経費を削減する。", "むだなけいひをさくげんする。", "Memangkas biaya tak perlu.", "Kata Benda"),
        VocabItem("n2_u1_15", JlptLevel.N2, 1, "見積", "みつもり", "mitsumori", "Estimasi biaya", "見積書をお送りします。", "みつもりしょをおおくりします。", "Kami kirimkan surat penawaran.", "Kata Benda"),
        VocabItem("n2_u1_16", JlptLevel.N2, 1, "納期", "のうき", "nouki", "Batas pengiriman", "納期を必ず守ってください。", "のうきをかならずまもってください。", "Wajib menepati tenggat pengiriman.", "Kata Benda"),
        VocabItem("n2_u1_17", JlptLevel.N2, 1, "品質", "ひんしつ", "hinshitsu", "Kualitas", "高い品質を維持します。", "たかいひんしつをいじします。", "Mempertahankan mutu tinggi.", "Kata Benda"),
        VocabItem("n2_u1_18", JlptLevel.N2, 1, "効率", "こうりつ", "kouritsu", "Efisiensi", "効率よく作業を進めよう。", "こうりつよくさぎょうをすすめよう。", "Mari bekerja secara efisien.", "Kata Benda"),
        VocabItem("n2_u1_19", JlptLevel.N2, 1, "実績", "じっせき", "jisseki", "Rekam jejak", "豊かな実績を持っています。", "ゆたかなじっせきをもっています。", "Memiliki rekam jejak yang kuat.", "Kata Benda"),
        VocabItem("n2_u1_20", JlptLevel.N2, 1, "推進", "すいしん", "suishin", "Pendorong / Akselerasi", "新プロジェクトを推進する。", "しんぷろじぇくとをすいしんする。", "Mendorong jalannya proyek baru.", "Kata Benda / Kerja")
    )

    val n2Unit2: List<VocabItem> = listOf(
        VocabItem("n2_u2_01", JlptLevel.N2, 2, "傾向", "けいこう", "keikou", "Kecenderungan", "需要は増える傾向にある。", "じゅようはふえるけいこうにある。", "Permintaan cenderung meningkat.", "Kata Benda"),
        VocabItem("n2_u2_02", JlptLevel.N2, 2, "背景", "はいけい", "haikei", "Latar belakang", "問題の背景を説明します。", "もんだいのはいけいをせつめいします。", "Menjelaskan latar belakang masalah.", "Kata Benda"),
        VocabItem("n2_u2_03", JlptLevel.N2, 2, "観点", "かんてん", "kanten", "Sudut pandang", "安全の観点から見直します。", "あんぜんのかんてんからみなおします。", "Meninjau dari sisi keselamatan.", "Kata Benda"),
        VocabItem("n2_u2_04", JlptLevel.N2, 2, "根拠", "こんきょ", "konkyo", "Landasan / Bukti", "根拠のある意見が大切だ。", "こんきょのあるいけんがたいせつだ。", "Pendapat berbasis bukti itu penting.", "Kata Benda"),
        VocabItem("n2_u2_05", JlptLevel.N2, 2, "対策", "たいさく", "taisaku", "Langkah penanggulangan", "再発防止の対策を立てる。", "さいはつぼうしのたいさくをたてる。", "Menyusun langkah pencegahan terulang.", "Kata Benda"),
        VocabItem("n2_u2_06", JlptLevel.N2, 2, "導入", "どうにゅう", "dounyuu", "Penerapan / Adopsi", "新しい仕組みを導入した。", "あたらしいしくみをどうにゅうした。", "Mengadopsi sistem baru.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_07", JlptLevel.N2, 2, "運用", "うんよう", "unyou", "Operasional", "安定した運用を続けます。", "あんていしたうんようをつづけます。", "Menjaga operasional tetap stabil.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_08", JlptLevel.N2, 2, "保守", "ほしゅ", "hoshu", "Pemeliharaan", "定期的な保守が欠かせません。", "ていきてきなほしゅがかかせません。", "Pemeliharaan rutin tidak tergantikan.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_09", JlptLevel.N2, 2, "障害", "しょうがい", "shougai", "Gangguan / Kendala", "システム障害が発生した。", "しすてむしょうがいがはっせいした。", "Terjadi gangguan sistem.", "Kata Benda"),
        VocabItem("n2_u2_10", JlptLevel.N2, 2, "復旧", "ふっきゅう", "fukkyuu", "Pemulihan", "一時間以内に復旧しました。", "いちじかんいないにふっきゅうしました。", "Pulih kembali dalam satu jam.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_11", JlptLevel.N2, 2, "遵守", "じゅんしゅ", "junshu", "Kepatuhan", "法令を厳格に遵守します。", "ほうれいをげんかくにじゅんしゅします。", "Mematuhi aturan hukum secara ketat.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_12", JlptLevel.N2, 2, "規制", "きせい", "kisei", "Regulasi", "規制が緩和されました。", "きせいがかんわされました。", "Regulasi telah dilonggarkan.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_13", JlptLevel.N2, 2, "改定", "かいてい", "kaitei", "Revisi", "規約を一部改定します。", "きやくをいちぶかいていします。", "Merevisi sebagian aturan.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_14", JlptLevel.N2, 2, "方針", "ほうしん", "houshin", "Kebijakan", "今後の方針を共有します。", "こんごのほうしんをきょうゆうします。", "Membagikan kebijakan ke depan.", "Kata Benda"),
        VocabItem("n2_u2_15", JlptLevel.N2, 2, "合意", "ごうい", "goui", "Kesepakatan", "双方が内容に合意しました。", "そうほうがないようにごういしました。", "Kedua pihak menyetujui isinya.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_16", JlptLevel.N2, 2, "締結", "ていけつ", "teiketsu", "Penandatanganan kontrak", "基本契約を締結する。", "きほんけいやくをていけつする。", "Menandatangani perjanjian dasar.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_17", JlptLevel.N2, 2, "提携", "ていけい", "teikei", "Kemitraan", "海外企業と業務提携した。", "かいがいきぎょうとぎょうむていけいした。", "Bermitra bisnis dengan perusahaan asing.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_18", JlptLevel.N2, 2, "拡大", "かくだい", "kakudai", "Perluasan", "市場規模が拡大している。", "しじょうきぼがかくだいしている。", "Skala pasar sedang meluas.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_19", JlptLevel.N2, 2, "縮小", "しゅくしょう", "shukushou", "Penyusutan", "コストの縮小を図る。", "こすとのしゅくしょうをはかる。", "Berupaya mengecilkan biaya.", "Kata Benda / Kerja"),
        VocabItem("n2_u2_20", JlptLevel.N2, 2, "見通し", "みとおし", "mitooshi", "Prospek / Proyeksi", "改善の見通しが立ちました。", "かいぜんのみとおしがたちました。", "Prospek perbaikan mulai terlihat.", "Kata Benda")
    )

    // N1: 2 distinct units × 20 unique items = 40 unique words (JFT-Basic Tertinggi / Native)
    val n1Unit1: List<VocabItem> = listOf(
        VocabItem("n1_u1_01", JlptLevel.N1, 1, "貫く", "つらぬく", "tsuranuku", "Memegang teguh", "自分の信念を最後まで貫く。", "じぶんのしんねんをさいごまでつらぬく。", "Memegang teguh keyakinan hingga akhir.", "Kata Kerja"),
        VocabItem("n1_u1_02", JlptLevel.N1, 1, "網羅", "もうら", "moura", "Mencakup keseluruhan", "全範囲を網羅した教材です。", "ぜんはんいをもうらしたきょうざいです。", "Materi yang mencakup seluruh cakupan.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_03", JlptLevel.N1, 1, "顕著", "けんちょ", "kencho", "Sangat jelas / Mencolok", "練習の効果が顕著に表れた。", "れんしゅうのこうかがけんちょにあらわれた。", "Efek latihan tampak sangat jelas.", "Kata Sifat-na"),
        VocabItem("n1_u1_04", JlptLevel.N1, 1, "妥協", "だきょう", "dakyou", "Kompromi", "品質面で妥協は許さない。", "ひんしつめんではだきょうはゆるさない。", "Tak ada kompromi pada mutu.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_05", JlptLevel.N1, 1, "模索", "もさく", "mosaku", "Mencari jalan / Eksplorasi", "解決の糸口を模索している。", "かいけつのいとぐちをもさくしている。", "Terus mencari titik terang solusi.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_06", JlptLevel.N1, 1, "葛藤", "かっとう", "kattou", "Konflik batin", "理想と現実の間で葛藤する。", "りそうとげんじつのあいだでかっとうする。", "Bimbang antara idealisme dan kenyataan.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_07", JlptLevel.N1, 1, "刷新", "さっしん", "sasshin", "Pembaruan total", "組織の体制を刷新した。", "そしきのたいせいをさっしんした。", "Memperbarui total struktur organisasi.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_08", JlptLevel.N1, 1, "齟齬", "そご", "sogo", "Ketidakselarasan", "認識の齟齬が生じている。", "にんしきのそごがしょうじている。", "Terjadi perbedaan pemahaman.", "Kata Benda"),
        VocabItem("n1_u1_09", JlptLevel.N1, 1, "看過", "かんか", "kanka", "Mengabaikan begitu saja", "この誤りは看過できない。", "このあやまりはかんかできない。", "Kesalahan ini tak bisa diabaikan.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_10", JlptLevel.N1, 1, "示唆", "しさ", "shisa", "Mengisyaratkan", "調査結果は変化を示唆する。", "ちょうさけっかはへんかをしさする。", "Hasil survei mengisyaratkan perubahan.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_11", JlptLevel.N1, 1, "遂行", "すいこう", "suikou", "Menuntaskan tugas", "与えられた任務を遂行する。", "あたえられたにんむをすいこうする。", "Menuntaskan tugas yang diberikan.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_12", JlptLevel.N1, 1, "抜本", "ばっぽん", "bappon", "Mendasar / Radikal", "抜本的な見直しを求める。", "ばっぽんてきなみなおしをもとめる。", "Menuntut peninjauan mendasar.", "Kata Benda"),
        VocabItem("n1_u1_13", JlptLevel.N1, 1, "包括", "ほうかつ", "houkatsu", "Menyeluruh / Inklusif", "包括的な議論が必要だ。", "ほうかつてきなぎろんがひつようだ。", "Diperlukan diskusi menyeluruh.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_14", JlptLevel.N1, 1, "卓越", "たくえつ", "takuetsu", "Unggul luar biasa", "卓越した技術を持つ。", "たくえつしたぎじゅつをもつ。", "Memiliki keahlian luar biasa.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_15", JlptLevel.N1, 1, "精緻", "せいち", "seichi", "Halus / Sangat presisi", "精緻な分析が高く評価された。", "せいちのぶんせきがたかくひょうかされた。", "Analisis presisi tinggi diapresiasi.", "Kata Sifat-na"),
        VocabItem("n1_u1_16", JlptLevel.N1, 1, "汎用", "はんよう", "hanyou", "Serbaguna", "汎用性の高い設計にする。", "はんようせいのたかいせっけいにする。", "Merancang desain serbaguna.", "Kata Benda"),
        VocabItem("n1_u1_17", JlptLevel.N1, 1, "錯綜", "さくそう", "sakusou", "Tumpang tindih / Rumit", "複数の情報が錯綜している。", "ふくすうのじょうほうがさくそうしている。", "Beragam informasi saling simpang siur.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_18", JlptLevel.N1, 1, "収束", "しゅうそく", "shuusoku", "Mereda / Konvergen", "事態がようやく収束した。", "じたいがようやくしゅうそくした。", "Situasi akhirnya mereda.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_19", JlptLevel.N1, 1, "喚起", "かんき", "kanki", "Membangkitkan kesadaran", "世論の関心を喚起する。", "よろんのかんしんをかんきする。", "Membangkitkan perhatian publik.", "Kata Benda / Kerja"),
        VocabItem("n1_u1_20", JlptLevel.N1, 1, "醸成", "じょうせい", "jousei", "Menumbuhkan budaya", "信頼関係を醸成していく。", "しんらいかんけいをじょうせいしていく。", "Membangun iklim saling percaya.", "Kata Benda / Kerja")
    )

    val n1Unit2: List<VocabItem> = listOf(
        VocabItem("n1_u2_01", JlptLevel.N1, 2, "凌駕", "りょうが", "ryouga", "Melampaui jauh", "前年の記録を凌駕した。", "ぜんねんのきろくをりょうがした。", "Melampaui rekor tahun lalu.", "Kata Benda / Kerja"),
        VocabItem("n1_u2_02", JlptLevel.N1, 2, "踏襲", "とうしゅう", "toushuu", "Mengikuti jejak lama", "従来の方式を踏襲する。", "じゅうらいのほうしきをとうしゅうする。", "Meneruskan metode sebelumnya.", "Kata Benda / Kerja"),
        VocabItem("n1_u2_03", JlptLevel.N1, 2, "払拭", "ふっしょく", "fusshoku", "Menghapus keraguan", "不安を完全に払拭する。", "ふあんをかんぜんにふっしょくする。", "Menghilangkan kecemasan sepenuhnya.", "Kata Benda / Kerja"),
        VocabItem("n1_u2_04", JlptLevel.N1, 2, "牽引", "けんいん", "kenin", "Menarik / Memimpin laju", "業界を牽引する存在だ。", "ぎょうかいをけんいんするそんざいだ。", "Sosok yang memimpin industri.", "Kata Benda / Kerja"),
        VocabItem("n1_u2_05", JlptLevel.N1, 2, "懸念", "けねん", "kenen", "Kekhawatiran mendalam", "遅れに対する懸念がある。", "おくれにたいするけねんがある。", "Ada kekhawatiran terkait keterlambatan.", "Kata Benda / Kerja"),
        VocabItem("n1_u2_06", JlptLevel.N1, 2, "趨勢", "すうせい", "suusei", "Arus besar / Tren", "時代の趨勢を読み解く。", "じだいのすうせいをよみとく。", "Membaca arus tren zaman.", "Kata Benda"),
        VocabItem("n1_u2_07", JlptLevel.N1, 2, "規律", "きりつ", "kiritsu", "Disiplin / Tata tertib", "高い規律を保つ組織。", "たかいきりつをたもつそしき。", "Organisasi dengan disiplin tinggi.", "Kata Benda"),
        VocabItem("n1_u2_08", JlptLevel.N1, 2, "是正", "ぜせい", "zesei", "Mengoreksi ketimpangan", "格差の是正に取り組む。", "かくさのぜせいにとりくむ。", "Mengupayakan koreksi kesenjangan.", "Kata Benda / Kerja"),
        VocabItem("n1_u2_09", JlptLevel.N1, 2, "猶予", "ゆうよ", "yuuyo", "Penangguhan waktu", "一週間の猶予をもらう。", "いっしゅうかんのゆうよをもらう。", "Mendapat tenggang waktu seminggu.", "Kata Benda / Kerja"),
        VocabItem("n1_u2_10", JlptLevel.N1, 2, "頓挫", "とんざ", "tonza", "Mandek / Gagal di tengah", "計画が途中で頓挫した。", "けいかくがとちゅうでとんざした。", "Rencana terhenti di tengah jalan.", "Kata Benda / Kerja"),
        VocabItem("n1_u2_11", JlptLevel.N1, 2, "蔓延", "まんえん", "manen", "Meluas (negatif)", "誤解が社会に蔓延した。", "ごかいがしゃかいにまんえんした。", "Kesalahpahaman meluas di masyarakat.", "Kata Benda / Kerja"),
        VocabItem("n1_u2_12", JlptLevel.N1, 2, "軋轢", "あつれき", "atsureki", "Gesekan / Konflik", "部門間の軋轢を解消する。", "ぶもんかんのあつれきをかいしょうする。", "Mengatasi gesekan antar divisi.", "Kata Benda"),
        VocabItem("n1_u2_13", JlptLevel.N1, 2, "遡る", "さかのぼる", "sakanoboru", "Menelusuri ke belakang", "記録を十年前に遡る。", "きろくをじゅうねんまえにさかのぼる。", "Menelusuri catatan sepuluh tahun lalu.", "Kata Kerja"),
        VocabItem("n1_u2_14", JlptLevel.N1, 2, "歪む", "ゆがむ", "yugamu", "Menyimpang / Bengkok", "事実が歪んで伝わった。", "じじつがゆがんでつたわった。", "Fakta tersebar secara menyimpang.", "Kata Kerja"),
        VocabItem("n1_u2_15", JlptLevel.N1, 2, "繕う", "つくろう", "tsukurou", "Menambal / Memperbaiki", "表面だけを繕ってはならない。", "ひょうめんだけをつくろってはならない。", "Jangan hanya memoles permukaan saja.", "Kata Kerja"),
        VocabItem("n1_u2_16", JlptLevel.N1, 2, "委ねる", "ゆだねる", "yudaneru", "Mempercayakan sepenuhnya", "最終判断を専門家に委ねる。", "さいしゅうはんだんをせんもんかにゆだねる。", "Menyerahkan keputusan akhir pada ahli.", "Kata Kerja"),
        VocabItem("n1_u2_17", JlptLevel.N1, 2, "促す", "うながす", "unagasu", "Mendorong tindakan", "早急な対応を促した。", "さっきゅうなたいおうをうながした。", "Mendorong tanggapan segera.", "Kata Kerja"),
        VocabItem("n1_u2_18", JlptLevel.N1, 2, "講じる", "こうじる", "koujiru", "Menempuh langkah", "適切な措置を講じる。", "てきせつなそちをこうじる。", "Mengambil tindakan yang tepat.", "Kata Kerja"),
        VocabItem("n1_u2_19", JlptLevel.N1, 2, "鑑みる", "かんがみる", "kangamiru", "Menimbang berdasarkan", "過去の教訓に鑑みて決める。", "かこのきょうくんにかんがみてきめる。", "Memutuskan berdasarkan pelajaran masa lalu.", "Kata Kerja"),
        VocabItem("n1_u2_20", JlptLevel.N1, 2, "邁進", "まいしん", "maishin", "Melangkah maju mantap", "目標に向けて邁進する。", "もくひょうにむけてまいしんする。", "Melaju mantap menuju tujuan.", "Kata Benda / Kerja")
    )

    val all: List<VocabItem> = n3Unit1 + n3Unit2 + n2Unit1 + n2Unit2 + n1Unit1 + n1Unit2
}

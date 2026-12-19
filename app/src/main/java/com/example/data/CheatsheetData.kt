package com.example.data

object CheatsheetData {

    val sections: List<CheatsheetSection> = listOf(
        CheatsheetSection(
            id = "verb_conj",
            title = "Perubahan Kata Kerja",
            subtitle = "Pola konjugasi utama Grup 1 (Godan), Grup 2 (Ichidan), dan Grup 3 (Tidak Beraturan)",
            headers = listOf("Bentuk", "Grup 1 (書く)", "Grup 2 (食べる)", "Grup 3 (する / 来る)"),
            rows = listOf(
                CheatsheetRow("Kamus", "書く (kaku)", "食べる (taberu)", "する / 来る (kuru)"),
                CheatsheetRow("Masu (Sopan)", "書きます", "食べます", "します / 来ます"),
                CheatsheetRow("Te (Sambung)", "書いて", "食べて", "して / 来て"),
                CheatsheetRow("Ta (Lampau)", "書いた", "食べた", "した / 来た"),
                CheatsheetRow("Nai (Negatif)", "書かない", "食べない", "しない / 来ない"),
                CheatsheetRow("Potensial (Bisa)", "書ける", "食べられる", "できる / 来られる"),
                CheatsheetRow("Volisional (Ayo)", "書こう", "食べよう", "しよう / 来よう"),
                CheatsheetRow("Pasif (Di-)", "書かれる", "食べられる", "される / 来られる"),
                CheatsheetRow("Kausatif (Menyuruh)", "書かせる", "食べさせる", "させる / 来させる"),
                CheatsheetRow("Syarat (~ba)", "書けば", "食べれば", "すれば / 来れば")
            ),
            tip = "Rumus cepat Bentuk-Te Grup 1: う・つ・る → って | む・ぶ・ぬ → んで | く → いて (kecuali 行く→行って) | ぐ → いで | す → して."
        ),
        CheatsheetSection(
            id = "keigo",
            title = "Keigo (Bahasa Hormat)",
            subtitle = "Perbedaan Sonkeigo (meninggikan lawan bicara) & Kenjougo (merendahkan diri sendiri)",
            headers = listOf("Kata Dasar", "Sonkeigo (Anda)", "Kenjougo (Saya)", "Teineigo (Sopan)"),
            rows = listOf(
                CheatsheetRow("行く (Pergi)", "いらっしゃる", "参る (まいる)", "行きます"),
                CheatsheetRow("来る (Datang)", "いらっしゃる", "参る (まいる)", "来ます"),
                CheatsheetRow("いる (Ada)", "いらっしゃる", "おる", "います"),
                CheatsheetRow("食べる (Makan)", "召し上がる", "いただく", "食べます"),
                CheatsheetRow("飲む (Minum)", "召し上がる", "いただく", "飲みます"),
                CheatsheetRow("見る (Lihat)", "ご覧になる", "拝見する", "見ます"),
                CheatsheetRow("言う (Bilang)", "おっしゃる", "申す (もうす)", "言います"),
                CheatsheetRow("する (Melakukan)", "なさる", "いたす", "します"),
                CheatsheetRow("聞く (Tanya)", "お聞きになる", "伺う (うかがう)", "聞きます"),
                CheatsheetRow("知る (Tahu)", "ご存じだ", "存じる", "知っています")
            ),
            tip = "Kunci JFT-Basic & Bisnis: gunakan Kenjougo untuk tindakan diri sendiri/perusahaan sendiri, dan Sonkeigo untuk atasan atau klien."
        ),
        CheatsheetSection(
            id = "josuushi",
            title = "Josuushi (Kata Bantu Bilangan)",
            subtitle = "Penghitung benda paling sering muncul di JLPT N5–N3 dan kehidupan sehari-hari",
            headers = listOf("Akhiran", "Fungsi", "1 / 3 / 6", "Tanya"),
            rows = listOf(
                CheatsheetRow("〜つ", "Benda umum (1–10)", "ひとつ / みっつ / むっつ", "いくつ"),
                CheatsheetRow("〜人 (にん)", "Orang", "ひとり / さんにん / ろくにん", "なんにん"),
                CheatsheetRow("〜本 (ほん)", "Benda panjang", "いっぽん / さんぼん / ろっぽん", "なんぼん"),
                CheatsheetRow("〜枚 (まい)", "Benda tipis/datar", "いちまい / さんまい / ろくまい", "なんまい"),
                CheatsheetRow("〜冊 (さつ)", "Buku/majalah", "いっさつ / さんさつ / ろくさつ", "なんさつ"),
                CheatsheetRow("〜匹 (ひき)", "Hewan kecil", "いっぴき / さんびき / ろっぴき", "なんびき"),
                CheatsheetRow("〜台 (だい)", "Mesin/kendaraan", "いちだい / さんだい / ろくだい", "なんだい"),
                CheatsheetRow("〜階 (かい)", "Lantai gedung", "いっかい / さんがい / ろっかい", "なんがい"),
                CheatsheetRow("〜回 (かい)", "Frekuensi (kali)", "いっかい / さんかい / ろっかい", "なんかい"),
                CheatsheetRow("〜分 (ふん)", "Menit", "いっぷん / さんぷん / ろっぷん", "なんぷん"),
                CheatsheetRow("〜円 (えん)", "Mata uang Yen", "いちえん / さんえん / ろくえん", "いくら")
            ),
            tip = "Perhatikan perubahan bunyi pada angka 1, 3, 6, 8, dan 10 (っ/ぷ/ぴ/ぽ) karena ini jebakan favorit soal Listening & Grammar JLPT!"
        )
    )
}

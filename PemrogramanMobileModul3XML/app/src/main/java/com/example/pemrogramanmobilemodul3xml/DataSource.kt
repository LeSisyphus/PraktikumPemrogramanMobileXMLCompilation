package com.example.pemrogramanmobilemodul3xml

object DataSource {
    fun getGames(): List<Game> = listOf(
        Game(
            id = 1,
            title = "Elden Ring",
            year = 2022,
            genre = "Action RPG",
            platform = "PC / Xbox / PS5",
            developer = "FromSoftware",
            rating = "9.5/10",
            description = "Sebuah action RPG dunia terbuka yang berlatar di Tanah Antara. Jelajahi dunia yang luas penuh musuh berbahaya, rahasia kuno, dan bos-bos tangguh yang dirancang oleh Hidetaka Miyazaki dan George R.R. Martin.",
            imageRes = R.drawable.img_elden_ring,
            officialUrl = "https://en.bandainamcoent.eu/elden-ring/elden-ring"
        ),
        Game(
            id = 2,
            title = "Valorant",
            year = 2020,
            genre = "FPS",
            platform = "PC",
            developer = "Riot Games",
            rating = "8.7/10",
            description = "Tactical shooter 5v5 berbasis karakter di mana keakuratan tembakan bertemu kemampuan unik setiap agen. Setiap ronde adalah pertarungan informasi, ekonomi, dan eksekusi strategi.",
            imageRes = R.drawable.img_valorant,
            officialUrl = "https://playvalorant.com"
        ),
        Game(
            id = 3,
            title = "Devil May Cry 5",
            year = 2019,
            genre = "Action",
            platform = "PC / PS4 / Xbox",
            developer = "Capcom",
            rating = "9.0/10",
            description = "Pertarungan pemburu iblis paling epik. Tiga karakter yang bisa dimainkan — Nero, Dante, dan V — masing-masing dengan gaya bermain yang berbeda, bersatu melawan pasukan iblis yang mengancam dunia manusia.",
            imageRes = R.drawable.img_devil_may_cry_5,
            officialUrl = "https://www.devilmaycry5.com"
        ),
        Game(
            id = 4,
            title = "Red Dead Redemption 2",
            year = 2018,
            genre = "Action RPG",
            platform = "PC / PS4 / Xbox",
            developer = "Rockstar Games",
            rating = "9.7/10",
            description = "Kisah epik kehidupan di Amerika pada awal era modern. Ikuti perjalanan Arthur Morgan dan geng Van der Linde dalam dunia terbuka yang menakjubkan penuh petualangan dan pilihan moral.",
            imageRes = R.drawable.img_red_dead_redemption_2,
            officialUrl = "https://www.rockstargames.com/reddeadredemption2"
        ),
        Game(
            id = 5,
            title = "Omori",
            year = 2020,
            genre = "RPG / Horror",
            platform = "PC / Switch / PS4",
            developer = "OMOCAT",
            rating = "9.2/10",
            description = "RPG horor psikologis yang surealis. Jelajahi dunia aneh yang penuh teman dan musuh berwarna-warni. Ungkap kebenaran di balik masa lalu yang terlupakan, atau abaikan saja dan nikmati hidup bersama teman-temanmu.",
            imageRes = R.drawable.img_omori,
            officialUrl = "https://www.omori-game.com"
        )
    )
}
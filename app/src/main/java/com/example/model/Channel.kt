package com.example.model

data class Channel(
    val id: String,
    val name: String,
    val category: ChannelCategory,
    val streamUrl: String,
    val iconUrl: String,
    val description: String,
    val isLive: Boolean = true,
    val currentShow: String = "Live Event Streaming"
)

enum class ChannelCategory(val displayName: String) {
    ALL("All"),
    BANGLADESH("Bangladesh TV"),
    INTERNATIONAL("International TV"),
    SPORTS("Sports TV"),
    CRICKET("Cricket"),
    FOOTBALL("Football"),
    GENERAL("General TV"),
    FAVORITES("Favorites")
}

object ChannelRepository {
    val channels = listOf(
        Channel(
            id = "t_sports",
            name = "T Sports BD",
            category = ChannelCategory.BANGLADESH,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=12&embed=1",
            iconUrl = "🇧🇩",
            description = "Bangladesh's first premier 24/7 sports broadcaster, bringing live cricket, BPL, football, and domestic tournaments.",
            currentShow = "Bangladesh Premier League (BPL) Live"
        ),
        Channel(
            id = "gtv",
            name = "Gazi TV (GTV)",
            category = ChannelCategory.BANGLADESH,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=20&embed=1",
            iconUrl = "🐆",
            description = "Popular general entertainment and sports channel in Bangladesh, famous for national cricket team matches.",
            currentShow = "Dhaka Premier Division Cricket League"
        ),
        Channel(
            id = "channel_i",
            name = "Channel i",
            category = ChannelCategory.BANGLADESH,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=51&embed=1",
            iconUrl = "🟩",
            description = "Leading red-and-green themed pioneer station of Bangladesh broadcasting dramas, documentaries, and agricultural talk shows.",
            currentShow = "Hridoye Mati O Manush"
        ),
        Channel(
            id = "somoy_tv",
            name = "Somoy TV",
            category = ChannelCategory.BANGLADESH,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=16&embed=1",
            iconUrl = "⏰",
            description = "24-hour leading news channel in Bangladesh delivering non-stop authentic updates, talk shows, and analytical briefings.",
            currentShow = "Somoy Sangbad Live Hour"
        ),
        Channel(
            id = "btv_national",
            name = "BTV National",
            category = ChannelCategory.BANGLADESH,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=54&embed=1",
            iconUrl = "🏛️",
            description = "State-owned national public channel of Bangladesh providing local cultural drama, news bulletins, and development highlights.",
            currentShow = "National Sangsod Session Review"
        ),
        Channel(
            id = "cnn_int",
            name = "CNN International",
            category = ChannelCategory.INTERNATIONAL,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=40&embed=1",
            iconUrl = "🟥",
            description = "The premier global news source providing reliable 24-hour breaking news, world-wide investigative journalism, and analysis.",
            currentShow = "CNN Newsroom Live"
        ),
        Channel(
            id = "al_jazeera",
            name = "Al Jazeera English",
            category = ChannelCategory.INTERNATIONAL,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=42&embed=1",
            iconUrl = "🕌",
            description = "Global independent television network headquartered in Doha, Qatar, covering critical stories and perspective from the Global South.",
            currentShow = "The Listening Post Tonight"
        ),
        Channel(
            id = "bbc_world_news",
            name = "BBC World News",
            category = ChannelCategory.INTERNATIONAL,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=51&embed=1",
            iconUrl = "🇬🇧",
            description = "British Broadcasting Corporation's flagship international informational service, bringing global news and award-winning features.",
            currentShow = "BBC Global News Hourly"
        ),
        Channel(
            id = "sky_news_int",
            name = "Sky News International",
            category = ChannelCategory.INTERNATIONAL,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=12&embed=1",
            iconUrl = "🌌",
            description = "First 24-hour satellite news channel from UK giving independent updates on European and worldwide politics, tech and climate.",
            currentShow = "Sky News Press Preview"
        ),
        Channel(
            id = "tnt_sports",
            name = "TNT Sports US",
            category = ChannelCategory.SPORTS,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=1&embed=1",
            iconUrl = "🏆",
            description = "Premier European Football, UFC, Rugby, and world sports elite events live.",
            currentShow = "UEFA Champions League Matchday"
        ),
        Channel(
            id = "sky_sports",
            name = "SKY SPORTS HD",
            category = ChannelCategory.SPORTS,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=12&embed=1",
            iconUrl = "⭐",
            description = "The ultimate sports broadcaster live featuring Premier League, F1, and PGA golf.",
            currentShow = "Sunday Special Live Analysis"
        ),
        Channel(
            id = "laliga_tv",
            name = "LALIGA TV",
            category = ChannelCategory.FOOTBALL,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=57&embed=1",
            iconUrl = "⚽",
            description = "Official coverage of the top Spanish Football League, matches, news & updates.",
            currentShow = "LaLiga Matchday: Real Madrid vs FC Barcelona"
        ),
        Channel(
            id = "fox_sports",
            name = "FOX SPORTS",
            category = ChannelCategory.SPORTS,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=31&embed=1",
            iconUrl = "🦊",
            description = "Premium American sports including MLB, NFL, college football tournaments, and MLS.",
            currentShow = "Major League Baseball Live"
        ),
        Channel(
            id = "sky_sports_cricket",
            name = "Sky Sports Cricket",
            category = ChannelCategory.CRICKET,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=13&embed=1",
            iconUrl = "🏏",
            description = "Comprehensive cricket coverage, Ashes series, ICC tests, IPL and ODI matches.",
            currentShow = "ICC World Test Championship"
        ),
        Channel(
            id = "willow_cricket",
            name = "Willow Cricket",
            category = ChannelCategory.CRICKET,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=3&embed=1",
            iconUrl = "🌳",
            description = "The absolute home of live cricket in North America, broadcasting IPL and T20 Leagues.",
            currentShow = "T20 Blast Action"
        ),
        Channel(
            id = "star_sports_1",
            name = "Star Sports 1 HD",
            category = ChannelCategory.CRICKET,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=20&embed=1",
            iconUrl = "✨",
            description = "Premium Indian cricket broadcasts, Indian Premier League (IPL) matches, and ICC fixtures.",
            currentShow = "IPL Live Broadcast"
        ),
        Channel(
            id = "sony_sports_ten1",
            name = "Sony Sports Ten 1",
            category = ChannelCategory.SPORTS,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=4&embed=1",
            iconUrl = "🔟",
            description = "Broadcasting WWE RAW, WWE SmackDown, and premium athletics competitions live.",
            currentShow = "WWE Live: Monday Night RAW"
        ),
        Channel(
            id = "bein_sports_us",
            name = "BeIN Sports US",
            category = ChannelCategory.FOOTBALL,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=42&embed=1",
            iconUrl = "🌍",
            description = "Global coverage of Ligue 1, Copa Libertadores, international friendlies, and motorsports.",
            currentShow = "French Ligue 1 Matchday"
        )
    )
}

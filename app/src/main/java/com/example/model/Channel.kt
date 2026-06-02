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
    SPORTS("Sports TV"),
    CRICKET("Cricket"),
    FOOTBALL("Football"),
    GENERAL("General TV"),
    FAVORITES("Favorites")
}

object ChannelRepository {
    val channels = listOf(
        Channel(
            id = "tnt_sports",
            name = "TNT Sports",
            category = ChannelCategory.SPORTS,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=1&embed=1",
            iconUrl = "🏆",
            description = "Premier European Football, UFC, Rugby, and world sports elite events live.",
            currentShow = "UEFA Champions League Matchday"
        ),
        Channel(
            id = "sky_sports",
            name = "SKY SPORTS",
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
            id = "fox_sports_2",
            name = "FOX SPORTS 2",
            category = ChannelCategory.SPORTS,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=32&embed=1",
            iconUrl = "🏁",
            description = "Extreme motor sports, MMA qualifiers, soccer cups, and specialized international leagues.",
            currentShow = "NASCAR Cup Series Qualifying"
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
            id = "ptv_sports",
            name = "PTV Sports",
            category = ChannelCategory.CRICKET,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=16&embed=1",
            iconUrl = "🟢",
            description = "State-owned Pakistan sports stream highlighting international hockey, cricket, and soccer teams.",
            currentShow = "Pakistan National Super League"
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
        ),
        Channel(
            id = "espn_us",
            name = "ESPN US",
            category = ChannelCategory.FOOTBALL,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=40&embed=1",
            iconUrl = "🏈",
            description = "The sports world leader: MLS soccer, NBA analysis, College football, and daily talk shows.",
            currentShow = "SportsCenter Live Morning"
        ),
        Channel(
            id = "astro_supersport_1",
            name = "Astro SuperSport 1",
            category = ChannelCategory.FOOTBALL,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=45&embed=1",
            iconUrl = "💫",
            description = "Astro's flagship Asian channel broadcasting Premier League matches, BWF badminton, and PGA golf.",
            currentShow = "Premier League: Tottenham vs Liverpool"
        ),
        Channel(
            id = "premier_sports",
            name = "Premier Sports",
            category = ChannelCategory.FOOTBALL,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=56&embed=1",
            iconUrl = "🥇",
            description = "Featuring Elite Ice Hockey League Rugby, Scottish Cup Soccer, and European cup highlights.",
            currentShow = "Scottish Premiership Live"
        ),
        Channel(
            id = "bbc_tv",
            name = "BBC TV",
            category = ChannelCategory.GENERAL,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=51&embed=1",
            iconUrl = "🇬🇧",
            description = "British national television capturing world-class documentaries, news, talk, and live sporting specials.",
            currentShow = "BBC Match of the Day Special"
        ),
        Channel(
            id = "itv4",
            name = "ITV4",
            category = ChannelCategory.GENERAL,
            streamUrl = "https://streamcrichd.com/update/fetch.php?hd=54&embed=1",
            iconUrl = "📺",
            description = "British public television emphasizing prime motor sports, cycling tours, and comedy serials.",
            currentShow = "Darts Tournament Highlights"
        )
    )
}

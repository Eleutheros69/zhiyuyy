package com.example.lanmusicplayer.data.models

data class Music(
    val id: Int,
    val title: String,
    val artist: String,
    val duration: Int, // seconds
    val coverUrl: String = "", // 可放网络图或留空用默认
    val isLocal: Boolean = true
)

// 模拟歌曲数据
val mockSongs = listOf(
    Music(1, "夜曲", "周杰伦", 240, "https://picsum.photos/id/100/200/200"),
    Music(2, "告白气球", "周杰伦", 210, "https://picsum.photos/id/102/200/200"),
    Music(3, "平凡之路", "朴树", 305, "https://picsum.photos/id/103/200/200"),
    Music(4, "光年之外", "邓紫棋", 277, "https://picsum.photos/id/104/200/200"),
    Music(5, "演员", "薛之谦", 262, "https://picsum.photos/id/106/200/200"),
    Music(6, "起风了", "买辣椒也用券", 303, "https://picsum.photos/id/107/200/200"),
    Music(7, "Mojito", "周杰伦", 218, "https://picsum.photos/id/108/200/200"),
    Music(8, "山海", "草东没有派对", 250, "https://picsum.photos/id/110/200/200"),
)
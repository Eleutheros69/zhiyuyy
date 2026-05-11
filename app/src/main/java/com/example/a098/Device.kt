package com.example.lanmusicplayer.data.models

data class Device(
    val id: String,
    val name: String,
    val ip: String,
    val type: String, // speaker, tv, computer
    val isOnline: Boolean = true
)

val mockDevices = listOf(
    Device("1", "客厅智能音响", "192.168.1.102", "speaker"),
    Device("2", "卧室电视", "192.168.1.110", "tv"),
    Device("3", "书房电脑", "192.168.1.105", "computer"),
    Device("4", "小米AI音箱", "192.168.1.120", "speaker"),
)

package com.example.lanmusicplayer.ui.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lanmusicplayer.data.models.Music
import com.example.lanmusicplayer.data.models.mockSongs
import kotlinx.coroutines.*
import kotlin.math.min

class MainViewModel : ViewModel() {
    private val _currentMusic = mutableStateOf<Music?>(null)
    val currentMusic: State<Music?> = _currentMusic

    private val _isPlaying = mutableStateOf(false)
    val isPlaying: State<Boolean> = _isPlaying

    private val _currentPosition = mutableStateOf(0) // seconds
    val currentPosition: State<Int> = _currentPosition

    private val _playlist = mutableStateOf<List<Music>>(mockSongs)
    val playlist: State<List<Music>> = _playlist

    private var updateJob: Job? = null

    private var currentIndex = -1

    init {
        // 默认选择第一首但不自动播放
        if (_playlist.value.isNotEmpty()) {
            currentIndex = 0
            _currentMusic.value = _playlist.value[0]
            _currentPosition.value = 0
        }
    }

    fun playMusic(music: Music) {
        val index = _playlist.value.indexOfFirst { it.id == music.id }
        if (index != -1) {
            currentIndex = index
            _currentMusic.value = music
            _currentPosition.value = 0
            startPlayback()
        }
    }

    fun playPause() {
        if (_isPlaying.value) {
            pausePlayback()
        } else {
            resumePlayback()
        }
    }

    private fun startPlayback() {
        _isPlaying.value = true
        startProgressUpdate()
    }

    private fun pausePlayback() {
        _isPlaying.value = false
        updateJob?.cancel()
    }

    private fun resumePlayback() {
        if (_currentMusic.value != null) {
            _isPlaying.value = true
            startProgressUpdate()
        }
    }

    private fun startProgressUpdate() {
        updateJob?.cancel()
        updateJob = viewModelScope.launch {
            while (_isPlaying.value) {
                delay(1000L)
                val music = _currentMusic.value ?: break
                val newPosition = _currentPosition.value + 1
                if (newPosition >= music.duration) {
                    // 自动下一首
                    nextSong()
                } else {
                    _currentPosition.value = newPosition
                }
            }
        }
    }

    fun seekTo(position: Int) {
        val music = _currentMusic.value ?: return
        val newPos = position.coerceIn(0, music.duration)
        _currentPosition.value = newPos
        if (!_isPlaying.value) {
            // 保持暂停状态
        }
    }

    fun nextSong() {
        if (_playlist.value.isEmpty()) return
        currentIndex = (currentIndex + 1) % _playlist.value.size
        _currentMusic.value = _playlist.value[currentIndex]
        _currentPosition.value = 0
        if (_isPlaying.value) {
            startProgressUpdate()
        }
    }

    fun previousSong() {
        if (_playlist.value.isEmpty()) return
        currentIndex = if (currentIndex - 1 < 0) _playlist.value.size - 1 else currentIndex - 1
        _currentMusic.value = _playlist.value[currentIndex]
        _currentPosition.value = 0
        if (_isPlaying.value) {
            startProgressUpdate()
        }
    }

    override fun onCleared() {
        updateJob?.cancel()
        super.onCleared()
    }
}

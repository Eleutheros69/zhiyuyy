package com.example.lanmusicplayer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lanmusicplayer.data.models.Music
import com.example.lanmusicplayer.data.models.mockSongs

@Composable
fun LibraryScreen(
    onPlayClick: (Music) -> Unit,
    onNavigateToPlayer: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text("本地音乐", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))
        }
        items(mockSongs) { song ->
            SongCard(song = song, onPlayClick = {
                onPlayClick(song)
                onNavigateToPlayer()
            })
        }
    }
}

// 复用上面的SongCard，此处省略避免冲突，实际编译器会找到同包下的SongCard
// 如果需要在同一文件定义，可以复制，但最好共用。这里假定SongCard在DiscoverScreen中为internal或public。
// 为避免重复，我们在LibraryScreen中直接引用DiscoverScreen的SongCard，由于在同一包，可见。
// 实际项目中可以将SongCard提取到单独的组件文件中。
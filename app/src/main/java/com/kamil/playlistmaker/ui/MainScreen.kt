package com.kamil.playlistmaker.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kamil.playlistmaker.R

enum class MainSection(@StringRes val titleRes: Int, val icon: ImageVector) {
    SEARCH(R.string.search, Icons.Outlined.Search),
    PLAYLISTS(R.string.playlists, Icons.Filled.LibraryMusic),
    FAVORITES(R.string.favorites, Icons.Outlined.FavoriteBorder),
    SETTINGS(R.string.settings, Icons.Filled.Settings),
}

@Composable
fun MainScreen(onSectionClick: (MainSection) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PlaylistBlue)
            .statusBarsPadding(),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            contentAlignment = Alignment.TopStart,
        ) {
            Text(
                text = stringResource(R.string.app_name),
                color = Color.White,
                fontSize = 22.sp,
                lineHeight = 28.sp,
                fontWeight = FontWeight.Medium,
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .background(Color.White)
                .navigationBarsPadding()
                .padding(top = 8.dp),
        ) {
            MainSection.entries.forEach { section ->
                SectionRow(section = section, onClick = { onSectionClick(section) })
            }
        }
    }
}

@Composable
private fun SectionRow(section: MainSection, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(66.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(start = 28.dp, end = 28.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(
            imageVector = section.icon,
            contentDescription = null,
            tint = PlaylistInk,
            modifier = Modifier.size(24.dp),
        )
        Text(
            text = stringResource(section.titleRes),
            color = PlaylistInk,
            fontSize = 20.sp,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.weight(1f),
        )
        Icon(
            imageVector = Icons.Outlined.KeyboardArrowRight,
            contentDescription = null,
            tint = PlaylistGrey,
            modifier = Modifier.size(24.dp),
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800, locale = "ru")
@Composable
private fun MainScreenPreview() {
    PlaylistMakerTheme {
        MainScreen(onSectionClick = {})
    }
}

package com.sonsdavida.app

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composables.icons.lucide.ArrowLeft
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.Pencil
import com.composables.icons.lucide.Play

@Composable
fun WhiteNoiseScreen() {

    val gradientColors = if (isSystemInDarkTheme()) {
        listOf(
            Color(0xFF858BC7),
            Color(0xFF0C0B17),
            Color(0xFF23185A)
        )
    } else {
        listOf(
            Color(0xFF858BC7),
            Color(0xFF23185A),
            Color(0xFF0C0B17),
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(gradientColors))
            .padding(horizontal = 20.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 50.dp)
        ) {

            // Título "Today"
            Text(
                text = "Today",
                fontSize = 32.sp,
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Seção de Playlists
            Text(
                text = "Playlists",
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier
                        .size(width = 220.dp, height = 260.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.07f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Image(
                            painter = painterResource(id = R.drawable.img),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp)
                                .clip(RoundedCornerShape(20.dp)),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Oceano",
                            fontSize = 20.sp,
                            color = Color.White,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = "Meditação",
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Seção Best new songs
            Text(
                text = "Best new songs",
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Card 1
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.07f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp).height(60.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {


                    Spacer(modifier = Modifier.width(16.dp))

                    Image(
                        painter = painterResource(id = R.drawable.img),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth(0.2f)
                            .height(150.dp)
                            .clip(RoundedCornerShape(10.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.width(16.dp))
                    Column (modifier = Modifier.fillMaxWidth(0.85f)) {
                        Text("Chuva", color = Color.White, fontSize = 18.sp)
                        Text("Calmo, meditação", color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
                    }
                    Icon(
                        imageVector = Lucide.Play,
                        contentDescription = "Editar",
                        tint = Color(0xFFFFFFFF)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun PlaylistCard(title: String, subtitle: String, image: Int) {

}


@Composable
fun SoundItemCard(
    title: String,
    artist: String,
    iconResId: Int,
    soundResId: Int
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.12f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

           // SoundButton(label = title, iconResId = iconResId, soundResId = soundResId)

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(title, color = Color.White, fontSize = 18.sp)
                Text(artist, color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewWhiteNoiseApp2() {
    WhiteNoiseScreen()
}
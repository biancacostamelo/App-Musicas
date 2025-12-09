package com.sonsdavida.app

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.Play
import com.sonsdavida.app.ui.theme.SonsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SonsTheme {
                WhiteNoise()
            }
        }
    }
}

@Composable
fun WhiteNoise() {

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

    val verticalScrollState = rememberScrollState()
    val horizontalScrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(gradientColors))
            .verticalScroll(verticalScrollState)
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 50.dp)
        ) {
            Text(
                text = "Musicas",
                fontSize = 32.sp,
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Playlists",
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // SCROLL HORIZONTAL FUNCIONANDO
            Row(
                modifier = Modifier.horizontalScroll(horizontalScrollState),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SoundButton2("Som de Oceano", R.drawable.img, R.raw.ocean)
                SoundButton2("Som de Chuva", R.drawable.img, R.raw.rain)
                SoundButton2("Som de Ventilador", R.drawable.img, R.raw.fan)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Best new songs",
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            SoundButton("Som Ventilador", R.drawable.img, R.raw.fan)
            Spacer(modifier = Modifier.height(8.dp))
            SoundButton("Som Oceano", R.drawable.img, R.raw.ocean)
            Spacer(modifier = Modifier.height(8.dp))
            SoundButton("Som Chuva", R.drawable.img, R.raw.rain)
        }
    }
}


@Composable
fun SoundButton(label: String, iconResId: Int, soundResId: Int) {

    var estaTocando by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val ruidoBranco = remember { MediaPlayer.create(context, soundResId) }

    Button(
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0x12FFFFFF)),
        onClick = {
            estaTocando = if (estaTocando) {
                ruidoBranco.pause()
                false
            } else {
                ruidoBranco.start()
                true
            }
        }
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(iconResId),
                contentDescription = label,
                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(label, color = Color.White, fontSize = 18.sp)
                Text(
                    "Áudio relaxante",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 14.sp
                )
            }

            Icon(
                imageVector = Lucide.Play,
                contentDescription = "Play",
                tint = Color.White
            )
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            ruidoBranco.release()
        }
    }
}


@Composable
fun SoundButton2(label: String, iconResId: Int, soundResId: Int) {

    var estaTocando by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val ruidoBranco = remember { MediaPlayer.create(context, soundResId) }

    Button(
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        onClick = {
            estaTocando = if (estaTocando) {
                ruidoBranco.pause()
                false
            } else {
                ruidoBranco.start()
                true
            }
        }
    ) {
        Card(
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.size(width = 220.dp, height = 260.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.07f)
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                Image(
                    painter = painterResource(id = iconResId),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .clip(RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = label,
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

    DisposableEffect(Unit) {
        onDispose {
            ruidoBranco.release()
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewWhiteNoiseApp() {
    WhiteNoise()
}
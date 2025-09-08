package com.example.haloapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.haloapp.ui.theme.HaloAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HaloAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HaloMahasiswaScreen()
                }
            }
        }
    }
}

@Composable
fun HaloMahasiswaScreen() {
    var isTextVisible by remember { mutableStateOf(false) }

    val namaMahasiswa = "Kadek Nandana Tyo Nayotama"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (isTextVisible) {
            Text(
                text = "Halo $namaMahasiswa",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Blue,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 32.dp)
            )
        } else {
            Spacer(modifier = Modifier.height(56.dp))
        }

        Button(
            onClick = {
                isTextVisible = !isTextVisible
            },
            modifier = Modifier
                .padding(16.dp)
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                text = if (isTextVisible) "Sembunyikan Teks" else "Tampilkan Halo",
                fontSize = 16.sp,
                color = Color.White
            )
        }

        if (!isTextVisible) {
            Text(
                text = "Tekan tombol di atas untuk menampilkan sapaan!",
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HaloMahasiswaPreview() {
    HaloAppTheme {
        HaloMahasiswaScreen()
    }
}
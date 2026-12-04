package com.mobixicons.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MobixiconsApp()
        }
    }
}

@Composable
fun MobixiconsApp() {
    val blue = Color(0xFF2878D0)
    val pale = Color(0xFFEAF4FF)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color.White, pale)
                    )
                )
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(45.dp))

            Text(
                text = "Mobixicons",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = blue
            )

            Text(
                text = "میانبرهای خودت رو بساز!",
                fontSize = 16.sp,
                color = Color.DarkGray
            )

            Spacer(Modifier.height(40.dp))

            HomeButton("ساخت آیکون جدید", blue)
            HomeButton("آیکون‌های من", blue)
            HomeButton("تنظیمات", blue)
        }
    }
}

@Composable
fun HomeButton(title: String, blue: Color) {
    Button(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 9.dp)
            .height(58.dp),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = blue
        )
    ) {
        Text(title, fontSize = 17.sp)
    }
}

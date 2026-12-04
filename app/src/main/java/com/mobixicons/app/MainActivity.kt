package com.mobixicons.app

import android.os.Bundle
import android.content.Intent
import android.content.pm.ResolveInfo
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.Drawable
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.AdaptiveIconDrawable
import android.net.Uri
import android.os.Build
import android.content.pm.ShortcutInfo
import android.graphics.drawable.Icon
import android.content.pm.ShortcutManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import android.graphics.BitmapFactory

data class InstalledApp(
    val name: String,
    val packageName: String,
    val className: String,
    val icon: Drawable
)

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
    val context = LocalContext.current
    val blue = Color(0xFF2878D0)

    var apps by remember { mutableStateOf(listOf<InstalledApp>()) }
    var selectedApp by remember { mutableStateOf<InstalledApp?>(null) }
    var selectedImage by remember { mutableStateOf<Uri?>(null) }

    val imagePicker = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        selectedImage = uri
    }

    LaunchedEffect(Unit) {
        val intent = Intent(Intent.ACTION_MAIN)
            .addCategory(Intent.CATEGORY_LAUNCHER)

        apps = context.packageManager
            .queryIntentActivities(intent, 0)
            .mapNotNull { item ->
                try {
                    InstalledApp(
                        item.loadLabel(context.packageManager).toString(),
                        item.activityInfo.packageName,
                        item.activityInfo.name,
                        item.loadIcon(context.packageManager)
                    )
                } catch (e: Exception) {
                    null
                }
            }
            .distinctBy { it.packageName }
            .sortedBy { it.name }
    }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFEAF4FF))
                .padding(18.dp)
        ) {
            Text(
                "Mobixicons",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = blue
            )

            Spacer(Modifier.height(8.dp))

            Text("ساخت میانبر اختصاصی")

            Spacer(Modifier.height(20.dp))

            Text("۱. برنامه موردنظرت رو انتخاب کن")

            Spacer(Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(apps) { app ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()

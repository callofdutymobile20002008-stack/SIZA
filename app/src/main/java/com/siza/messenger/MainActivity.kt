package com.siza.messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF101827)
private val Accent = Color(0xFF536DFE)
private val SurfaceDark = Color(0xFF172235)

data class Chat(val name: String, val message: String, val time: String, val unread: Int, val avatar: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SizaApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SizaApp() {
    val chats = listOf(
        Chat("تیم سیزا", "به سیزا خوش اومدی!", "۱۲:۴۰", 2, "س"),
        Chat("علی", "بعداً آنلاین می‌شم", "۱۱:۲۸", 0, "ع"),
        Chat("گروه دوستان", "امیر: چه خبر؟", "دیروز", 4, "گ"),
        Chat("یادداشت‌های من", "پیام‌های ذخیره‌شده", "دوشنبه", 0, "★")
    )
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<String?>(null) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Ink,
            surface = SurfaceDark,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Ink,
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("سیزا", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                            Text("پیام‌رسان شما", fontSize = 12.sp, color = Color.LightGray)
                        }
                    },
                    actions = {
                        IconButton(onClick = { }) { Icon(Icons.Default.Add, "گفت‌وگوی جدید") }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Ink)
                )
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("جست‌وجوی گفتگوها") },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Accent,
                        unfocusedBorderColor = Color(0xFF344158),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    )
                )
                Spacer(Modifier.height(20.dp))
                Text("گفت‌وگوها", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(10.dp))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(chats.filter { it.name.contains(query, ignoreCase = true) }) { chat ->
                        Row(
                            Modifier.fillMaxWidth()
                                .clickable { selected = chat.name }
                                .background(SurfaceDark, RoundedCornerShape(18.dp))
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                Modifier.size(50.dp).background(Accent.copy(alpha = 0.22f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(chat.avatar, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(chat.name, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(4.dp))
                                Text(chat.message, color = Color.LightGray, fontSize = 13.sp)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(chat.time, color = Color.LightGray, fontSize = 11.sp)
                                if (chat.unread > 0) {
                                    Spacer(Modifier.height(6.dp))
                                    Box(Modifier.background(Accent, CircleShape).padding(horizontal = 7.dp, vertical = 3.dp)) {
                                        Text(chat.unread.toString(), fontSize = 11.sp, color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.weight(1f))
                Text(
                    "نسخه آزمایشی ۰.۱ — فعلاً محیط نمایشی است",
                    Modifier.align(Alignment.CenterHorizontally).padding(vertical = 12.dp),
                    color = Color.Gray,
                    fontSize = 11.sp
                )
            }
        }
        selected?.let { name ->
            AlertDialog(
                onDismissRequest = { selected = null },
                title = { Text(name) },
                text = { Text("صفحه گفت‌وگو در مرحله بعد ساخته می‌شود. این نسخه هنوز به سرور پیام‌رسان متصل نیست.") },
                confirmButton = { TextButton(onClick = { selected = null }) { Text("باشه") } },
                containerColor = SurfaceDark
            )
        }
    }
}

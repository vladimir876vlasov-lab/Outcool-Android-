package com.outcool.app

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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Purple = Color(0xFF8B5CF6)
private val DeepPurple = Color(0xFF6D28D9)
private val Bg = Color(0xFF100D18)
private val Panel = Color(0xFF1B1626)
private val Muted = Color(0xFFAAA2B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { OutcoolApp() }
    }
}

@Composable
private fun OutcoolApp() {
    var tab by remember { mutableIntStateOf(0) }
    MaterialTheme(colorScheme = darkColorScheme(primary = Purple, secondary = Color(0xFFC4B5FD), background = Bg, surface = Panel)) {
        Scaffold(
            containerColor = Bg,
            topBar = {
                Row(Modifier.fillMaxWidth().padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(42.dp).clip(RoundedCornerShape(14.dp)).background(Purple), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Forum, null, tint = Color.White)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Outcool", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                        Text("Общайся без границ", color = Muted, fontSize = 12.sp)
                    }
                    IconButton(onClick = { tab = 3 }) { Icon(Icons.Default.Settings, "Настройки", tint = Color.White) }
                }
            },
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    val labels = listOf("Чаты", "Контакты", "Звонки", "Профиль")
                    val icons = listOf(Icons.Default.Chat, Icons.Default.People, Icons.Default.Call, Icons.Default.Person)
                    labels.forEachIndexed { index, label ->
                        NavigationBarItem(selected = tab == index, onClick = { tab = index },
                            icon = { Icon(icons[index], label) }, label = { Text(label) },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Purple, selectedTextColor = Color.White,
                                indicatorColor = DeepPurple.copy(alpha = .3f), unselectedIconColor = Muted, unselectedTextColor = Muted))
                    }
                }
            }
        ) { padding ->
            when (tab) {
                0 -> Chats(Modifier.padding(padding))
                1 -> Placeholder("Контакты", "Здесь появятся твои контакты.", Icons.Default.People, Modifier.padding(padding))
                2 -> Placeholder("Звонки", "Здесь будет история звонков.", Icons.Default.Call, Modifier.padding(padding))
                else -> Placeholder("Профиль", "Твой профиль Outcool", Icons.Default.AccountCircle, Modifier.padding(padding))
            }
        }
    }
}

private data class Chat(val name: String, val message: String, val time: String, val avatar: String, val unread: Int = 0)

@Composable
private fun Chats(modifier: Modifier = Modifier) {
    val chats = listOf(Chat("Команда Outcool", "Добро пожаловать в Outcool 2.0!", "09:41", "O", 2),
        Chat("Избранное", "Твои сохранённые сообщения", "Вчера", "★"), Chat("Александр", "Привет! Как дела?", "Вт", "А"))
    Column(modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        OutlinedTextField(value = "", onValueChange = {}, readOnly = true, placeholder = { Text("Поиск чатов", color = Muted) },
            leadingIcon = { Icon(Icons.Default.Search, null, tint = Muted) }, modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp), colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Panel, focusedContainerColor = Panel, unfocusedBorderColor = Color.Transparent, focusedBorderColor = Purple))
        Spacer(Modifier.height(18.dp))
        Text("Сообщения", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            items(chats) { chat ->
                Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).clickable {}.padding(8.dp, 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(52.dp).clip(CircleShape).background(DeepPurple.copy(alpha = .55f)), contentAlignment = Alignment.Center) {
                        Text(chat.avatar, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(chat.name, color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text(chat.message, color = Muted, fontSize = 13.sp, maxLines = 1)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(chat.time, color = Muted, fontSize = 11.sp)
                        if (chat.unread > 0) {
                            Spacer(Modifier.height(5.dp))
                            Box(Modifier.clip(CircleShape).background(Purple).padding(horizontal = 7.dp, vertical = 3.dp)) {
                                Text(chat.unread.toString(), color = Color.White, fontSize = 11.sp)
                            }
                        }
                    }
                }
                HorizontalDivider(color = Color.White.copy(alpha = .06f))
            }
        }
    }
}

@Composable
private fun Placeholder(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Box(Modifier.size(84.dp).clip(RoundedCornerShape(26.dp)).background(DeepPurple.copy(alpha = .35f)), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = Purple, modifier = Modifier.size(40.dp))
        }
        Spacer(Modifier.height(18.dp))
        Text(title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, color = Muted, fontSize = 14.sp)
    }
}

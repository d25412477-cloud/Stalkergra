package com.stalktg.app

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF101B29)
private val Panel = Color(0xFF1D2B3C)
private val Blue = Color(0xFF3390EC)
private val White = Color(0xFFF1F4F8)
private val Muted = Color(0xFF9BAABD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                STALKTG()
            }
        }
    }
}

@Composable
fun STALKTG() {
    var tab by remember { mutableIntStateOf(0) }

    val names = listOf("Чаты", "Контакты", "Настройки", "Профиль")
    val icons = listOf(
        Icons.Default.Chat,
        Icons.Default.Contacts,
        Icons.Default.Settings,
        Icons.Default.Person
    )

    Scaffold(
        containerColor = Bg,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Bg)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "STALKTG",
                    color = White,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    Icons.Default.Search,
                    contentDescription = "Поиск",
                    tint = White,
                    modifier = Modifier.padding(end = 20.dp)
                )
                Icon(
                    Icons.Default.MoreVert,
                    contentDescription = "Меню",
                    tint = White
                )
            }
        },
        bottomBar = {
            NavigationBar(containerColor = Panel) {
                names.forEachIndexed { index, name ->
                    NavigationBarItem(
                        selected = tab == index,
                        onClick = { tab = index },
                        icon = { Icon(icons[index], contentDescription = name) },
                        label = { Text(name, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Blue,
                            selectedTextColor = Blue,
                            unselectedIconColor = Muted,
                            unselectedTextColor = Muted,
                            indicatorColor = Bg
                        )
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Bg)
        ) {
            when (tab) {
                0 -> ChatsScreen()
                1 -> ContactsScreen()
                2 -> SettingsScreen()
                3 -> ProfileScreen()
            }
        }
    }
}

@Composable
fun ChatsScreen() {
    val chats = listOf(
        "Создание сталк грама" to "У меня 2 мечты...",
        "Домик Сантиано" to "Руки вверх - А он тебя целует",
        "RocketX • LIVE" to "ЖЕНЯ выходит",
        "Тренды" to "Найден новый материал",
        "Москотренде" to "Последнее сообщение",
        "Смска • Анонимный чат" to "Новое сообщение",
        "ан" to "Напиши что-нибудь",
        "Будем общаться?" to "У тебя 2 непрочитанных сообщения",
        "Ответы" to "Последнее сообщение"
    )

    LazyColumn {
        items(chats) { chat ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { }
                    .padding(horizontal = 14.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Avatar(chat.first().toString())
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(chat.first(), color = White, fontSize = 16.sp)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        chat.second,
                        color = Muted,
                        fontSize = 13.sp,
                        maxLines = 1
                    )
                }
                Text("13:17", color = Muted, fontSize = 11.sp)
            }
            HorizontalDivider(color = Panel.copy(alpha = 0.5f))
        }
    }
}

@Composable
fun ContactsScreen() {
    val contacts = listOf(
        "Storm", "is", "Баба Люда", "Карина", "ден", "Андрий",
        "Ганна Ната", "W"
    )

    LazyColumn {
        item {
            Text(
                "Мои контакты",
                color = Muted,
                modifier = Modifier.padding(16.dp),
                fontSize = 14.sp
            )
        }
        items(contacts) { name ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .clickable { }
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Avatar(name.take(1))
                Spacer(Modifier.width(14.dp))
                Column {
                    Text(name, color = White, fontSize = 16.sp)
                    Text("был(а) недавно", color = Muted, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun SettingsScreen() {
    val sections = listOf(
        "Аккаунт" to "Номер, имя пользователя, о себе",
        "Настройки чатов" to "Обои, размер текста, анимации",
        "Конфиденциальность" to "Время посещения, звонки",
        "Уведомления" to "Звуки и сообщения",
        "Данные и память" to "Настройки загрузки медиафайлов",
        "Папки с чатами" to "Сортировка чатов",
        "Устройства" to "Активные сеансы",
        "Энергосбережение" to "Настройки экономии энергии",
        "Язык" to "Язык приложения",
        "Telegram Premium" to "Дополнительные возможности",
        "Звёзды Telegram" to "Баланс и возможности",
        "Telegram для бизнеса" to "Инструменты бизнеса",
        "Отправить подарок" to "Подарки пользователям",
        "Помощь" to "Задать вопрос и FAQ",
        "Вопросы о Telegram" to "Информация о приложении",
        "Функции телеги" to "Дополнительные функции",
        "Политика конфиденциальности" to "Правила обработки данных"
    )

    LazyColumn(contentPadding = PaddingValues(12.dp)) {
        items(sections) { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .background(Panel, RoundedCornerShape(12.dp))
                    .clickable { }
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Circle,
                    contentDescription = null,
                    tint = Blue,
                    modifier = Modifier.size(19.dp)
                )
                Spacer(Modifier.width(14.dp))
                Column {
                    Text(item.first, color = White, fontSize = 15.sp)
                    Text(item.second, color = Muted, fontSize = 11.sp)
                }
            }
        }
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Panel, RoundedCornerShape(16.dp))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Avatar("S")
            Spacer(Modifier.height(12.dp))
            Text("STALKTG User", color = White, fontSize = 21.sp)
            Text("@username", color = Muted, fontSize = 14.sp)
        }

        Spacer(Modifier.height(12.dp))

        listOf(
            "Аккаунт" to "Информация о пользователе",
            "Номер телефона" to "Не указан",
            "Имя пользователя" to "@username",
            "Дата рождения" to "Не указана",
            "О себе" to "Добавить информацию",
            "Публикации" to "Мои публикации",
            "Архив публикаций" to "Архив"
        ).forEach { item ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Panel, RoundedCornerShape(10.dp))
                    .padding(14.dp)
            ) {
                Text(item.first, color = White, fontSize = 15.sp)
                Text(item.second, color = Muted, fontSize = 12.sp)
            }
            Spacer(Modifier.height(6.dp))
        }
    }
}

@Composable
fun Avatar(letter: String) {
    Box(
        modifier = Modifier
            .size(49.dp)
            .background(Blue, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            letter.uppercase(),
            color = White,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

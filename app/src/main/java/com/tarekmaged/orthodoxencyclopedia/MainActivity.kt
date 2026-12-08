package com.tarekmaged.orthodoxencyclopedia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { OrthodoxApp() }
    }
}

private data class Section(val title: String, val subtitle: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun OrthodoxApp() {
    val sections = listOf(
        Section("الكتاب المقدس", "العهد القديم والعهد الجديد", Icons.Default.MenuBook),
        Section("موسوعة القديسين", "سير القديسين والشهداء", Icons.Default.Church),
        Section("العقيدة الأرثوذكسية", "الإيمان والتعليم الكنسي", Icons.Default.AutoStories),
        Section("الطقوس والعبادة", "الأسرار والصلوات والأصوام", Icons.Default.LocalLibrary),
        Section("التاريخ الكنسي", "تاريخ الكنيسة والمجامع", Icons.Default.AccountBalance),
        Section("التفسير والتأملات", "دراسة وتأمل في كلمة الله", Icons.Default.Lightbulb),
        Section("الأسئلة الشائعة", "إجابات مبسطة وموثقة", Icons.Default.QuestionAnswer),
        Section("المفضلة", "الموضوعات المحفوظة", Icons.Default.Favorite)
    )
    var selected by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }
    var dark by remember { mutableStateOf(false) }
    var showSaintsLibrary by remember { mutableStateOf(false) }
    var activeStudyLibrary by remember { mutableStateOf<String?>(null) }
    var showLiturgyLibrary by remember { mutableStateOf(false) }
    var showInterpretationLibrary by remember { mutableStateOf(false) }
    var showFaqLibrary by remember { mutableStateOf(false) }
    val colorScheme = if (dark) darkColorScheme(primary = androidx.compose.ui.graphics.Color(0xFFD7B56D)) else lightColorScheme(primary = androidx.compose.ui.graphics.Color(0xFF17365D), secondary = androidx.compose.ui.graphics.Color(0xFFB28A43))
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(colorScheme = colorScheme) {
            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                        title = { Text("الموسوعة المسيحية الأرثوذكسية", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                        actions = { IconButton(onClick = { dark = !dark }) { Icon(if (dark) Icons.Default.LightMode else Icons.Default.DarkMode, "تغيير المظهر") } }
                    )
                },
                bottomBar = {
                    NavigationBar {
                        NavigationBarItem(selected == 0, { showSaintsLibrary = false; selected = 0 }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("الرئيسية") })
                        NavigationBarItem(selected == 1, { showSaintsLibrary = false; selected = 1 }, icon = { Icon(Icons.Default.MenuBook, null) }, label = { Text("الكتاب") })
                        NavigationBarItem(selected == 2, { showSaintsLibrary = false; selected = 2 }, icon = { Icon(Icons.Default.Favorite, null) }, label = { Text("المفضلة") })
                        NavigationBarItem(selected == 3, { showSaintsLibrary = false; selected = 3 }, icon = { Icon(Icons.Default.Settings, null) }, label = { Text("الإعدادات") })
                    }
                }
            ) { padding ->
                if (showFaqLibrary) {
                    FaqLibraryScreen(
                        onBack = { showFaqLibrary = false },
                        modifier = Modifier.padding(padding)
                    )
                } else if (showInterpretationLibrary) {
                    InterpretationLibraryScreen(
                        onBack = { showInterpretationLibrary = false },
                        modifier = Modifier.padding(padding)
                    )
                } else if (showLiturgyLibrary) {
                    LiturgyLibraryScreen(
                        onBack = { showLiturgyLibrary = false },
                        modifier = Modifier.padding(padding)
                    )
                } else if (activeStudyLibrary != null) {
                    val studyTitle = activeStudyLibrary!!
                    DoctrineHistoryLibraryScreen(
                        title = studyTitle,
                        entries = if (studyTitle == "العقيدة الأرثوذكسية") OrthodoxStudyCatalog.doctrine else OrthodoxStudyCatalog.history,
                        onBack = { activeStudyLibrary = null },
                        modifier = Modifier.padding(padding)
                    )
                } else if (showSaintsLibrary) {
                    SaintsLibraryScreen(
                        onBack = { showSaintsLibrary = false },
                        modifier = Modifier.padding(padding)
                    )
                } else if (selected == 1) {
                    BibleLibraryScreen(Modifier.padding(padding))
                } else if (selected == 2) {
                    FavoritesLibraryScreen(Modifier.padding(padding))
                } else when (selected) {
                    3 -> Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("الإعدادات", style = MaterialTheme.typography.headlineSmall)
                        Row(verticalAlignment = Alignment.CenterVertically) { Text("الوضع الليلي", Modifier.weight(1f)); Switch(dark, { dark = it }) }
                        Text("إعداد وتطوير: طارق ماجد", style = MaterialTheme.typography.bodyMedium)
                        Text("الإصدار 1.0.0")
                    }
                    else -> Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
                        Text(if (selected == 1) "مكتبة الكتاب المقدس" else if (selected == 2) "المفضلة" else "مرحبًا بك في موسوعتك", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(top = 16.dp, bottom = 12.dp))
                        OutlinedTextField(query, { query = it }, Modifier.fillMaxWidth(), placeholder = { Text("ابحث في الموسوعة...") }, leadingIcon = { Icon(Icons.Default.Search, null) }, singleLine = true)
                        if (selected == 0) {
                            Text("مرجعك المنظم للتعرّف على الإيمان والتراث الأرثوذكسي", modifier = Modifier.padding(vertical = 14.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        val visible = sections.filter { it.title.contains(query, true) || it.subtitle.contains(query, true) }.let { if (selected == 1) it.filter { s -> s.title == "الكتاب المقدس" } else if (selected == 2) emptyList() else it }
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 16.dp)) {
                            items(visible) { section ->
                                Card(
                                    onClick = {
                                        when (section.title) {
                                            "موسوعة القديسين" -> showSaintsLibrary = true
                                            "الطقوس والعبادة" -> showLiturgyLibrary = true
                                            "التفسير والتأملات" -> showInterpretationLibrary = true
                                            "الأسئلة الشائعة" -> showFaqLibrary = true
                                            "العقيدة الأرثوذكسية", "التاريخ الكنسي" -> activeStudyLibrary = section.title
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Icon(section.icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(32.dp))
                                        Spacer(Modifier.width(14.dp))
                                        Column(Modifier.weight(1f)) {
                                            Text(section.title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                            Text(section.subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
                                        }
                                        Icon(Icons.Default.ChevronLeft, null)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

package com.tarekmaged.orthodoxencyclopedia

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun BibleLibraryScreen(modifier: Modifier = Modifier) {
    var testament by remember { mutableStateOf(BibleTestament.OLD) }
    var search by remember { mutableStateOf("") }
    var selectedBook by remember { mutableStateOf<BibleBook?>(null) }
    var selectedChapter by remember { mutableStateOf<Int?>(null) }
    val tabs = BibleTestament.values()
    val visibleBooks = remember(testament, search) {
        BibleCatalog.booksFor(testament).filter {
            it.name.contains(search.trim(), ignoreCase = true) ||
                it.id.contains(search.trim(), ignoreCase = true)
        }
    }

    Column(modifier = modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Text("مكتبة الكتاب المقدس", style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp, bottom = 8.dp))
        if (selectedBook == null) {
            TabRow(selectedTabIndex = tabs.indexOf(testament)) {
                tabs.forEach { item ->
                    Tab(selected = testament == item, onClick = { testament = item },
                        text = { Text(item.displayName) })
                }
            }
            OutlinedTextField(value = search, onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 8.dp),
                label = { Text("ابحث عن سفر") }, singleLine = true)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 20.dp)) {
                items(visibleBooks, key = { it.id }) { book ->
                    Card(onClick = { selectedBook = book; selectedChapter = null },
                        modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.fillMaxWidth().padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(book.name, fontWeight = FontWeight.SemiBold)
                            Text("${book.chapterCount} إصحاحًا",
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        } else {
            val book = selectedBook!!
            androidx.compose.material3.TextButton(onClick = {
                selectedBook = null
                selectedChapter = null
            }) { Text("رجوع إلى قائمة الأسفار") }
            Text(book.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(selectedChapter?.let { "الإصحاح $it — النص الكتابي سيُربط بعد اعتماد الترجمة المرخّصة." }
                ?: "اختر رقم الإصحاح",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 12.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items((1..book.chapterCount).toList()) { chapter ->
                    Card(onClick = { selectedChapter = chapter },
                        modifier = Modifier.fillMaxWidth()) {
                        Text("الإصحاح $chapter", modifier = Modifier.padding(16.dp),
                            fontWeight = if (selectedChapter == chapter) FontWeight.Bold else FontWeight.Normal)
                    }
                }
            }
        }
    }
}

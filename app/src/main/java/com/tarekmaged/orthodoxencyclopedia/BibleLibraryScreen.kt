package com.tarekmaged.orthodoxencyclopedia

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private const val BIBLE_PREFERENCES = "bible_library"
private const val BOOKMARKS_KEY = "bookmarks"

private fun chapterReference(bookId: String, chapter: Int): String = "$bookId:$chapter"
private fun notePreferenceKey(bookId: String, chapter: Int): String = "note:$bookId:$chapter"

@Composable
fun BibleLibraryScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val preferences = remember(context) {
        context.getSharedPreferences(BIBLE_PREFERENCES, Context.MODE_PRIVATE)
    }
    var testament by remember { mutableStateOf(BibleTestament.OLD) }
    var search by remember { mutableStateOf("") }
    var selectedBook by remember { mutableStateOf<BibleBook?>(null) }
    var selectedChapter by remember { mutableStateOf<Int?>(null) }
    var showBookmarks by remember { mutableStateOf(false) }
    var bookmarksRevision by remember { mutableIntStateOf(0) }

    val tabs = BibleTestament.values()
    val visibleBooks = remember(testament, search) {
        BibleCatalog.booksFor(testament).filter {
            it.name.contains(search.trim(), ignoreCase = true) ||
                it.id.contains(search.trim(), ignoreCase = true)
        }
    }
    val savedChapters = remember(bookmarksRevision) {
        preferences.getStringSet(BOOKMARKS_KEY, emptySet())
            .orEmpty()
            .sorted()
    }

    Column(modifier = modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Text(
            "مكتبة الكتاب المقدس",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
        )

        if (selectedBook == null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { showBookmarks = false },
                    modifier = Modifier.weight(1f)
                ) { Text("كل الأسفار") }
                OutlinedButton(
                    onClick = { showBookmarks = true },
                    modifier = Modifier.weight(1f)
                ) { Text("محفوظاتي (${savedChapters.size})") }
            }

            if (showBookmarks) {
                Text(
                    "الإصحاحات التي أضفتها إلى محفوظاتك",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(vertical = 12.dp)
                )
                if (savedChapters.isEmpty()) {
                    Text(
                        "لا توجد إصحاحات محفوظة حتى الآن. افتح أي سفر ثم أضف إصحاحًا إلى محفوظاتك.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(bottom = 20.dp)
                    ) {
                        items(savedChapters, key = { it }) { reference ->
                            val separator = reference.lastIndexOf(':')
                            val bookId = reference.substring(0, separator)
                            val chapter = reference.substring(separator + 1).toIntOrNull()
                            val book = BibleCatalog.books.firstOrNull { it.id == bookId }
                            if (book != null && chapter != null) {
                                Card(
                                    onClick = {
                                        selectedBook = book
                                        selectedChapter = chapter
                                        showBookmarks = false
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        "${book.name} — الإصحاح $chapter",
                                        modifier = Modifier.padding(16.dp),
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                TabRow(selectedTabIndex = tabs.indexOf(testament)) {
                    tabs.forEach { item ->
                        Tab(
                            selected = testament == item,
                            onClick = { testament = item },
                            text = { Text(item.displayName) }
                        )
                    }
                }
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 8.dp),
                    label = { Text("ابحث عن سفر") },
                    singleLine = true
                )
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(bottom = 20.dp)
                ) {
                    items(visibleBooks, key = { it.id }) { book ->
                        Card(
                            onClick = {
                                selectedBook = book
                                selectedChapter = null
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(book.name, fontWeight = FontWeight.SemiBold)
                                Text(
                                    "${book.chapterCount} إصحاحًا",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        } else {
            val book = selectedBook!!
            TextButton(onClick = {
                selectedBook = null
                selectedChapter = null
            }) { Text("رجوع إلى قائمة الأسفار") }
            Text(
                book.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            if (selectedChapter == null) {
                Text(
                    "اختر رقم الإصحاح",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(vertical = 12.dp)
                )
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items((1..book.chapterCount).toList()) { chapter ->
                        Card(
                            onClick = { selectedChapter = chapter },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "الإصحاح $chapter",
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }
            } else {
                val chapter = selectedChapter!!
                FavoriteToggle("bible:" + book.id + ":" + chapter, book.name + " — الإصحاح " + chapter)
                val reference = chapterReference(book.id, chapter)
                var note by remember(book.id, chapter) {
                    mutableStateOf(preferences.getString(notePreferenceKey(book.id, chapter), "") ?: "")
                }
                var isBookmarked by remember(book.id, chapter, bookmarksRevision) {
                    mutableStateOf(reference in savedChapters)
                }
                var noteSaved by remember(book.id, chapter) { mutableStateOf(false) }

                Text(
                    "الإصحاح $chapter",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
                )
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "سيظهر نص الإصحاح هنا بعد ربط ترجمة عربية مرخّصة وتوثيق مصدرها. يمكنك حاليًا حفظ ملاحظاتك الشخصية ووضع علامة مرجعية للإصحاح.",
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { if (chapter > 1) selectedChapter = chapter - 1 },
                        enabled = chapter > 1,
                        modifier = Modifier.weight(1f)
                    ) { Text("السابق") }
                    OutlinedButton(
                        onClick = { if (chapter < book.chapterCount) selectedChapter = chapter + 1 },
                        enabled = chapter < book.chapterCount,
                        modifier = Modifier.weight(1f)
                    ) { Text("التالي") }
                }
                OutlinedTextField(
                    value = note,
                    onValueChange = {
                        note = it
                        noteSaved = false
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    label = { Text("ملاحظاتي على الإصحاح") },
                    minLines = 3
                )
                Button(
                    onClick = {
                        preferences.edit()
                            .putString(notePreferenceKey(book.id, chapter), note.trim())
                            .apply()
                        noteSaved = true
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) { Text("حفظ الملاحظة") }
                if (noteSaved) {
                    Text(
                        "تم حفظ ملاحظتك على هذا الجهاز.",
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                OutlinedButton(
                    onClick = {
                        val updated = preferences.getStringSet(BOOKMARKS_KEY, emptySet())
                            .orEmpty().toMutableSet()
                        if (isBookmarked) updated.remove(reference) else updated.add(reference)
                        preferences.edit().putStringSet(BOOKMARKS_KEY, updated).apply()
                        isBookmarked = !isBookmarked
                        bookmarksRevision++
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) {
                    Text(if (isBookmarked) "إزالة من المحفوظات" else "إضافة إلى المحفوظات")
                }
            }
        }
    }
}
}{book.id}:${'
                val reference = chapterReference(book.id, chapter)
                var note by remember(book.id, chapter) {
                    mutableStateOf(preferences.getString(notePreferenceKey(book.id, chapter), "") ?: "")
                }
                var isBookmarked by remember(book.id, chapter, bookmarksRevision) {
                    mutableStateOf(reference in savedChapters)
                }
                var noteSaved by remember(book.id, chapter) { mutableStateOf(false) }

                Text(
                    "الإصحاح $chapter",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
                )
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "سيظهر نص الإصحاح هنا بعد ربط ترجمة عربية مرخّصة وتوثيق مصدرها. يمكنك حاليًا حفظ ملاحظاتك الشخصية ووضع علامة مرجعية للإصحاح.",
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { if (chapter > 1) selectedChapter = chapter - 1 },
                        enabled = chapter > 1,
                        modifier = Modifier.weight(1f)
                    ) { Text("السابق") }
                    OutlinedButton(
                        onClick = { if (chapter < book.chapterCount) selectedChapter = chapter + 1 },
                        enabled = chapter < book.chapterCount,
                        modifier = Modifier.weight(1f)
                    ) { Text("التالي") }
                }
                OutlinedTextField(
                    value = note,
                    onValueChange = {
                        note = it
                        noteSaved = false
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    label = { Text("ملاحظاتي على الإصحاح") },
                    minLines = 3
                )
                Button(
                    onClick = {
                        preferences.edit()
                            .putString(notePreferenceKey(book.id, chapter), note.trim())
                            .apply()
                        noteSaved = true
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) { Text("حفظ الملاحظة") }
                if (noteSaved) {
                    Text(
                        "تم حفظ ملاحظتك على هذا الجهاز.",
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                OutlinedButton(
                    onClick = {
                        val updated = preferences.getStringSet(BOOKMARKS_KEY, emptySet())
                            .orEmpty().toMutableSet()
                        if (isBookmarked) updated.remove(reference) else updated.add(reference)
                        preferences.edit().putStringSet(BOOKMARKS_KEY, updated).apply()
                        isBookmarked = !isBookmarked
                        bookmarksRevision++
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) {
                    Text(if (isBookmarked) "إزالة من المحفوظات" else "إضافة إلى المحفوظات")
                }
            }
        }
    }
}
}chapter", "${'
                val reference = chapterReference(book.id, chapter)
                var note by remember(book.id, chapter) {
                    mutableStateOf(preferences.getString(notePreferenceKey(book.id, chapter), "") ?: "")
                }
                var isBookmarked by remember(book.id, chapter, bookmarksRevision) {
                    mutableStateOf(reference in savedChapters)
                }
                var noteSaved by remember(book.id, chapter) { mutableStateOf(false) }

                Text(
                    "الإصحاح $chapter",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
                )
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "سيظهر نص الإصحاح هنا بعد ربط ترجمة عربية مرخّصة وتوثيق مصدرها. يمكنك حاليًا حفظ ملاحظاتك الشخصية ووضع علامة مرجعية للإصحاح.",
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { if (chapter > 1) selectedChapter = chapter - 1 },
                        enabled = chapter > 1,
                        modifier = Modifier.weight(1f)
                    ) { Text("السابق") }
                    OutlinedButton(
                        onClick = { if (chapter < book.chapterCount) selectedChapter = chapter + 1 },
                        enabled = chapter < book.chapterCount,
                        modifier = Modifier.weight(1f)
                    ) { Text("التالي") }
                }
                OutlinedTextField(
                    value = note,
                    onValueChange = {
                        note = it
                        noteSaved = false
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    label = { Text("ملاحظاتي على الإصحاح") },
                    minLines = 3
                )
                Button(
                    onClick = {
                        preferences.edit()
                            .putString(notePreferenceKey(book.id, chapter), note.trim())
                            .apply()
                        noteSaved = true
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) { Text("حفظ الملاحظة") }
                if (noteSaved) {
                    Text(
                        "تم حفظ ملاحظتك على هذا الجهاز.",
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                OutlinedButton(
                    onClick = {
                        val updated = preferences.getStringSet(BOOKMARKS_KEY, emptySet())
                            .orEmpty().toMutableSet()
                        if (isBookmarked) updated.remove(reference) else updated.add(reference)
                        preferences.edit().putStringSet(BOOKMARKS_KEY, updated).apply()
                        isBookmarked = !isBookmarked
                        bookmarksRevision++
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) {
                    Text(if (isBookmarked) "إزالة من المحفوظات" else "إضافة إلى المحفوظات")
                }
            }
        }
    }
}
}{book.name} — الإصحاح ${'
                val reference = chapterReference(book.id, chapter)
                var note by remember(book.id, chapter) {
                    mutableStateOf(preferences.getString(notePreferenceKey(book.id, chapter), "") ?: "")
                }
                var isBookmarked by remember(book.id, chapter, bookmarksRevision) {
                    mutableStateOf(reference in savedChapters)
                }
                var noteSaved by remember(book.id, chapter) { mutableStateOf(false) }

                Text(
                    "الإصحاح $chapter",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
                )
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "سيظهر نص الإصحاح هنا بعد ربط ترجمة عربية مرخّصة وتوثيق مصدرها. يمكنك حاليًا حفظ ملاحظاتك الشخصية ووضع علامة مرجعية للإصحاح.",
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { if (chapter > 1) selectedChapter = chapter - 1 },
                        enabled = chapter > 1,
                        modifier = Modifier.weight(1f)
                    ) { Text("السابق") }
                    OutlinedButton(
                        onClick = { if (chapter < book.chapterCount) selectedChapter = chapter + 1 },
                        enabled = chapter < book.chapterCount,
                        modifier = Modifier.weight(1f)
                    ) { Text("التالي") }
                }
                OutlinedTextField(
                    value = note,
                    onValueChange = {
                        note = it
                        noteSaved = false
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    label = { Text("ملاحظاتي على الإصحاح") },
                    minLines = 3
                )
                Button(
                    onClick = {
                        preferences.edit()
                            .putString(notePreferenceKey(book.id, chapter), note.trim())
                            .apply()
                        noteSaved = true
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) { Text("حفظ الملاحظة") }
                if (noteSaved) {
                    Text(
                        "تم حفظ ملاحظتك على هذا الجهاز.",
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                OutlinedButton(
                    onClick = {
                        val updated = preferences.getStringSet(BOOKMARKS_KEY, emptySet())
                            .orEmpty().toMutableSet()
                        if (isBookmarked) updated.remove(reference) else updated.add(reference)
                        preferences.edit().putStringSet(BOOKMARKS_KEY, updated).apply()
                        isBookmarked = !isBookmarked
                        bookmarksRevision++
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) {
                    Text(if (isBookmarked) "إزالة من المحفوظات" else "إضافة إلى المحفوظات")
                }
            }
        }
    }
}
}chapter")
                val reference = chapterReference(book.id, chapter)
                var note by remember(book.id, chapter) {
                    mutableStateOf(preferences.getString(notePreferenceKey(book.id, chapter), "") ?: "")
                }
                var isBookmarked by remember(book.id, chapter, bookmarksRevision) {
                    mutableStateOf(reference in savedChapters)
                }
                var noteSaved by remember(book.id, chapter) { mutableStateOf(false) }

                Text(
                    "الإصحاح $chapter",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
                )
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "سيظهر نص الإصحاح هنا بعد ربط ترجمة عربية مرخّصة وتوثيق مصدرها. يمكنك حاليًا حفظ ملاحظاتك الشخصية ووضع علامة مرجعية للإصحاح.",
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { if (chapter > 1) selectedChapter = chapter - 1 },
                        enabled = chapter > 1,
                        modifier = Modifier.weight(1f)
                    ) { Text("السابق") }
                    OutlinedButton(
                        onClick = { if (chapter < book.chapterCount) selectedChapter = chapter + 1 },
                        enabled = chapter < book.chapterCount,
                        modifier = Modifier.weight(1f)
                    ) { Text("التالي") }
                }
                OutlinedTextField(
                    value = note,
                    onValueChange = {
                        note = it
                        noteSaved = false
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    label = { Text("ملاحظاتي على الإصحاح") },
                    minLines = 3
                )
                Button(
                    onClick = {
                        preferences.edit()
                            .putString(notePreferenceKey(book.id, chapter), note.trim())
                            .apply()
                        noteSaved = true
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) { Text("حفظ الملاحظة") }
                if (noteSaved) {
                    Text(
                        "تم حفظ ملاحظتك على هذا الجهاز.",
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                OutlinedButton(
                    onClick = {
                        val updated = preferences.getStringSet(BOOKMARKS_KEY, emptySet())
                            .orEmpty().toMutableSet()
                        if (isBookmarked) updated.remove(reference) else updated.add(reference)
                        preferences.edit().putStringSet(BOOKMARKS_KEY, updated).apply()
                        isBookmarked = !isBookmarked
                        bookmarksRevision++
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) {
                    Text(if (isBookmarked) "إزالة من المحفوظات" else "إضافة إلى المحفوظات")
                }
            }
        }
    }
}

package com.tarekmaged.orthodoxencyclopedia

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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

private const val FAVORITES_PREFS = "orthodox_favorites"
private const val FAVORITES_KEY = "items"

private fun favoriteStore(context: android.content.Context) =
    context.getSharedPreferences(FAVORITES_PREFS, android.content.Context.MODE_PRIVATE)

@Composable
fun FavoriteToggle(itemId: String, title: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val prefs = remember(context) { favoriteStore(context) }
    var revision by remember(itemId) { mutableIntStateOf(0) }
    val saved = remember(itemId, revision) {
        prefs.getStringSet(FAVORITES_KEY, emptySet()).orEmpty().contains(itemId)
    }
    OutlinedButton(
        onClick = {
            val updated = prefs.getStringSet(FAVORITES_KEY, emptySet()).orEmpty().toMutableSet()
            if (saved) updated.remove(itemId) else updated.add(itemId)
            prefs.edit().putStringSet(FAVORITES_KEY, updated).apply()
            prefs.edit().putString("title:$itemId", title).apply()
            revision++
        },
        modifier = modifier.fillMaxWidth()
    ) {
        Text(if (saved) "إزالة من المفضلة" else "إضافة إلى المفضلة")
    }
}

@Composable
fun FavoritesLibraryScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val prefs = remember(context) { favoriteStore(context) }
    var revision by remember { mutableIntStateOf(0) }
    val saved = remember(revision) {
        prefs.getStringSet(FAVORITES_KEY, emptySet()).orEmpty().mapNotNull { id ->
            val title = prefs.getString("title:$id", null)
            if (title == null) null else id to title
        }.sortedBy { it.second }
    }
    Column(modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Text("المفضلة", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp, bottom = 8.dp))
        Text("موضوعاتك المحفوظة على هذا الجهاز.", color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(bottom = 12.dp))
        if (saved.isEmpty()) {
            Text("لم تحفظ موضوعات بعد. افتح أي موضوع واضغط «إضافة إلى المفضلة».", modifier = Modifier.padding(vertical = 20.dp))
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(bottom = 20.dp)) {
                items(saved, key = { it.first }) { item ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(item.second, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.titleMedium)
                            TextButton(onClick = {
                                val updated = prefs.getStringSet(FAVORITES_KEY, emptySet()).orEmpty().toMutableSet()
                                updated.remove(item.first)
                                prefs.edit().putStringSet(FAVORITES_KEY, updated).apply()
                                revision++
                            }) { Text("إزالة") }
                        }
                    }
                }
            }
        }
    }
}

package com.tarekmaged.orthodoxencyclopedia

import android.content.Intent
import android.net.Uri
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SaintsLibraryScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var search by remember { mutableStateOf("") }
    var selectedSaint by remember { mutableStateOf<SaintProfile?>(null) }
    val visibleSaints = remember(search) { SaintsCatalog.search(search) }

    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp)
    ) {
        TextButton(onClick = {
            if (selectedSaint != null) selectedSaint = null else onBack()
        }) {
            Text(if (selectedSaint == null) "رجوع إلى الرئيسية" else "رجوع إلى قائمة القديسين")
        }

        if (selectedSaint == null) {
            Text(
                "موسوعة القديسين",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
            )
            Text(
                "سير مختصرة قابلة للتوسع، مع إظهار مصدر كل سيرة.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                label = { Text("ابحث باسم القديس أو صفته") },
                singleLine = true
            )
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(visibleSaints, key = { it.id }) { saint ->
                    Card(
                        onClick = { selectedSaint = saint },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                saint.name,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                saint.title,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                "${saint.period} • ${saint.category}",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
                if (visibleSaints.isEmpty()) {
                    item {
                        Text(
                            "لا توجد نتائج مطابقة لبحثك.",
                            modifier = Modifier.padding(vertical = 20.dp)
                        )
                    }
                }
            }
        } else {
            val saint = selectedSaint!!
            FavoriteToggle("saint:" + saint.id, saint.name)
            Text(
                saint.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
            )
            Text(
                saint.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "${saint.period} • ${saint.category}",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    saint.biography,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(16.dp)
                )
            }
            Text(
                "المصدر",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            Text(
                saint.sourceLabel,
                style = MaterialTheme.typography.bodyMedium
            )
            TextButton(onClick = {
                context.startActivity(
                    Intent(Intent.ACTION_VIEW, Uri.parse(saint.sourceUrl))
                )
            }) {
                Text("فتح المصدر الكنسي")
            }
            Text(
                "هذه نبذة تمهيدية وليست دراسة تاريخية كاملة. تُراجع التواريخ والتفاصيل عند إضافة مصادر كنسية وتاريخية متخصصة.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }
}
}{saint.id}", saint.name)
            Text(
                saint.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
            )
            Text(
                saint.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "${saint.period} • ${saint.category}",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    saint.biography,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(16.dp)
                )
            }
            Text(
                "المصدر",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            Text(
                saint.sourceLabel,
                style = MaterialTheme.typography.bodyMedium
            )
            TextButton(onClick = {
                context.startActivity(
                    Intent(Intent.ACTION_VIEW, Uri.parse(saint.sourceUrl))
                )
            }) {
                Text("فتح المصدر الكنسي")
            }
            Text(
                "هذه نبذة تمهيدية وليست دراسة تاريخية كاملة. تُراجع التواريخ والتفاصيل عند إضافة مصادر كنسية وتاريخية متخصصة.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }
}

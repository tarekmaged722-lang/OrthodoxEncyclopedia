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

private data class LiturgyEntry(
    val id: String,
    val title: String,
    val summary: String,
    val details: String,
    val references: String,
    val sourceUrl: String
)

private object LiturgyCatalog {
    private const val COPTIC_CHURCH = "https://copticorthodox.church/"
    val entries = listOf(
        LiturgyEntry("baptism", "سر المعمودية", "الولادة الجديدة والدخول إلى حياة الكنيسة",
            "المعمودية سر كنسي يُقبل به الإنسان في حياة المسيح والكنيسة. ترتبط في التعليم المسيحي بالماء والروح وبوصية الرب، ويُرجع في تفاصيل الممارسة إلى كتاب طقس المعمودية والتعليم الكنسي المعتمد.",
            "متى 28:19؛ يوحنا 3:5؛ رومية 6:3–4", COPTIC_CHURCH),
        LiturgyEntry("chrismation", "سر الميرون", "ختم عطية الروح القدس",
            "يرتبط سر المسحة المقدسة بنوال ختم الروح القدس وتكريس المؤمن للحياة في المسيح. تختلف تفاصيل ترتيب الأسرار بحسب التقليد الكنسي، ويُعتمد في شرحها على المراجع الطقسية القبطية.",
            "أعمال 8:14–17؛ 1 يوحنا 2:20، 27", COPTIC_CHURCH),
        LiturgyEntry("eucharist", "سر الإفخارستيا", "التناول والشركة في جسد المسيح ودمه",
            "الإفخارستيا مركز العبادة الليتورجية، وفيها تحتفل الكنيسة بسر الشكر والشركة بحسب إيمانها بحضور المسيح. ينبغي الرجوع إلى القداس الإلهي وتعليم الكنيسة في شرح الصلوات والاستعداد للتناول.",
            "متى 26:26–28؛ يوحنا 6:51–58؛ 1 كورنثوس 11:23–29", COPTIC_CHURCH),
        LiturgyEntry("repentance", "سر التوبة والاعتراف", "مراجعة الحياة وطلب الغفران والإرشاد",
            "يدعو هذا السر المؤمن إلى التوبة الصادقة والاعتراف بخطاياه ونوال الإرشاد والحل الكنسي. لا يُستبدل الملخص هنا بالإرشاد الشخصي من أب الاعتراف.",
            "يوحنا 20:22–23؛ يعقوب 5:16؛ 1 يوحنا 1:9", COPTIC_CHURCH),
        LiturgyEntry("unction", "سر مسحة المرضى", "الصلاة من أجل المريض وطلب نعمة الله",
            "تصلّي الكنيسة من أجل المرضى وتطلب لهم نعمة الله والشفاء بحسب مشيئته. يشرح التقليد الكنسي صلوات هذا السر وزيته ورتبته في الكتب الطقسية.",
            "يعقوب 5:14–15؛ مرقس 6:13", COPTIC_CHURCH),
        LiturgyEntry("marriage", "سر الزيجة", "اتحاد مقدس في المسيح",
            "تبارك الكنيسة اتحاد الرجل والمرأة في سر الزيجة، وتدعوهما إلى المحبة والأمانة والشركة الروحية. تُراجع الشروط والصلوات والتفاصيل الرعوية لدى الكنيسة المختصة.",
            "متى 19:4–6؛ أفسس 5:25–32", COPTIC_CHURCH),
        LiturgyEntry("priesthood", "سر الكهنوت", "الخدمة الرسولية ورعاية شعب الله",
            "تُسلّم الكنيسة خدمة الكهنوت بالصلوات والرسامات الكنسية، لخدمة الأسرار والتعليم والرعاية. يتطلب شرح الدرجات والاختصاصات الرجوع إلى النظام الكنسي والكتب الطقسية.",
            "أعمال 6:6؛ 1 تيموثاوس 4:14؛ 2 تيموثاوس 1:6", COPTIC_CHURCH),
        LiturgyEntry("prayer", "الصلوات اليومية", "الصلاة الفردية والكنسية",
            "تشمل الحياة الروحية صلوات شخصية وصلوات السواعي والصلوات الجماعية. يساعد تنظيم وقت للصلاة وقراءة المزامير والإنجيل على بناء حياة روحية منتظمة. هذا القسم يقدم وصفًا ولا ينسخ نصوص كتب الصلاة المحمية.",
            "مزمور 5:3؛ دانيال 6:10؛ 1 تسالونيكي 5:17", COPTIC_CHURCH),
        LiturgyEntry("fasting", "الأصوام الكنسية", "الصوم والصلاة والتوبة",
            "الصوم ممارسة روحية تجمع ضبط النفس والصلاة والرحمة. تختلف مواقيت الأصوام ودرجات الانقطاع والتدبير الرعوي؛ لذلك ينبغي مراجعة التقويم القبطي وإرشادات الكنيسة للسنة الحالية وعدم اعتماد جدول ثابت غير محدّث.",
            "متى 6:16–18؛ أعمال 13:2–3", COPTIC_CHURCH),
        LiturgyEntry("feasts", "الأعياد الكنسية", "تذكارات حياة المسيح والقديسين",
            "تحتفل الكنيسة بأعياد السيد المسيح والعذراء والقديسين ضمن السنة الليتورجية. تعتمد التواريخ على التقويم الكنسي، وقد تختلف مقابلاتها الميلادية من عام إلى آخر؛ يُرجع إلى التقويم السنوي الرسمي.",
            "لوقا 2:10–14؛ يوحنا 20:1–18؛ عبرانيين 12:1", COPTIC_CHURCH)
    )
}

@Composable
fun LiturgyLibraryScreen(onBack: () -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var search by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<LiturgyEntry?>(null) }
    val visible = LiturgyCatalog.entries.filter {
        it.title.contains(search, true) || it.summary.contains(search, true) || it.details.contains(search, true)
    }
    Column(modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        TextButton(onClick = { if (selected != null) selected = null else onBack() }) {
            Text(if (selected == null) "رجوع إلى الرئيسية" else "رجوع إلى القائمة")
        }
        if (selected == null) {
            Text("الطقوس والعبادة", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("مدخل تعليمي إلى الأسرار والصلوات والأصوام والأعياد.", color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(vertical = 8.dp))
            OutlinedTextField(search, { search = it }, Modifier.fillMaxWidth(), label = { Text("ابحث في الطقوس والعبادة") }, singleLine = true)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(vertical = 12.dp)) {
                items(visible, key = { it.id }) { entry ->
                    Card(onClick = { selected = entry }, modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(entry.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(entry.summary, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
                if (visible.isEmpty()) item { Text("لا توجد نتائج مطابقة.", modifier = Modifier.padding(16.dp)) }
            }
        } else {
            val entry = selected!!
            FavoriteToggle("liturgy:" + entry.id, entry.title)
            Text(entry.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
            Text(entry.summary, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 4.dp))
            Card(Modifier.fillMaxWidth().padding(top = 12.dp)) {
                Text(entry.details, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(16.dp))
            }
            Text("مواضع كتابية للدراسة", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
            Text(entry.references)
            Text("المصدر الكنسي", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp))
            TextButton(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(entry.sourceUrl))) }) {
                Text("فتح الموقع الرسمي للكنيسة القبطية الأرثوذكسية")
            }
            Text("هذه مادة تعريفية أولية وليست بديلًا عن الكتب الطقسية أو إرشاد الأب الكاهن. تُراجع مواعيد الأصوام والأعياد سنويًا وفق التقويم الكنسي.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp))
        }
    }
}
}{entry.id}", entry.title)
            Text(entry.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
            Text(entry.summary, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 4.dp))
            Card(Modifier.fillMaxWidth().padding(top = 12.dp)) {
                Text(entry.details, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(16.dp))
            }
            Text("مواضع كتابية للدراسة", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
            Text(entry.references)
            Text("المصدر الكنسي", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp))
            TextButton(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(entry.sourceUrl))) }) {
                Text("فتح الموقع الرسمي للكنيسة القبطية الأرثوذكسية")
            }
            Text("هذه مادة تعريفية أولية وليست بديلًا عن الكتب الطقسية أو إرشاد الأب الكاهن. تُراجع مواعيد الأصوام والأعياد سنويًا وفق التقويم الكنسي.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp))
        }
    }
}

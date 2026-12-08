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

data class StudyEntry(
    val id: String,
    val title: String,
    val subtitle: String,
    val body: String,
    val scripture: String,
    val sourceLabel: String,
    val sourceUrl: String
)

object OrthodoxStudyCatalog {
    private const val CHURCH_HISTORY_URL =
        "https://copticorthodox.church/en/coptic-church/coptic-history/"
    private const val CHURCH_OVERVIEW_URL =
        "https://copticorthodox.church/en/coptic-church/what-is-coc/"

    val doctrine: List<StudyEntry> = listOf(
        StudyEntry(
            "trinity",
            "الثالوث القدوس",
            "إله واحد في ثلاثة أقانيم",
            "تؤمن الكنيسة بإله واحد، الآب والابن والروح القدس، ثلاثة أقانيم متمايزون بلا انقسام في الجوهر أو انفصال. هذا الإيمان ليس إيمانًا بثلاثة آلهة، بل بإله واحد كما تعلنه الكنيسة في قانون الإيمان.",
            "متى 28:19؛ 2 كورنثوس 13:14",
            "قانون الإيمان النيقاوي — نص كنسي جامع",
            CHURCH_OVERVIEW_URL
        ),
        StudyEntry(
            "incarnation",
            "التجسد الإلهي",
            "الكلمة صار جسدًا",
            "تعترف الكنيسة بأن ابن الله الكلمة تجسد من أجل خلاص الإنسان، وصار إنسانًا كاملًا دون أن يفقد لاهوته. لذلك تعلن الكنيسة وحدة شخص السيد المسيح، الإله المتأنس.",
            "يوحنا 1:1–14؛ فيلبي 2:5–11",
            "الكنيسة القبطية الأرثوذكسية — التعريف بالكنيسة",
            CHURCH_OVERVIEW_URL
        ),
        StudyEntry(
            "salvation",
            "الخلاص والنعمة",
            "عمل الله واستجابة الإنسان",
            "الخلاص عطية نعمة الله في يسوع المسيح، ويُدعى الإنسان إلى الإيمان والتوبة والحياة في المسيح. الأعمال الصالحة ليست ثمنًا للخلاص، بل ثمرة الإيمان الحي والشركة مع الله.",
            "أفسس 2:8–10؛ يوحنا 15:1–5",
            "الكتاب المقدس — مواضع للدراسة",
            CHURCH_OVERVIEW_URL
        ),
        StudyEntry(
            "church",
            "الكنيسة وجسد المسيح",
            "شركة الإيمان والعبادة",
            "الكنيسة جماعة المؤمنين المتحدة بالمسيح، تحفظ الإيمان الرسولي وتعيش الشركة في العبادة والأسرار والخدمة. وفي التقليد القبطي تُفهم الكنيسة باعتبارها امتدادًا للشهادة الرسولية التي ارتبطت بكرازة القديس مرقس في مصر.",
            "أفسس 1:22–23؛ أعمال 2:42",
            "الكنيسة القبطية الأرثوذكسية — التعريف بالكنيسة",
            CHURCH_OVERVIEW_URL
        ),
        StudyEntry(
            "sacraments",
            "الأسرار الكنسية",
            "علامات النعمة في حياة الكنيسة",
            "تعيش الكنيسة نعمة الله من خلال الأسرار المقدسة. وتُدرَس الأسرار في التقليد القبطي باعتبارها أعمالًا كنسية مقدسة مرتبطة بحياة المؤمن ونموه في المسيح، مع الرجوع إلى التعليم الطقسي المعتمد لكل سر.",
            "متى 28:19؛ يوحنا 3:5؛ 1 كورنثوس 11:23–26",
            "الكتاب المقدس — مواضع للدراسة",
            CHURCH_OVERVIEW_URL
        ),
        StudyEntry(
            "resurrection",
            "القيامة والحياة الأبدية",
            "رجاء المسيحيين",
            "قيامة السيد المسيح هي أساس الرجاء المسيحي وغلبة الموت. وتنتظر الكنيسة قيامة الأموات والحياة في الدهر الآتي، كما يعلن قانون الإيمان.",
            "1 كورنثوس 15:12–22؛ يوحنا 11:25–26",
            "قانون الإيمان — القيامة والحياة الأبدية",
            CHURCH_OVERVIEW_URL
        )
    )

    val history: List<StudyEntry> = listOf(
        StudyEntry(
            "mark-egypt",
            "كرازة القديس مرقس في مصر",
            "القرن الأول الميلادي",
            "يرتبط التقليد القبطي ببداية الكنيسة في مصر بكرازة القديس مرقس الرسول في الإسكندرية. وتعده الكنيسة كاروزها ومؤسس كرسيها الرسولي.",
            "أعمال الرسل 15:36–41؛ كولوسي 4:10",
            "الكنيسة القبطية الأرثوذكسية — تاريخ الكنيسة",
            CHURCH_HISTORY_URL
        ),
        StudyEntry(
            "early-persecution",
            "الاضطهاد والشهادة",
            "القرون الأولى",
            "واجه المسيحيون في مصر وغيرها من أقاليم الإمبراطورية الرومانية فترات اضطهاد، وصارت شهادة الشهداء جزءًا محوريًا من الذاكرة والعبادة القبطية. ينبغي دراسة كل حقبة وأسماء الشهداء بالرجوع إلى السنكسار والمصادر التاريخية.",
            "رؤيا 2:10؛ عبرانيين 11:35–40",
            "الكنيسة القبطية الأرثوذكسية — تاريخ الكنيسة",
            CHURCH_HISTORY_URL
        ),
        StudyEntry(
            "nicaea",
            "مجمع نيقية",
            "325م",
            "انعقد مجمع نيقية لمواجهة التعليم الآريوسي وصياغة إعلان إيماني يوضح إيمان الكنيسة بألوهية الابن ومساواته للآب في الجوهر. ارتبط بالحدث دور بارز للبابا ألكسندروس والقديس أثناسيوس.",
            "يوحنا 1:1؛ يوحنا 10:30",
            "الكنيسة القبطية الأرثوذكسية — تاريخ الكنيسة",
            CHURCH_HISTORY_URL
        ),
        StudyEntry(
            "monasticism",
            "نشأة الرهبنة المصرية",
            "القرنان الثالث والرابع",
            "ازدهرت في مصر أنماط متعددة من الحياة النسكية والرهبانية، من التوحد إلى الشركة المنظمة. وترتبط الذاكرة الرهبانية بأسماء أنطونيوس وبولا وباخوميوس، وكان للرهبنة المصرية أثر واسع في الحياة المسيحية.",
            "متى 19:21؛ مرقس 1:35",
            "الكنيسة القبطية الأرثوذكسية — تاريخ الكنيسة",
            CHURCH_HISTORY_URL
        ),
        StudyEntry(
            "chalcedon",
            "مجمع خلقيدونية وما تلاه",
            "451م",
            "شهد القرن الخامس خلافًا لاهوتيًا حادًا حول صياغة الإيمان بالمسيح وطبيعة الاتحاد. لم تقبل كنيسة الإسكندرية الصياغة الخلقيدونية، وتطورت بعد ذلك مسارات كنسية وتاريخية مختلفة. يحتاج هذا الملف إلى عرض نصوص المجمع ومواقف الكنائس بدقة وتوازن.",
            "يوحنا 1:14؛ كولوسي 2:9",
            "الكنيسة القبطية الأرثوذكسية — تاريخ الكنيسة",
            CHURCH_HISTORY_URL
        ),
        StudyEntry(
            "arab-era",
            "مصر في العصر العربي",
            "من القرن السابع الميلادي",
            "دخلت مصر مرحلة سياسية جديدة في القرن السابع، وتغيرت معها أوضاع المجتمع والكنيسة. استمرت الحياة الكنسية واللغة القبطية والعبادة، مع تحولات اجتماعية وإدارية امتدت عبر قرون.",
            "مزمور 102:18؛ متى 5:13–16",
            "الكنيسة القبطية الأرثوذكسية — تاريخ الكنيسة",
            CHURCH_HISTORY_URL
        )
    )
}

@Composable
fun DoctrineHistoryLibraryScreen(
    title: String,
    entries: List<StudyEntry>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var search by remember(title) { mutableStateOf("") }
    var selectedEntry by remember(title) { mutableStateOf<StudyEntry?>(null) }
    val visibleEntries = remember(entries, search) {
        entries.filter {
            it.title.contains(search, ignoreCase = true) ||
                it.subtitle.contains(search, ignoreCase = true) ||
                it.body.contains(search, ignoreCase = true)
        }
    }

    Column(modifier = modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        TextButton(onClick = {
            if (selectedEntry != null) selectedEntry = null else onBack()
        }) {
            Text(if (selectedEntry == null) "رجوع إلى الرئيسية" else "رجوع إلى القائمة")
        }

        if (selectedEntry == null) {
            Text(
                title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
            )
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                label = { Text("ابحث في الموضوعات") },
                singleLine = true
            )
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(visibleEntries, key = { it.id }) { entry ->
                    Card(
                        onClick = { selectedEntry = entry },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                entry.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                entry.subtitle,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                entry.scripture,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
                if (visibleEntries.isEmpty()) {
                    item { Text("لا توجد نتائج مطابقة.", modifier = Modifier.padding(16.dp)) }
                }
            }
        } else {
            val entry = selectedEntry!!
            FavoriteToggle("study:" + entry.id, entry.title)
            Text(
                entry.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
            )
            Text(
                entry.subtitle,
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleMedium
            )
            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            ) {
                Text(
                    entry.body,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(16.dp)
                )
            }
            Text(
                "مواضع كتابية للدراسة",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            Text(entry.scripture)
            Text(
                "المصدر والمراجعة",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            Text(entry.sourceLabel)
            TextButton(onClick = {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(entry.sourceUrl)))
            }) {
                Text("فتح المصدر الكنسي")
            }
            Text(
                "مادة تعليمية تمهيدية. يجب الرجوع إلى الكتاب المقدس والنصوص الكنسية والمراجع المتخصصة قبل اعتماد التفاصيل في إصدار موسوعي نهائي.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }
}
}{entry.id}", entry.title)
            Text(
                entry.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
            )
            Text(
                entry.subtitle,
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleMedium
            )
            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            ) {
                Text(
                    entry.body,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(16.dp)
                )
            }
            Text(
                "مواضع كتابية للدراسة",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            Text(entry.scripture)
            Text(
                "المصدر والمراجعة",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            Text(entry.sourceLabel)
            TextButton(onClick = {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(entry.sourceUrl)))
            }) {
                Text("فتح المصدر الكنسي")
            }
            Text(
                "مادة تعليمية تمهيدية. يجب الرجوع إلى الكتاب المقدس والنصوص الكنسية والمراجع المتخصصة قبل اعتماد التفاصيل في إصدار موسوعي نهائي.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }
}

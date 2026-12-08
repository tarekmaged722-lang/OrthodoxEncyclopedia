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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class FaqEntry(
    val id: String,
    val category: String,
    val question: String,
    val answer: String,
    val references: String
)

private object FaqCatalog {
    val entries = listOf(
        FaqEntry("trinity", "العقيدة", "هل تؤمن الكنيسة بثلاثة آلهة؟",
            "لا. تؤمن الكنيسة بإله واحد في ثلاثة أقانيم: الآب والابن والروح القدس، دون انقسام في الجوهر أو اختلاط في الأقانيم. هذا شرح تمهيدي، ويُستكمل بدراسة قانون الإيمان والتعليم الكنسي.",
            "متى 28:19؛ 2 كورنثوس 13:14"),
        FaqEntry("incarnation", "العقيدة", "ماذا يعني التجسد؟",
            "يعني أن كلمة الله صار إنسانًا حقيقيًا من أجل خلاصنا، مع بقاء لاهوته. وتؤكد الكنيسة وحدة شخص السيد المسيح، الإله المتأنس.",
            "يوحنا 1:1–14؛ فيلبي 2:5–11"),
        FaqEntry("bible-canon", "الكتاب المقدس", "لماذا توجد اختلافات في عدد الأسفار بين التقاليد المسيحية؟",
            "تختلف قوائم الأسفار بين بعض التقاليد الكنسية بسبب تاريخ تكوّن القانون الكتابي واعتماد مجموعات مختلفة من الأسفار القانونية الثانية. لذلك ينبغي عرض قائمة الأسفار بحسب التقليد الكنسي المحدد، وعدم افتراض أن كل الطبعات متطابقة.",
            "للدراسة: مقدمات أسفار الكتاب المقدس وقوائم القانون في المصادر الكنسية"),
        FaqEntry("translation", "الكتاب المقدس", "هل يمكن إضافة نص الكتاب المقدس كاملًا إلى التطبيق؟",
            "نعم من الناحية التقنية، بشرط اختيار ترجمة عربية تسمح رخصتها بالاستخدام والتوزيع داخل التطبيق، مع حفظ بيانات حقوق النشر ونسبة الترجمة إلى أصحابها. لا ينبغي نسخ ترجمة محمية دون إذن.",
            "يُراجع بيان الحقوق والترخيص الخاص بالترجمة المختارة"),
        FaqEntry("baptism", "الطقوس والعبادة", "ما المقصود بسر المعمودية؟",
            "المعمودية سر الدخول إلى حياة المسيح والكنيسة، وترتبط في التعليم المسيحي بالولادة الجديدة من الماء والروح. تُراجع تفاصيل الممارسة والصلوات في الكتب الطقسية المعتمدة.",
            "متى 28:19؛ يوحنا 3:5؛ رومية 6:3–4"),
        FaqEntry("fast", "الطقوس والعبادة", "هل مواعيد الأصوام ثابتة كل عام؟",
            "توجد أصوام ذات مواعيد مرتبطة بالتقويم الكنسي، وقد تختلف مقابلاتها بالتقويم الميلادي من سنة إلى أخرى. كما أن التدبير الرعوي ودرجات الصوم قد تختلف بحسب الحالة؛ يُرجع إلى التقويم القبطي السنوي وإرشاد الأب الكاهن.",
            "متى 6:16–18؛ أعمال 13:2–3"),
        FaqEntry("mark", "التاريخ الكنسي", "ما علاقة القديس مرقس بالكنيسة في مصر؟",
            "يربط التقليد القبطي بداية الكرازة المسيحية في الإسكندرية بالقديس مرقس الرسول، وتكرمه الكنيسة باعتباره كاروز الديار المصرية وصاحب الكرسي الرسولي بالإسكندرية.",
            "أعمال الرسل 15:36–41؛ كولوسي 4:10؛ المصادر التاريخية الكنسية"),
        FaqEntry("chalcedon", "التاريخ الكنسي", "لماذا يُذكر مجمع خلقيدونية في تاريخ الكنيسة القبطية؟",
            "لأنه مثّل نقطة تحول في الخلافات الكريستولوجية في القرن الخامس، ولم تقبل كنيسة الإسكندرية الصياغة الخلقيدونية. يتطلب الموضوع دراسة نصوص المجمع ومصطلحاته وسياقه التاريخي، مع تجنب التبسيط أو إسقاط المصطلحات الحديثة عليه.",
            "451م؛ تُراجع أعمال المجمع والمراجع التاريخية المتخصصة"),
        FaqEntry("saints", "القديسون", "لماذا تكرم الكنيسة القديسين؟",
            "تكرم الكنيسة القديسين كشهود للإيمان ونماذج للحياة في المسيح، وتطلب صلواتهم بحسب تقليدها، ولا تعتبر التكريم عبادة تُقدم إلا لله. ينبغي التمييز بين العبادة والتكريم في شرح المصطلحات.",
            "عبرانيين 12:1؛ رؤيا 5:8"),
        FaqEntry("icons", "القديسون", "ما معنى إكرام الأيقونات؟",
            "في التعليم الأرثوذكسي، يرتبط إكرام الأيقونة بالشخص المرسوم لا بالمادة المصنوعة منها، ويُفهم في ضوء إيمان التجسد. وتُدرس ضوابط الأيقونة وتاريخها من مصادر المجامع والتعليم الكنسي.",
            "يوحنا 1:14؛ قرارات مجمع نيقية الثاني 787م"),
        FaqEntry("prayer", "الحياة الروحية", "كيف أبدأ قراءة الكتاب المقدس يوميًا؟",
            "ابدأ بوقت قصير ومنتظم، واقرأ مقطعًا في سياقه، ثم دوّن ما فهمته وسؤالًا تريد دراسته. يمكن البدء بأحد الأناجيل، مع الصلاة وطلب الإرشاد الكنسي عند وجود أسئلة صعبة.",
            "مزمور 1:2؛ أعمال 17:11"),
        FaqEntry("sources", "استخدام الموسوعة", "هل كل المقالات نهائية ومعتمدة؟",
            "لا. بعض المواد في هذه النسخة تمهيدية وتحتاج إلى مراجعة وتوثيق متخصص. ستُعرض حالة المادة ومصادرها بوضوح، ولا ينبغي التعامل مع الملخصات على أنها فتوى كنسية أو بديل عن الكتاب المقدس والمراجع المعتمدة."
            ,"سياسة تحرير الموسوعة ومراجعة المصادر")
    )
    val categories = listOf("الكل", "العقيدة", "الكتاب المقدس", "الطقوس والعبادة", "التاريخ الكنسي", "القديسون", "الحياة الروحية", "استخدام الموسوعة")
}

@Composable
fun FaqLibraryScreen(onBack: () -> Unit, modifier: Modifier = Modifier) {
    var search by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("الكل") }
    var selected by remember { mutableStateOf<FaqEntry?>(null) }
    val visible = FaqCatalog.entries.filter { entry ->
        (category == "الكل" || entry.category == category) &&
            (entry.question.contains(search, true) || entry.answer.contains(search, true) ||
                entry.category.contains(search, true) || entry.references.contains(search, true))
    }
    Column(modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        TextButton(onClick = { if (selected != null) selected = null else onBack() }) {
            Text(if (selected == null) "رجوع إلى الرئيسية" else "رجوع إلى الأسئلة")
        }
        if (selected == null) {
            Text("الأسئلة الشائعة", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("إجابات مختصرة للتوجيه الأولي، مع إحالات تساعدك على متابعة الدراسة.", color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(vertical = 8.dp))
            OutlinedTextField(search, { search = it }, Modifier.fillMaxWidth(), label = { Text("ابحث عن سؤال أو موضوع") }, singleLine = true)
            androidx.compose.foundation.lazy.LazyRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                contentPadding = PaddingValues(vertical = 10.dp)
            ) {
                items(FaqCatalog.categories) { item ->
                    androidx.compose.material3.FilterChip(
                        selected = category == item,
                        onClick = { category = item },
                        label = { Text(item) }
                    )
                }
            }
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(bottom = 20.dp)) {
                items(visible, key = { it.id }) { entry ->
                    Card(onClick = { selected = entry }, modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(entry.category, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
                            Text(entry.question, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(entry.answer, style = MaterialTheme.typography.bodySmall, maxLines = 3, modifier = Modifier.padding(top = 4.dp))
                        }
                    }
                }
                if (visible.isEmpty()) item { Text("لا توجد أسئلة مطابقة.", modifier = Modifier.padding(16.dp)) }
            }
        } else {
            val entry = selected!!
            FavoriteToggle("faq:" + entry.id, entry.question)
            Text(entry.category, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(top = 8.dp))
            Text(entry.question, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 4.dp))
            Card(Modifier.fillMaxWidth().padding(top = 12.dp)) {
                Text(entry.answer, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(16.dp))
            }
            Text("مراجع ومواضع للدراسة", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
            Text(entry.references)
            Text("تنبيه: هذه إجابة تمهيدية. المسائل العقائدية والتاريخية المتخصصة تحتاج إلى الرجوع للمصادر الأصلية والمراجع الكنسية ومراجعة محرر متخصص.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 16.dp))
        }
    }
}
}{entry.id}", entry.question)
            Text(entry.category, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(top = 8.dp))
            Text(entry.question, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 4.dp))
            Card(Modifier.fillMaxWidth().padding(top = 12.dp)) {
                Text(entry.answer, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(16.dp))
            }
            Text("مراجع ومواضع للدراسة", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
            Text(entry.references)
            Text("تنبيه: هذه إجابة تمهيدية. المسائل العقائدية والتاريخية المتخصصة تحتاج إلى الرجوع للمصادر الأصلية والمراجع الكنسية ومراجعة محرر متخصص.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 16.dp))
        }
    }
}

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

private data class InterpretationEntry(
    val id: String,
    val passage: String,
    val title: String,
    val context: String,
    val reflection: String,
    val questions: String
)

private object InterpretationCatalog {
    val entries = listOf(
        InterpretationEntry("gen-1", "التكوين 1:1–5", "الله الخالق والنور",
            "يفتتح سفر التكوين بإعلان الله خالق السماء والأرض. ويعرض النص بدء الخليقة وانتقال المشهد من الظلمة إلى النور بأمر الله.",
            "يدعو النص القارئ إلى رؤية العالم عطية من الله، وإلى إدراك أن النور والحياة مرتبطان بكلمة الخالق. ينبغي قراءة بقية رواية الخلق في سياقها الأدبي والكتابي.",
            "كيف يقدم النص الله؟ وما دلالة تكرار عبارة «وقال الله»؟"),
        InterpretationEntry("ps-22", "مزمور 22 (23 في بعض أنظمة الترقيم)", "الرب راعيّ",
            "مزمور رعوي يصور علاقة الثقة بين الله والإنسان بلغة الراعي والطريق والمائدة.",
            "تتأمل الكنيسة في عناية الله وقيادته وسط الراحة والضيقة. يختلف ترقيم المزامير بين النص العبري والسبعينية وبعض الطبعات العربية، لذلك أُشير إلى اختلاف الترقيم.",
            "ما الصور التي يستخدمها المزمور لوصف عناية الله؟"),
        InterpretationEntry("isa-7", "إشعياء 7:14", "علامة عمانوئيل",
            "تأتي النبوة ضمن سياق تاريخي يتعلق بآحاز وأحداث مملكة يهوذا، ثم تقرأها التقاليد المسيحية أيضًا في ضوء بشارة التجسد.",
            "تتطلب قراءة النبوة الجمع بين سياقها التاريخي الأول وقراءتها المسيانية في العهد الجديد، دون عزلها عن الإصحاح.",
            "ما سياق العلامة في إشعياء 7؟ وكيف يستشهد بها متى 1:23؟"),
        InterpretationEntry("matt-5", "متى 5:1–12", "تطويبات الملكوت",
            "تفتتح التطويبات عظة الجبل وتصف سمات الحياة التي يعلنها يسوع لتلاميذه.",
            "لا تقدم التطويبات قائمة فضائل شكلية، بل ترسم اتجاه القلب والحياة في ملكوت الله: الاتضاع والرحمة ونقاوة القلب وصنع السلام والثبات في البر.",
            "أي تطويبة تحتاج أن تتحول إلى ممارسة ملموسة في حياتك؟"),
        InterpretationEntry("john-1", "يوحنا 1:1–18", "الكلمة صار جسدًا",
            "تقدم مقدمة إنجيل يوحنا هوية الكلمة وعلاقته بالله والخليقة، ثم تعلن التجسد وحلول النعمة والحق.",
            "اقرأ المقطع كوحدة مترابطة: الكلمة، الحياة، النور، الشهادة، ثم التجسد. وهو نص محوري في دراسة إيمان الكنيسة بشخص المسيح.",
            "ما الألقاب والصور التي يستخدمها يوحنا للكلمة؟"),
        InterpretationEntry("luke-15", "لوقا 15:11–32", "الابن الضال",
            "يروي المسيح مثل الابنين والأب في سياق حديثه عن الفرح برجوع الخاطئ.",
            "يكشف المثل رحمة الأب، وحرية الابن ومسؤوليته، كما يكشف خطر البر الذاتي في موقف الابن الأكبر. لا تختزل القصة في شخصية واحدة.",
            "كيف يختلف موقف الابن الأصغر عن الأكبر؟ وما استجابة الأب لكل منهما؟"),
        InterpretationEntry("rom-8", "رومية 8:18–39", "محبة الله والرجاء",
            "يتناول بولس الرسول الرجاء وسط الألم، وعمل الروح، وثبات محبة الله في المسيح.",
            "يربط النص بين آلام الحاضر ومجد الله الآتي، ولا ينكر الألم بل يضعه في أفق الرجاء والشركة مع الله.",
            "ما العلاقة بين عمل الروح والرجاء؟ وما الذي لا يستطيع أن يفصلنا عن محبة المسيح؟"),
        InterpretationEntry("1cor-13", "1 كورنثوس 13", "المحبة طريق أفضل",
            "يضع الرسول بولس المحبة في مركز حياة الجماعة، في سياق الحديث عن المواهب وخدمة الكنيسة.",
            "المحبة ليست مجرد شعور؛ يصفها النص بأفعال وصبر واتضاع وحق. اقرأ الإصحاح مع الإصحاحين 12 و14 لفهم سياقه.",
            "ما الصفات العملية للمحبة في النص؟ وكيف ترتبط ببناء الجماعة؟"),
        InterpretationEntry("rev-21", "رؤيا 21:1–7", "سماء جديدة وأرض جديدة",
            "يصور سفر الرؤيا اكتمال رجاء الله وسكنه مع شعبه وزوال الموت والحزن.",
            "تقدم الرؤيا لغة رمزية ورجاءً أخرويًا؛ لذلك تُقرأ في سياق السفر كله، مع الانتباه إلى الصور والرموز وعدم تحويلها إلى تنبؤات زمنية مباشرة.",
            "ما الوعود التي يعلنها النص؟ وكيف تؤثر في رجاء المؤمن اليوم؟")
    )
}

@Composable
fun InterpretationLibraryScreen(onBack: () -> Unit, modifier: Modifier = Modifier) {
    var search by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<InterpretationEntry?>(null) }
    val visible = InterpretationCatalog.entries.filter {
        it.passage.contains(search, true) || it.title.contains(search, true) ||
            it.context.contains(search, true) || it.reflection.contains(search, true)
    }
    Column(modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        TextButton(onClick = { if (selected != null) selected = null else onBack() }) {
            Text(if (selected == null) "رجوع إلى الرئيسية" else "رجوع إلى الموضوعات")
        }
        if (selected == null) {
            Text("التفسير والتأملات", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("دراسات تمهيدية في مقاطع كتابية، مع مراعاة السياق والأسئلة التأملية.", color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(vertical = 8.dp))
            OutlinedTextField(search, { search = it }, Modifier.fillMaxWidth(), label = { Text("ابحث باسم المقطع أو الموضوع") }, singleLine = true)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(vertical = 12.dp)) {
                items(visible, key = { it.id }) { entry ->
                    Card(onClick = { selected = entry }, modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(entry.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(entry.passage, color = MaterialTheme.colorScheme.primary)
                            Text(entry.context, style = MaterialTheme.typography.bodySmall, maxLines = 2)
                        }
                    }
                }
                if (visible.isEmpty()) item { Text("لا توجد نتائج مطابقة.", modifier = Modifier.padding(16.dp)) }
            }
        } else {
            val entry = selected!!
            FavoriteToggle("interpretation:" + entry.id, entry.title)
            Text(entry.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
            Text(entry.passage, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.titleMedium)
            Text("السياق الكتابي", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
            Text(entry.context, style = MaterialTheme.typography.bodyLarge)
            Text("قراءة وتأمل", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
            Text(entry.reflection, style = MaterialTheme.typography.bodyLarge)
            Text("أسئلة للدراسة", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
            Text(entry.questions, style = MaterialTheme.typography.bodyLarge)
            Text("هذه ملاحظات دراسية تمهيدية وليست تفسيرًا آبائيًا موثقًا أو بديلًا عن النص الكتابي. ستُضاف إحالات تفصيلية إلى التفاسير والمراجع الكنسية عند توثيقها.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 16.dp))
        }
    }
}
}{entry.id}", entry.title)
            Text(entry.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
            Text(entry.passage, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.titleMedium)
            Text("السياق الكتابي", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
            Text(entry.context, style = MaterialTheme.typography.bodyLarge)
            Text("قراءة وتأمل", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
            Text(entry.reflection, style = MaterialTheme.typography.bodyLarge)
            Text("أسئلة للدراسة", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
            Text(entry.questions, style = MaterialTheme.typography.bodyLarge)
            Text("هذه ملاحظات دراسية تمهيدية وليست تفسيرًا آبائيًا موثقًا أو بديلًا عن النص الكتابي. ستُضاف إحالات تفصيلية إلى التفاسير والمراجع الكنسية عند توثيقها.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 16.dp))
        }
    }
}

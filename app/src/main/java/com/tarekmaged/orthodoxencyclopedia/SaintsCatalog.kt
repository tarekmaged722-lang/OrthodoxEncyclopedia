package com.tarekmaged.orthodoxencyclopedia

data class SaintProfile(
    val id: String,
    val name: String,
    val title: String,
    val period: String,
    val category: String,
    val biography: String,
    val sourceLabel: String,
    val sourceUrl: String
)

/**
 * Starter biographies summarized from the official Coptic Orthodox Church website.
 * Expand only after checking ecclesiastical and historical sources for each entry.
 */
object SaintsCatalog {
    val saints: List<SaintProfile> = listOf(
        SaintProfile(
            id = "mark-evangelist",
            name = "القديس مرقس الرسول",
            title = "كاروز الديار المصرية",
            period = "القرن الأول الميلادي",
            category = "رسول ومبشر",
            biography = "تنسب الكنيسة القبطية الأرثوذكسية تأسيس كنيستها إلى كرازة القديس مرقس في مصر نحو سنة 48م. وتذكر سيرته الكنسية أنه استشهد في مصر سنة 68م، ويُكرَّم بوصفه الإنجيلي وكاروز الديار المصرية.",
            sourceLabel = "الكنيسة القبطية الأرثوذكسية — التعريف بالكنيسة",
            sourceUrl = "https://copticorthodox.church/en/coptic-church/what-is-coc/"
        ),
        SaintProfile(
            id = "anthony-great",
            name = "القديس أنطونيوس الكبير",
            title = "أب الرهبنة",
            period = "251–356م",
            category = "أب من آباء البرية",
            biography = "يُعد القديس أنطونيوس من أبرز آباء الرهبنة القبطية. وتعرض صفحة تاريخ الكنيسة القبطية انتقاله إلى حياة النسك في برية مصر، ثم خروجه من العزلة لإرشاد جماعة من التلاميذ والرهبان.",
            sourceLabel = "الكنيسة القبطية الأرثوذكسية — تاريخ الكنيسة",
            sourceUrl = "https://copticorthodox.church/en/coptic-church/coptic-history/"
        ),
        SaintProfile(
            id = "paul-hermit",
            name = "القديس بولا أول السواح",
            title = "أول المتوحدين في مصر",
            period = "نحو 234–341م",
            category = "ناسك",
            biography = "تذكر صفحة تاريخ الكنيسة القبطية أن القديس بولا اتجه إلى حياة الوحدة في البرية، وتصفه بأنه من أوائل نساك مصر الذين عاشوا حياة العزلة والصلاة.",
            sourceLabel = "الكنيسة القبطية الأرثوذكسية — تاريخ الكنيسة",
            sourceUrl = "https://copticorthodox.church/en/coptic-church/coptic-history/"
        ),
        SaintProfile(
            id = "pachomius",
            name = "القديس باخوميوس",
            title = "أبو الشركة الرهبانية",
            period = "292–348م",
            category = "مؤسس رهبنة الشركة",
            biography = "يرتبط اسم القديس باخوميوس بتأسيس نظام الحياة الرهبانية المشتركة في مصر. وتشير صفحة تاريخ الكنيسة القبطية إلى تأسيسه جماعة رهبانية في تابنسين بالصعيد في أوائل القرن الرابع.",
            sourceLabel = "الكنيسة القبطية الأرثوذكسية — تاريخ الكنيسة",
            sourceUrl = "https://copticorthodox.church/en/coptic-church/coptic-history/"
        ),
        SaintProfile(
            id = "athanasius-apostolic",
            name = "القديس أثناسيوس الرسولي",
            title = "حامي الإيمان",
            period = "القرن الرابع الميلادي",
            category = "بابا وبطريرك",
            biography = "كان القديس أثناسيوس البابا العشرين للإسكندرية، واشتهر بدفاعه عن ألوهية السيد المسيح والإيمان النيقاوي. وتبرز سيرته دوره في مقاومة التعليم الآريوسي وخدمة الكنيسة في القرن الرابع.",
            sourceLabel = "الكنيسة القبطية الأرثوذكسية — التعريف بالكنيسة",
            sourceUrl = "https://copticorthodox.church/en/coptic-church/what-is-coc/"
        )
    )

    fun search(query: String): List<SaintProfile> {
        val term = query.trim()
        if (term.isEmpty()) return saints
        return saints.filter {
            it.name.contains(term, ignoreCase = true) ||
                it.title.contains(term, ignoreCase = true) ||
                it.category.contains(term, ignoreCase = true) ||
                it.biography.contains(term, ignoreCase = true)
        }
    }
}

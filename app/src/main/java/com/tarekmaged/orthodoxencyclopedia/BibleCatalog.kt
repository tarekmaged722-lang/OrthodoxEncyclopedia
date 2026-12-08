package com.tarekmaged.orthodoxencyclopedia

/**
 * Canonical catalogue metadata only. Scripture text is intentionally not bundled here:
 * a licensed Arabic translation must be selected and attributed before importing verses.
 */
enum class BibleTestament(val displayName: String) {
    OLD("العهد القديم"),
    NEW("العهد الجديد"),
    DEUTEROCANONICAL("الأسفار القانونية الثانية")
}

data class BibleBook(
    val id: String,
    val name: String,
    val testament: BibleTestament,
    val chapterCount: Int,
    val sortOrder: Int
)

object BibleCatalog {
    val books: List<BibleBook> = listOf(
        BibleBook("genesis", "التكوين", BibleTestament.OLD, 50, 1),
        BibleBook("exodus", "الخروج", BibleTestament.OLD, 40, 2),
        BibleBook("leviticus", "اللاويين", BibleTestament.OLD, 27, 3),
        BibleBook("numbers", "العدد", BibleTestament.OLD, 36, 4),
        BibleBook("deuteronomy", "التثنية", BibleTestament.OLD, 34, 5),
        BibleBook("joshua", "يشوع", BibleTestament.OLD, 24, 6),
        BibleBook("judges", "القضاة", BibleTestament.OLD, 21, 7),
        BibleBook("ruth", "راعوث", BibleTestament.OLD, 4, 8),
        BibleBook("1-samuel", "صموئيل الأول", BibleTestament.OLD, 31, 9),
        BibleBook("2-samuel", "صموئيل الثاني", BibleTestament.OLD, 24, 10),
        BibleBook("1-kings", "الملوك الأول", BibleTestament.OLD, 22, 11),
        BibleBook("2-kings", "الملوك الثاني", BibleTestament.OLD, 25, 12),
        BibleBook("1-chronicles", "أخبار الأيام الأول", BibleTestament.OLD, 29, 13),
        BibleBook("2-chronicles", "أخبار الأيام الثاني", BibleTestament.OLD, 36, 14),
        BibleBook("ezra", "عزرا", BibleTestament.OLD, 10, 15),
        BibleBook("nehemiah", "نحميا", BibleTestament.OLD, 13, 16),
        BibleBook("esther", "أستير", BibleTestament.OLD, 10, 17),
        BibleBook("job", "أيوب", BibleTestament.OLD, 42, 18),
        BibleBook("psalms", "المزامير", BibleTestament.OLD, 150, 19),
        BibleBook("proverbs", "الأمثال", BibleTestament.OLD, 31, 20),
        BibleBook("ecclesiastes", "الجامعة", BibleTestament.OLD, 12, 21),
        BibleBook("song-of-solomon", "نشيد الأنشاد", BibleTestament.OLD, 8, 22),
        BibleBook("isaiah", "إشعياء", BibleTestament.OLD, 66, 23),
        BibleBook("jeremiah", "إرميا", BibleTestament.OLD, 52, 24),
        BibleBook("lamentations", "مراثي إرميا", BibleTestament.OLD, 5, 25),
        BibleBook("ezekiel", "حزقيال", BibleTestament.OLD, 48, 26),
        BibleBook("daniel", "دانيال", BibleTestament.OLD, 12, 27),
        BibleBook("hosea", "هوشع", BibleTestament.OLD, 14, 28),
        BibleBook("joel", "يوئيل", BibleTestament.OLD, 3, 29),
        BibleBook("amos", "عاموس", BibleTestament.OLD, 9, 30),
        BibleBook("obadiah", "عوبديا", BibleTestament.OLD, 1, 31),
        BibleBook("jonah", "يونان", BibleTestament.OLD, 4, 32),
        BibleBook("micah", "ميخا", BibleTestament.OLD, 7, 33),
        BibleBook("nahum", "ناحوم", BibleTestament.OLD, 3, 34),
        BibleBook("habakkuk", "حبقوق", BibleTestament.OLD, 3, 35),
        BibleBook("zephaniah", "صفنيا", BibleTestament.OLD, 3, 36),
        BibleBook("haggai", "حجي", BibleTestament.OLD, 2, 37),
        BibleBook("zechariah", "زكريا", BibleTestament.OLD, 14, 38),
        BibleBook("malachi", "ملاخي", BibleTestament.OLD, 4, 39),

        BibleBook("matthew", "متى", BibleTestament.NEW, 28, 40),
        BibleBook("mark", "مرقس", BibleTestament.NEW, 16, 41),
        BibleBook("luke", "لوقا", BibleTestament.NEW, 24, 42),
        BibleBook("john", "يوحنا", BibleTestament.NEW, 21, 43),
        BibleBook("acts", "أعمال الرسل", BibleTestament.NEW, 28, 44),
        BibleBook("romans", "رومية", BibleTestament.NEW, 16, 45),
        BibleBook("1-corinthians", "كورنثوس الأولى", BibleTestament.NEW, 16, 46),
        BibleBook("2-corinthians", "كورنثوس الثانية", BibleTestament.NEW, 13, 47),
        BibleBook("galatians", "غلاطية", BibleTestament.NEW, 6, 48),
        BibleBook("ephesians", "أفسس", BibleTestament.NEW, 6, 49),
        BibleBook("philippians", "فيلبي", BibleTestament.NEW, 4, 50),
        BibleBook("colossians", "كولوسي", BibleTestament.NEW, 4, 51),
        BibleBook("1-thessalonians", "تسالونيكي الأولى", BibleTestament.NEW, 5, 52),
        BibleBook("2-thessalonians", "تسالونيكي الثانية", BibleTestament.NEW, 3, 53),
        BibleBook("1-timothy", "تيموثاوس الأولى", BibleTestament.NEW, 6, 54),
        BibleBook("2-timothy", "تيموثاوس الثانية", BibleTestament.NEW, 4, 55),
        BibleBook("titus", "تيطس", BibleTestament.NEW, 3, 56),
        BibleBook("philemon", "فليمون", BibleTestament.NEW, 1, 57),
        BibleBook("hebrews", "العبرانيين", BibleTestament.NEW, 13, 58),
        BibleBook("james", "يعقوب", BibleTestament.NEW, 5, 59),
        BibleBook("1-peter", "بطرس الأولى", BibleTestament.NEW, 5, 60),
        BibleBook("2-peter", "بطرس الثانية", BibleTestament.NEW, 3, 61),
        BibleBook("1-john", "يوحنا الأولى", BibleTestament.NEW, 5, 62),
        BibleBook("2-john", "يوحنا الثانية", BibleTestament.NEW, 1, 63),
        BibleBook("3-john", "يوحنا الثالثة", BibleTestament.NEW, 1, 64),
        BibleBook("jude", "يهوذا", BibleTestament.NEW, 1, 65),
        BibleBook("revelation", "الرؤيا", BibleTestament.NEW, 22, 66),

        BibleBook("tobit", "طوبيا", BibleTestament.DEUTEROCANONICAL, 14, 67),
        BibleBook("judith", "يهوديت", BibleTestament.DEUTEROCANONICAL, 16, 68),
        BibleBook("wisdom", "حكمة سليمان", BibleTestament.DEUTEROCANONICAL, 19, 69),
        BibleBook("sirach", "يشوع بن سيراخ", BibleTestament.DEUTEROCANONICAL, 51, 70),
        BibleBook("baruch", "باروخ", BibleTestament.DEUTEROCANONICAL, 6, 71),
        BibleBook("1-maccabees", "المكابيين الأول", BibleTestament.DEUTEROCANONICAL, 16, 72),
        BibleBook("2-maccabees", "المكابيين الثاني", BibleTestament.DEUTEROCANONICAL, 15, 73),
        BibleBook("3-maccabees", "المكابيين الثالث", BibleTestament.DEUTEROCANONICAL, 7, 74),
        BibleBook("psalm-151", "المزمور 151", BibleTestament.DEUTEROCANONICAL, 1, 75)
    )

    fun booksFor(testament: BibleTestament): List<BibleBook> =
        books.filter { it.testament == testament }.sortedBy { it.sortOrder }

    fun search(query: String): List<BibleBook> {
        val normalized = query.trim()
        if (normalized.isEmpty()) return books
        return books.filter { it.name.contains(normalized, ignoreCase = true) || it.id.contains(normalized, ignoreCase = true) }
    }
}

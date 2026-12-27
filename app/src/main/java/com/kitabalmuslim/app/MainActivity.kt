package com.kitabal.muslim.app

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val green = Color.rgb(12, 75, 57)
    private val darkGreen = Color.rgb(7, 48, 37)
    private val gold = Color.rgb(205, 169, 93)
    private val backgroundColor = Color.rgb(245, 247, 243)
    private val textColor = Color.rgb(43, 53, 47)

    private var selectedTab = "الرئيسية"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = darkGreen
        window.navigationBarColor = darkGreen

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(backgroundColor)
        }

        // الشريط العلوي
        root.addView(createHeader())

        // المحتوى القابل للتمرير
        val scroll = ScrollView(this).apply {
            isFillViewport = true
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(15), dp(12), dp(15), dp(20))
        }

        // عنوان القصص
        content.addView(title("مساحات الخير"))

        // القصص
        content.addView(createStories())

        content.addView(space(20))

        // عنوان المنشورات
        content.addView(
            title("آخر المنشورات")
        )

        content.addView(space(12))

        // المنشورات التجريبية
        addPost(
            content,
            "أهل القرآن",
            "📖",
            "قال رسول الله ﷺ: خيركم من تعلم القرآن وعلمه.",
            "من أجمل الأعمال أن نتعلم كتاب الله ونعلمه لغيرنا.",
            "حديث نبوي"
        )

        addPost(
            content,
            "زاد المسلم",
            "🌙",
            "لا تنسَ أذكار الصباح والمساء.",
            "اجعل لسانك رطبًا بذكر الله، ففي الذكر طمأنينة للقلب.",
            "الأذكار"
        )

        addPost(
            content,
            "طريق العلم",
            "📚",
            "طلب العلم طريق إلى الخير.",
            "خصص وقتًا كل يوم لتعلم شيء نافع في دينك.",
            "طلب العلم"
        )

        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        // شريط التنقل السفلي
        root.addView(createBottomBar())

        setContentView(root)
    }

    // الشريط العلوي
    private fun createHeader(): View {

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(18), dp(13), dp(18), dp(13))
            setBackgroundColor(darkGreen)
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        val logo = TextView(this).apply {
            text = "📖"
            textSize = 27f
        }

        header.addView(
            logo,
            LinearLayout.LayoutParams(dp(45), dp(45))
        )

        val name = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
        }

        name.addView(
            text("كتاب المسلم", 21, Color.WHITE, true)
        )

        name.addView(
            text("مجتمع يجمعنا على الخير", 11, gold)
        )

        header.addView(
            name,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        val notification = button("♧", 25, gold)

        notification.setOnClickListener {
            toast("الإشعارات ستُفعّل لاحقًا")
        }

        header.addView(notification)

        return header
    }

    // القصص
    private fun createStories(): View {

        val horizontal = HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
        }

        val stories = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(0, dp(10), 0, dp(10))
        }

        val items = listOf(
            "أذكار",
            "قرآن",
            "حديث",
            "دعاء",
            "علم",
            "سيرة",
            "فقه"
        )

        val icons = listOf(
            "🌙",
            "📖",
            "📚",
            "🤲",
            "🎓",
            "🕌",
            "⭐"
        )

        for (i in items.indices) {

            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(7), dp(5), dp(7), dp(5))
            }

            val circle = TextView(this).apply {
                text = icons[i]
                textSize = 29f
                gravity = Gravity.CENTER
                background = rounded(
                    Color.WHITE,
                    100,
                    gold
                )
            }

            item.addView(
                circle,
                LinearLayout.LayoutParams(dp(65), dp(65))
            )

            item.addView(space(6))

            item.addView(
                text(items[i], 12, textColor, true)
            )

            item.setOnClickListener {
                toast("قسم ${items[i]} قيد التجهيز")
            }

            stories.addView(
                item,
                LinearLayout.LayoutParams(
                    dp(83),
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
            )
        }

        horizontal.addView(stories)

        return horizontal
    }

    // إضافة منشور
    private fun addPost(
        parent: LinearLayout,
        username: String,
        icon: String,
        heading: String,
        description: String,
        category: String
    ) {

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(15), dp(15), dp(15), dp(15))
            background = rounded(Color.WHITE, 22)
            elevation = dp(3).toFloat()
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        // معلومات صاحب المنشور
        val userRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val avatar = TextView(this).apply {
            text = icon
            textSize = 23f
            gravity = Gravity.CENTER
            background = rounded(
                Color.rgb(231, 240, 231),
                100
            )
        }

        userRow.addView(
            avatar,
            LinearLayout.LayoutParams(dp(48), dp(48))
        )

        val userInfo = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(10), 0, 0, 0)
        }

        userInfo.addView(
            text(username, 15, green, true)
        )

        userInfo.addView(
            text("محتوى إسلامي", 11, Color.GRAY)
        )

        userRow.addView(
            userInfo,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        val follow = TextView(this).apply {
            text = "+ متابعة"
            textSize = 12f
            setTextColor(green)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setPadding(dp(12), dp(8), dp(12), dp(8))
            background = rounded(
                Color.rgb(232, 241, 233),
                18
            )
        }

        var following = false

        follow.setOnClickListener {
            following = !following

            follow.text = if (following) {
                "✓ تتابعه"
            } else {
                "+ متابعة"
            }

            toast(
                if (following) "تمت المتابعة تجريبيًا"
                else "تم إلغاء المتابعة"
            )
        }

        userRow.addView(follow)

        card.addView(userRow)

        card.addView(space(15))

        // عنوان المنشور
        card.addView(
            text(heading, 19, green, true)
        )

        card.addView(space(10))

        // مساحة عرض المنشور
        val postBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(18), dp(25), dp(18), dp(25))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.rgb(231, 241, 232),
                    Color.rgb(248, 245, 232)
                )
            ).apply {
                cornerRadius = dp(18).toFloat()
            }
        }

        postBox.addView(
            text(icon, 48, green)
        )

        postBox.addView(space(12))

        postBox.addView(
            text(heading, 19, green, true)
        )

        postBox.addView(space(8))

        postBox.addView(
            text(description, 15, textColor)
        )

        card.addView(
            postBox,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(190)
            )
        )

        card.addView(space(10))

        // التصنيف
        card.addView(
            text("#$category", 12, green, true)
        )

        card.addView(space(13))

        val divider = View(this).apply {
            setBackgroundColor(Color.rgb(235, 235, 235))
        }

        card.addView(
            divider,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(1)
            )
        )

        card.addView(space(10))

        // أزرار التفاعل
        val actions = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        val like = actionButton("♡ إعجاب")
        val comment = actionButton("💬 تعليق")
        val share = actionButton("↗ مشاركة")

        var liked = false

        like.setOnClickListener {
            liked = !liked

            like.text = if (liked) {
                "♥ أعجبني"
            } else {
                "♡ إعجاب"
            }

            like.setTextColor(
                if (liked) Color.RED else green
            )
        }

        comment.setOnClickListener {
            showCommentDialog(username)
        }

        share.setOnClickListener {
            sharePost(heading, description)
        }

        actions.addView(
            like,
            LinearLayout.LayoutParams(0, dp(45), 1f)
        )

        actions.addView(
            comment,
            LinearLayout.LayoutParams(0, dp(45), 1f)
        )

        actions.addView(
            share,
            LinearLayout.LayoutParams(0, dp(45), 1f)
        )

        card.addView(actions)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        params.bottomMargin = dp(18)

        parent.addView(card, params)
    }

    // نافذة التعليقات
    private fun showCommentDialog(username: String) {

        val input = EditText(this).apply {
            hint = "اكتب تعليقًا نافعًا..."
            textSize = 15f
            gravity = Gravity.RIGHT
            setPadding(dp(12), dp(12), dp(12), dp(12))
        }

        AlertDialog.Builder(this)
            .setTitle("التعليق على منشور $username")
            .setView(input)
            .setPositiveButton("نشر") { _, _ ->

                if (input.text.toString().trim().isNotEmpty()) {
                    toast("تم تسجيل تعليقك تجريبيًا")
                } else {
                    toast("اكتب تعليقًا أولًا")
                }
            }
            .setNegativeButton("إلغاء", null)
            .show()
    }

    // المشاركة
    private fun sharePost(
        heading: String,
        description: String
    ) {

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(
                Intent.EXTRA_TEXT,
                "$heading\n\n$description\n\nمن تطبيق كتاب المسلم"
            )
        }

        startActivity(
            Intent.createChooser(intent, "مشاركة المنشور")
        )
    }

    // شريط التنقل
    private fun createBottomBar(): View {

        val bar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, dp(8), 0, dp(8))
            setBackgroundColor(Color.WHITE)
            elevation = dp(10).toFloat()
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        val tabs = listOf(
            "الرئيسية" to "⌂",
            "استكشف" to "⌕",
            "إضافة" to "+",
            "المحفوظات" to "▣",
            "حسابي" to "●"
        )

        for ((name, icon) in tabs) {

            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(3), dp(5), dp(3), dp(5))
            }

            item.addView(
                text(
                    icon,
                    25,
                    if (name == selectedTab) gold else green,
                    true
                )
            )

            item.addView(space(3))

            item.addView(
                text(
                    name,
                    10,
                    if (name == selectedTab) gold else textColor,
                    true
                )
            )

            item.setOnClickListener {

                selectedTab = name

                if (name == "إضافة") {
                    toast("إنشاء المنشورات سيُفعّل لاحقًا")
                } else {
                    toast("قسم $name قيد التجهيز")
                }
            }

            bar.addView(
                item,
                LinearLayout.LayoutParams(0, -2, 1f)
            )
        }

        return bar
    }

    // عناصر مساعدة
    private fun title(value: String): TextView {
        return text(value, 20, green, true).apply {
            gravity = Gravity.RIGHT
        }
    }

    private fun actionButton(value: String): TextView {
        return TextView(this).apply {
            text = value
            textSize = 13f
            setTextColor(green)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
        }
    }

    private fun button(
        value: String,
        size: Int,
        color: Int
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            gravity = Gravity.CENTER
        }
    }

    private fun text(
        value: String,
        size: Int,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            gravity = Gravity.CENTER
            textDirection = View.TEXT_DIRECTION_RTL
            typeface = if (bold) {
                Typeface.DEFAULT_BOLD
            } else {
                Typeface.DEFAULT
            }
        }
    }

    private fun space(height: Int): View {
        return View(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                1,
                dp(height)
            )
        }
    }

    private fun rounded(
        color: Int,
        radius: Int,
        stroke: Int = Color.TRANSPARENT
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
            setStroke(dp(1), stroke)
        }
    }

    private fun toast(message: String) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun dp(value: Int): Int {
        return (
            value * resources.displayMetrics.density
        ).toInt()
    }
}

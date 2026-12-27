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

    private val green = Color.rgb(8, 75, 57)
    private val darkGreen = Color.rgb(3, 43, 34)
    private val gold = Color.rgb(211, 178, 105)

    private val backgroundColor = Color.rgb(235, 244, 239)
    private val textColor = Color.rgb(36, 64, 54)

    private val glassWhite = Color.argb(210, 255, 255, 255)
    private val glassGreen = Color.argb(35, 255, 255, 255)

    private var selectedTab = "الرئيسية"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = darkGreen
        window.navigationBarColor = darkGreen

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.rgb(230, 243, 236),
                    Color.rgb(244, 245, 235),
                    Color.rgb(224, 239, 231)
                )
            )
        }

        root.addView(createHeader())

        val scroll = ScrollView(this).apply {
            isFillViewport = true
            clipToPadding = false
            setVerticalScrollBarEnabled(false)
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(17), dp(16), dp(25))
        }

        content.addView(title("مساحات الخير"))
        content.addView(space(5))
        content.addView(createStories())

        content.addView(space(22))

        content.addView(title("آخر المنشورات"))
        content.addView(space(14))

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
                -1,
                0,
                1f
            )
        )

        root.addView(createBottomBar())

        setContentView(root)
    }

    // الشريط العلوي الزجاجي

    private fun createHeader(): View {

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(dp(17), dp(12), dp(17), dp(12))

            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.rgb(4, 78, 59),
                    Color.rgb(2, 48, 39),
                    Color.rgb(8, 65, 51)
                )
            )
        }

        val logo = TextView(this).apply {
            text = "📖"
            textSize = 27f
            gravity = Gravity.CENTER
        }

        header.addView(
            logo,
            LinearLayout.LayoutParams(dp(48), dp(48))
        )

        val name = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(8), 0, 0, 0)
        }

        name.addView(
            text("كتاب المسلم", 23, Color.WHITE, true)
        )

        name.addView(
            text("مجتمع يجمعنا على الخير", 12, gold)
        )

        header.addView(
            name,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        val notification = button("♧", 27, gold)

        notification.setOnClickListener {
            toast("الإشعارات ستُفعّل لاحقًا")
        }

        header.addView(notification)

        return header
    }

    // القصص الزجاجية

    private fun createStories(): View {

        val horizontal = HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
        }

        val stories = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(0, dp(8), 0, dp(8))
        }

        val items = listOf(
            "أذكار", "قرآن", "حديث", "دعاء",
            "علم", "سيرة", "فقه"
        )

        val icons = listOf(
            "🌙", "📖", "📚", "🤲",
            "🎓", "🕌", "⭐"
        )

        for (i in items.indices) {

            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(6), dp(5), dp(6), dp(5))
            }

            val circle = TextView(this).apply {
                text = icons[i]
                textSize = 28f
                gravity = Gravity.CENTER
                background = glassDrawable(
                    glassWhite,
                    100,
                    Color.argb(150, 205, 181, 119)
                )
                elevation = dp(5).toFloat()
            }

            item.addView(
                circle,
                LinearLayout.LayoutParams(dp(68), dp(68))
            )

            item.addView(space(7))

            item.addView(
                text(items[i], 12, textColor, true)
            )

            item.setOnClickListener {
                toast("قسم ${items[i]} قيد التجهيز")
            }

            stories.addView(
                item,
                LinearLayout.LayoutParams(
                    dp(84),
                    -2
                )
            )
        }

        horizontal.addView(stories)

        return horizontal
    }

    // إنشاء المنشورات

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
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(dp(16), dp(16), dp(16), dp(16))

            background = glassDrawable(
                glassWhite,
                25,
                Color.argb(150, 255, 255, 255)
            )

            elevation = dp(7).toFloat()
        }

        // معلومات الحساب

        val userRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val avatar = TextView(this).apply {
            text = icon
            textSize = 24f
            gravity = Gravity.CENTER

            background = glassDrawable(
                Color.argb(100, 196, 226, 207),
                100,
                Color.argb(120, 255, 255, 255)
            )
        }

        userRow.addView(
            avatar,
            LinearLayout.LayoutParams(dp(49), dp(49))
        )

        val userInfo = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(10), 0, 0, 0)
        }

        userInfo.addView(
            text(username, 16, green, true)
        )

        userInfo.addView(
            text("محتوى إسلامي", 12, Color.GRAY)
        )

        userRow.addView(
            userInfo,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        val follow = TextView(this).apply {
            text = "+ متابعة"
            textSize = 13f
            setTextColor(green)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setPadding(dp(13), dp(9), dp(13), dp(9))

            background = glassDrawable(
                Color.rgb(226, 240, 230),
                25,
                Color.argb(100, 255, 255, 255)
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

        card.addView(space(18))

        // عنوان المنشور

        card.addView(
            text(heading, 19, green, true)
        )

        card.addView(space(13))

        // مساحة المنشور الزجاجية

        val postBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(18), dp(22), dp(18), dp(22))

            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.argb(230, 224, 241, 229),
                    Color.argb(230, 249, 246, 230),
                    Color.argb(220, 225, 238, 231)
                )
            ).apply {
                cornerRadius = dp(21).toFloat()
                setStroke(
                    dp(1),
                    Color.argb(150, 255, 255, 255)
                )
            }
        }

        postBox.addView(
            text(icon, 46, green)
        )

        postBox.addView(space(12))

        postBox.addView(
            text(heading, 18, green, true)
        )

        postBox.addView(space(9))

        postBox.addView(
            text(description, 15, textColor)
        )

        card.addView(
            postBox,
            LinearLayout.LayoutParams(-1, dp(195))
        )

        card.addView(space(13))

        card.addView(
            text("#$category", 13, green, true)
        )

        card.addView(space(14))

        val divider = View(this).apply {
            setBackgroundColor(
                Color.argb(55, 8, 75, 57)
            )
        }

        card.addView(
            divider,
            LinearLayout.LayoutParams(-1, dp(1))
        )

        card.addView(space(9))

        // أزرار التفاعل

        val actions = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        val like = actionButton("♡ إعجاب")
        val comment = actionButton("◉ تعليق")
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
                if (liked) Color.rgb(194, 69, 82)
                else green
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
            LinearLayout.LayoutParams(0, dp(46), 1f)
        )

        actions.addView(
            comment,
            LinearLayout.LayoutParams(0, dp(46), 1f)
        )

        actions.addView(
            share,
            LinearLayout.LayoutParams(0, dp(46), 1f)
        )

        card.addView(actions)

        val params = LinearLayout.LayoutParams(
            -1,
            -2
        )

        params.bottomMargin = dp(20)

        parent.addView(card, params)
    }

    // التعليقات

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

    // شريط التنقل السفلي

    private fun createBottomBar(): View {

        val bar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(0, dp(9), 0, dp(9))

            background = GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                intArrayOf(
                    Color.argb(245, 255, 255, 255),
                    Color.argb(235, 233, 244, 237)
                )
            ).apply {
                setStroke(
                    dp(1),
                    Color.argb(130, 255, 255, 255)
                )
            }

            elevation = dp(12).toFloat()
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

    // عناصر التصميم المساعدة

    private fun title(value: String): TextView {

        return text(value, 21, green, true).apply {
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

    // خلفية زجاجية بحواف وإطار شفاف

    private fun glassDrawable(
        color: Int,
        radius: Int,
        stroke: Int
    ): GradientDrawable {

        return GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            intArrayOf(
                color,
                Color.argb(
                    Color.alpha(color),
                    255,
                    255,
                    255
                )
            )
        ).apply {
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

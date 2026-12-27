package com.kitabal.muslim.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val green = Color.rgb(20, 75, 57)
    private val darkGreen = Color.rgb(13, 52, 41)
    private val gold = Color.rgb(207, 170, 92)
    private val pageBackground = Color.rgb(247, 246, 239)
    private val textColor = Color.rgb(40, 48, 43)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = darkGreen
        window.navigationBarColor = darkGreen

        val scroll = ScrollView(this)

        val main = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(dp(18), dp(22), dp(18), dp(30))
            setBackgroundColor(pageBackground)
        }

        // رأس التطبيق
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(20), dp(30), dp(20), dp(30))
            background = rounded(darkGreen, 24)
        }

        header.addView(label("☪", 38, gold, true))
        header.addView(label("كتاب المسلم", 30, Color.WHITE, true))
        header.addView(label("رفيقك إلى الخير والعلم النافع", 15, gold))

        main.addView(header)

        // الترحيب
        main.addView(space(22))
        main.addView(
            label("السلام عليكم ورحمة الله وبركاته", 20, green, true)
        )
        main.addView(
            label("ماذا تريد أن تقرأ أو تتعلم اليوم؟", 14, textColor)
        )
        main.addView(space(20))

        // عنوان الأقسام
        main.addView(label("أقسام كتاب المسلم", 21, green, true))
        main.addView(space(12))

        // الأقسام الرئيسية
        addSection(main, "📖", "القرآن الكريم",
            "قراءة القرآن الكريم وتصفح السور والآيات")

        addSection(main, "📚", "الحديث النبوي",
            "ابحث عن الأحاديث النبوية واطلع على شروحها")

        addSection(main, "🎧", "التلاوات القرآنية",
            "استمع إلى تلاوات القرآن الكريم")

        addSection(main, "📜", "التفسير والتدبر",
            "تعرف على معاني الآيات وتفسيرها")

        addSection(main, "🕌", "الدروس والمحاضرات",
            "دروس شرعية وخطب ومواعظ نافعة")

        addSection(main, "🌙", "الأذكار والأدعية",
            "أذكار الصباح والمساء والأدعية")

        addSection(main, "⭐", "السيرة النبوية",
            "تعرف على سيرة الرسول ﷺ والصحابة")

        addSection(main, "⚖️", "الفقه والعقيدة",
            "تعلم أمور دينك وأحكام العبادات")

        // أسفل الصفحة
        main.addView(space(20))
        main.addView(label("كتاب المسلم", 18, green, true))
        main.addView(
            label("نسأل الله أن يجعل هذا العمل نافعًا ومباركًا", 13, textColor)
        )

        scroll.addView(main)
        setContentView(scroll)
    }

    private fun addSection(
        parent: LinearLayout,
        icon: String,
        title: String,
        description: String
    ) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(15), dp(17), dp(15), dp(17))
            background = rounded(Color.WHITE, 18)
            elevation = dp(2).toFloat()
            isClickable = true
            isFocusable = true
        }

        val iconView = TextView(this).apply {
            text = icon
            textSize = 29f
            gravity = Gravity.CENTER
            setTextColor(green)
        }

        card.addView(
            iconView,
            LinearLayout.LayoutParams(dp(55), dp(60))
        )

        val details = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(10), 0, 0, 0)
        }

        details.addView(label(title, 18, green, true))
        details.addView(space(5))
        details.addView(label(description, 12, textColor))

        card.addView(
            details,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        val arrow = label("‹", 28, gold, true)
        card.addView(arrow)

        card.setOnClickListener {
            Toast.makeText(
                this,
                "قسم $title - سيتم تفعيل محتواه في الخطوات القادمة",
                Toast.LENGTH_SHORT
            ).show()
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        params.bottomMargin = dp(12)
        parent.addView(card, params)
    }

    private fun label(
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

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }
}

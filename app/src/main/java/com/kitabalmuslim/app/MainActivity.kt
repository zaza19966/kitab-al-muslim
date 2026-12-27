package com.kitabal.muslim.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val green = Color.rgb(15, 76, 58)
    private val darkGreen = Color.rgb(8, 48, 39)
    private val gold = Color.rgb(201, 166, 91)
    private val textColor = Color.rgb(43, 57, 49)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = darkGreen
        window.navigationBarColor = darkGreen

        val scroll = ScrollView(this).apply {
            setBackgroundColor(Color.rgb(235, 239, 229))
            isFillViewport = true
        }

        val main = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(18), dp(22), dp(18), dp(30))
            background = GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                intArrayOf(
                    Color.rgb(239, 242, 232),
                    Color.rgb(220, 232, 220),
                    Color.rgb(242, 239, 224)
                )
            )
        }

        // شعار التطبيق
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(20), dp(28), dp(20), dp(28))
            background = rounded(
                Color.argb(238, 8, 55, 43),
                28,
                gold
            )
        }

        header.addView(label("☪", 48, gold, true))
        header.addView(space(5))
        header.addView(label("كتاب المسلم", 32, Color.WHITE, true))
        header.addView(space(7))
        header.addView(
            label("رفيقك إلى الخير والعلم النافع", 16, gold)
        )

        main.addView(
            header,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(230)
            )
        )

        // الترحيب
        main.addView(space(28))

        main.addView(
            label(
                "السلام عليكم ورحمة الله وبركاته",
                21,
                green,
                true
            )
        )

        main.addView(
            label(
                "ماذا تريد أن تقرأ أو تتعلم اليوم؟",
                15,
                textColor
            )
        )

        main.addView(space(25))

        main.addView(
            label("أقسام كتاب المسلم", 24, green, true)
        )

        main.addView(space(17))

        // الأقسام
        addSection(
            main, "📖", "القرآن الكريم",
            "قراءة القرآن الكريم وتصفح السور والآيات"
        )

        addSection(
            main, "📚", "الحديث النبوي",
            "ابحث عن الأحاديث النبوية واطلع على شروحها"
        )

        addSection(
            main, "🎧", "التلاوات القرآنية",
            "استمع إلى تلاوات القرآن الكريم"
        )

        addSection(
            main, "📜", "التفسير والتدبر",
            "تعرف على معاني الآيات وتفسيرها"
        )

        addSection(
            main, "🕌", "الدروس والمحاضرات",
            "دروس شرعية وخطب ومواعظ نافعة"
        )

        addSection(
            main, "🌙", "الأذكار والأدعية",
            "أذكار الصباح والمساء والأدعية"
        )

        addSection(
            main, "⭐", "السيرة النبوية",
            "تعرف على سيرة الرسول ﷺ والصحابة"
        )

        addSection(
            main, "⚖️", "الفقه والعقيدة",
            "تعلم أمور دينك وأحكام العبادات"
        )

        main.addView(space(25))

        main.addView(
            label("كتاب المسلم", 20, green, true)
        )

        main.addView(
            label(
                "نسأل الله أن يجعل هذا العمل نافعًا ومباركًا",
                13,
                textColor
            )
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
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(15), dp(17), dp(15), dp(17))

            background = rounded(
                Color.argb(190, 255, 255, 255),
                23,
                Color.argb(110, 255, 255, 255)
            )

            elevation = dp(5).toFloat()
            isClickable = true
            isFocusable = true
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }

        val iconView = TextView(this).apply {
            text = icon
            textSize = 32f
            gravity = Gravity.CENTER
        }

        card.addView(
            iconView,
            LinearLayout.LayoutParams(dp(65), dp(65))
        )

        val details = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(10), 0, dp(8), 0)
        }

        details.addView(
            label(title, 19, green, true)
        )

        details.addView(space(6))

        details.addView(
            label(description, 13, textColor)
        )

        card.addView(
            details,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        card.addView(
            label("‹", 32, gold, true)
        )

        card.setOnClickListener {
            Toast.makeText(
                this,
                "قسم $title - سيتم تفعيل محتواه",
                Toast.LENGTH_SHORT
            ).show()
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        params.bottomMargin = dp(14)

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
            textDirection = View.TEXT_DIRECTION_RTL

            typeface = if (bold) {
                Typeface.create("sans-serif", Typeface.BOLD)
            } else {
                Typeface.create("sans-serif", Typeface.NORMAL)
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
        strokeColor: Int = Color.TRANSPARENT
    ): GradientDrawable {

        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
            setStroke(dp(1), strokeColor)
        }
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}

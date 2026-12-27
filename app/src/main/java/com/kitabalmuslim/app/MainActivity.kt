package com.kitabal.muslim.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(30, 40, 30, 40)
            setBackgroundColor(Color.rgb(248, 246, 238))
            gravity = Gravity.CENTER_HORIZONTAL
        }

        fun addItem(title: String, subtitle: String) {
            val box = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(25, 25, 25, 25)
                setBackgroundColor(Color.WHITE)
            }

            val heading = TextView(this).apply {
                text = title
                textSize = 23f
                setTextColor(Color.rgb(20, 100, 75))
                gravity = Gravity.CENTER
            }

            val description = TextView(this).apply {
                text = subtitle
                textSize = 16f
                setTextColor(Color.DKGRAY)
                gravity = Gravity.CENTER
            }

            box.addView(heading)
            box.addView(description)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 10, 0, 10)
            layout.addView(box, params)
        }

        val title = TextView(this).apply {
            text = "📖 كتاب المسلم"
            textSize = 32f
            setTextColor(Color.rgb(15, 95, 70))
            gravity = Gravity.CENTER
        }

        layout.addView(title)

        val welcome = TextView(this).apply {
            text = "رفيقك في القرآن والسنة"
            textSize = 18f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(welcome)

        addItem("📗 القرآن الكريم", "قراءة القرآن الكريم والسور")
        addItem("📚 الحديث الشريف", "الأحاديث النبوية الشريفة")
        addItem("🎧 التلاوات القرآنية", "الاستماع إلى تلاوات القرآن")
        addItem("📖 التفسير", "تفسير الآيات ومعانيها")
        addItem("🕌 الدروس الإسلامية", "العلم الشرعي والمواعظ")
        addItem("🌙 الأذكار", "أذكار الصباح والمساء")

        scroll.addView(layout)
        setContentView(scroll)
    }
}

package com.example.freefireespdemo

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private lateinit var preview: DemoView
    private var boxes = true
    private var health = true
    private var distance = true
    private var names = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 28, 20, 20)
            setBackgroundColor(Color.rgb(13, 17, 25))
        }
        val title = TextView(this).apply {
            text = "ESP TRAINING DEMO"
            textSize = 22f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
        }
        page.addView(title)
        page.addView(label("Visual overlay preview • simulated targets only"))
        preview = DemoView(this)
        page.addView(preview, LinearLayout.LayoutParams(-1, 0, 1f))
        page.addView(label("DISPLAY OPTIONS"))
        page.addView(toggle("Player boxes", boxes) { boxes = it; preview.invalidate() })
        page.addView(toggle("Names", names) { names = it; preview.invalidate() })
        page.addView(toggle("Health bars", health) { health = it; preview.invalidate() })
        page.addView(toggle("Distance labels", distance) { distance = it; preview.invalidate() })
        val note = label("Standalone visual demo. It does not connect to Free Fire, read game memory, or reveal real players.")
        note.textSize = 12f
        note.setTextColor(Color.LTGRAY)
        page.addView(note)
        setContentView(page)
    }

    private fun label(value: String) = TextView(this).apply {
        text = value
        textSize = 13f
        setTextColor(Color.rgb(160, 177, 198))
        setPadding(0, 8, 0, 10)
    }

    private fun toggle(textValue: String, initial: Boolean, changed: (Boolean) -> Unit): View {
        return Switch(this).apply {
            text = textValue
            textSize = 15f
            setTextColor(Color.WHITE)
            isChecked = initial
            setPadding(0, 6, 0, 6)
            setOnCheckedChangeListener { _, checked -> changed(checked) }
        }
    }

    inner class DemoView(context: android.content.Context) : View(context) {
        private val paint = android.graphics.Paint(3)
        override fun onDraw(canvas: android.graphics.Canvas) {
            super.onDraw(canvas)
            canvas.drawColor(Color.rgb(22, 29, 40))
            paint.color = Color.rgb(45, 58, 75)
            for (i in 1..5) canvas.drawLine(0f, height * i / 6f, width.toFloat(), height * i / 6f, paint)
            for (i in 1..4) canvas.drawLine(width * i / 5f, 0f, width * i / 5f, height.toFloat(), paint)
            drawTarget(canvas, width * .30f, height * .48f, "BOT ALPHA", "85 m", 76)
            drawTarget(canvas, width * .68f, height * .37f, "BOT BRAVO", "42 m", 53)
            paint.color = Color.rgb(120, 140, 160)
            paint.textSize = 12f
            canvas.drawText("SIMULATED TRAINING SCENE", 14f, height - 18f, paint)
        }

        private fun drawTarget(c: android.graphics.Canvas, cx: Float, cy: Float, name: String, dist: String, hp: Int) {
            val left = cx - 42f; val top = cy - 76f; val right = cx + 42f; val bottom = cy + 76f
            if (boxes) {
                paint.color = Color.rgb(70, 220, 150); paint.style = android.graphics.Paint.Style.STROKE; paint.strokeWidth = 3f
                c.drawRect(left, top, right, bottom, paint)
                paint.style = android.graphics.Paint.Style.FILL
            }
            if (names) {
                paint.color = Color.WHITE; paint.textSize = 13f; paint.typeface = Typeface.DEFAULT_BOLD
                c.drawText(name, left - 8f, top - 12f, paint)
            }
            if (health) {
                paint.color = Color.DKGRAY; c.drawRect(right + 7f, top, right + 14f, bottom, paint)
                paint.color = Color.rgb(70, 220, 120)
                c.drawRect(right + 7f, bottom - (bottom-top) * hp / 100f, right + 14f, bottom, paint)
            }
            if (distance) {
                paint.color = Color.rgb(255, 210, 90); paint.textSize = 12f
                c.drawText(dist, left + 10f, bottom + 18f, paint)
            }
        }
    }
}

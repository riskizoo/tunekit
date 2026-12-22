package dev.tunekit.app

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

/** Grafik garis sederhana untuk pemakaian RAM (0..1). */
class RamChartView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private val points = mutableListOf<Float>()
    private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(30, 132, 233)
        style = Paint.Style.STROKE
        strokeWidth = 6f
    }
    private val gridPaint = Paint().apply {
        color = Color.argb(60, 0, 0, 0)
        strokeWidth = 2f
    }

    fun addPoint(usedFraction: Float) {
        points.add(usedFraction.coerceIn(0f, 1f))
        if (points.size > 60) points.removeAt(0)
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        canvas.drawLine(0f, h / 2f, w, h / 2f, gridPaint)
        if (points.size < 2) return
        val step = w / (points.size - 1)
        var prevX = 0f
        var prevY = h - points[0] * h
        for (i in 1 until points.size) {
            val x = i * step
            val y = h - points[i] * h
            canvas.drawLine(prevX, prevY, x, y, linePaint)
            prevX = x
            prevY = y
        }
    }
}

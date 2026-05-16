package com.grameenlight.util

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.BitmapDrawable
import android.graphics.Bitmap

object MarkerDrawableFactory {

    fun createMarkerBitmap(context: Context, status: String): Bitmap {
        val size = 48
        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        paint.style = Paint.Style.FILL

        when (status) {
            "Working" -> paint.color = Color.parseColor("#4CAF50")
            "Broken" -> paint.color = Color.parseColor("#F44336")
            "Flickering" -> paint.color = Color.parseColor("#FF9800")
            "Pending" -> paint.color = Color.parseColor("#9E9E9E")
            else -> paint.color = Color.parseColor("#2196F3")
        }

        canvas.drawCircle(size / 2f, size / 2f, size / 2f - 2f, paint)

        val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG)
        strokePaint.style = Paint.Style.STROKE
        strokePaint.color = Color.WHITE
        strokePaint.strokeWidth = 3f
        canvas.drawCircle(size / 2f, size / 2f, size / 2f - 3f, strokePaint)

        return bitmap
    }

    fun createMarkerDrawable(context: Context, status: String): BitmapDrawable {
        return BitmapDrawable(context.resources, createMarkerBitmap(context, status))
    }
}

package com.grameenlight.util

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import java.io.ByteArrayOutputStream

object Base64ImageUtils {

    fun encode(bitmap: Bitmap, quality: Int = 70): String {
        val outputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, quality, outputStream)
        val bytes = outputStream.toByteArray()
        return Base64.encodeToString(bytes, Base64.DEFAULT)
    }

    fun decode(base64String: String): Bitmap? {
        if (base64String.isBlank()) return null
        return try {
            val bytes = Base64.decode(base64String, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        } catch (e: Exception) {
            null
        }
    }

    fun isValidBase64(value: String): Boolean {
        if (value.isBlank()) return false
        return try {
            Base64.decode(value, Base64.DEFAULT)
            true
        } catch (e: Exception) {
            false
        }
    }
}

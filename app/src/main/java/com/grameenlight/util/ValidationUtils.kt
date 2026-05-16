package com.grameenlight.util

import android.util.Patterns

object ValidationUtils {

    fun isValidEmail(email: String): Boolean {
        return email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPhone(phone: String): Boolean {
        val cleaned = phone.replace("[^0-9]".toRegex(), "")
        return cleaned.length == 10
    }

    fun getPasswordStrength(password: String): PasswordStrength {
        if (password.length < 8) return PasswordStrength.WEAK
        val hasUpperCase = password.any { it.isUpperCase() }
        val hasDigit = password.any { it.isDigit() }
        val hasSpecial = password.any { !it.isLetterOrDigit() }

        return when {
            hasUpperCase && hasDigit && hasSpecial -> PasswordStrength.STRONG
            hasUpperCase && hasDigit -> PasswordStrength.MEDIUM
            else -> PasswordStrength.WEAK
        }
    }

    fun getPasswordStrengthFraction(password: String): Float {
        return when (getPasswordStrength(password)) {
            PasswordStrength.WEAK -> 0.33f
            PasswordStrength.MEDIUM -> 0.66f
            PasswordStrength.STRONG -> 1.0f
        }
    }

    fun isPasswordValid(password: String): Boolean {
        return password.length >= 8 &&
                password.any { it.isUpperCase() } &&
                password.any { it.isDigit() }
    }

    fun doPasswordsMatch(password: String, confirm: String): Boolean {
        return password == confirm && password.isNotEmpty()
    }

    fun isNameValid(name: String): Boolean {
        return name.isNotBlank() && name.length >= 2
    }
}

enum class PasswordStrength(val label: String) {
    WEAK("Weak"),
    MEDIUM("Medium"),
    STRONG("Strong")
}

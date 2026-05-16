package com.grameenlight.util

import java.util.UUID

object ComplaintIdGenerator {
    fun generate(): String {
        return "CMP-${UUID.randomUUID().toString().take(8).uppercase()}"
    }
}

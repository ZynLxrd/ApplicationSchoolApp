package com.example.applicationschoolapp.utils.func

import java.security.MessageDigest

fun hashPassword(password: String): String {
    val bytes = password.toByteArray()
    val md = MessageDigest.getInstance("SHA-256")
    val digest = md.digest(bytes)
    val hexChars = CharArray(16)
    for (i in 0 until 16) {
        val hex = Integer.toHexString(0xFF and digest[i].toInt())
        hexChars[i] = hex[0]
    }
    return String(hexChars)
}






package com.example.pam_new

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
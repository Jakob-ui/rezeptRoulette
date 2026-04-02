package com.example.mylistapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
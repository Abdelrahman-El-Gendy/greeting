package com.codingwithgndy.greeting

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
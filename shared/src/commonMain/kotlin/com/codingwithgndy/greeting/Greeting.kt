package com.codingwithgndy.greeting

import kotlin.random.Random

class Greeting {
    private val platform = getPlatform()
    fun greet(): List<String> = buildList {
        add(
            """|Thanks for using our app!
            |Have a good day!
            |Best,
            |GNDY""".trimMargin()
        )
    }
}
package org.example.project

class Greeting {
    private val platform = namaPlatform()

    fun greet(): String {
        return sayHello(platform)
    }
}

package org.radomskii.components

import jakarta.enterprise.context.ApplicationScoped

@ApplicationScoped
class ThreadPrinter {

    fun dumpStack() = Thread.dumpStack()

    fun printAllThreadNames() {
        Thread.getAllStackTraces().run {
            this.keys.forEach { println(it.name) }
        }
    }

}
package org.radomskii.components

import jakarta.enterprise.context.ApplicationScoped
import java.util.concurrent.atomic.AtomicInteger

@ApplicationScoped
class RequestCounter {

    private val counter = AtomicInteger(0)

    fun increment(): Int = counter.incrementAndGet()

}
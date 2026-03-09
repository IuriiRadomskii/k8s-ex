package org.radomskii.components

import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.inject.Produces
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

@ApplicationScoped
class CoroutineScopeProducer {

    private val job = SupervisorJob()

    @Produces
    fun coroutineScope(): CoroutineScope = CoroutineScope(Dispatchers.Default.plus(job))

}
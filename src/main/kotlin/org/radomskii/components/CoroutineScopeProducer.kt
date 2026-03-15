package org.radomskii.components

import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.inject.Produces
import jakarta.inject.Named
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

@ApplicationScoped
class CoroutineScopeProducer {

    private val job = SupervisorJob()

    @Named("CustomCoroutineScope")
    @Produces
    fun coroutineScope(): CoroutineScope = CoroutineScope(Dispatchers.Default.plus(job))

}
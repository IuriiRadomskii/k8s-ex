package org.radomskii.resources

import io.quarkus.logging.Log
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.Context
import jakarta.ws.rs.core.HttpHeaders
import jakarta.ws.rs.core.MediaType
import org.eclipse.microprofile.config.inject.ConfigProperty
import org.jboss.logging.Logger
import java.net.InetAddress
import java.util.concurrent.atomic.AtomicLong


@Path("/test")
class TestResource() {

    @ConfigProperty(name = "some.property", defaultValue = "Default value of some property")
    lateinit var someProperty: String

    val counter = AtomicLong()

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    fun test(@Context headers: HttpHeaders): String {
        Log.log(Logger.Level.INFO, "GET /test")
        val host = InetAddress.getLocalHost()
        val currentThread = Thread.currentThread().name
        Log.log(Logger.Level.INFO, headers.requestHeaders)
        val keyVal = headers.requestHeaders
            .entries
            .sortedBy { it.key }
            .joinToString("\n") { (key, values) ->
                "    $key=${values.joinToString(",")}"
            }
        return "Hello from q-ex-app!" +
                "\nSome property is $someProperty" +
                "\nHost is $host " +
                "\nRequest number is ${counter.addAndGet(1)}" +
                "\nThread is: $currentThread" +
                "\nHeaders: \n$keyVal"
    }

}
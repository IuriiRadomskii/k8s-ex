package org.radomskii.resources

import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.Context
import jakarta.ws.rs.core.HttpHeaders
import jakarta.ws.rs.core.MediaType
import org.eclipse.microprofile.config.inject.ConfigProperty
import java.net.InetAddress
import java.util.concurrent.atomic.AtomicLong

@Path("/test")
class TestResource() {

    @ConfigProperty(name = "some.property", defaultValue = "Default value of some property")
    lateinit var someProperty: String

    val counter = AtomicLong()

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    fun hello(@Context headers: HttpHeaders): String {
        val host = InetAddress.getLocalHost()
        val currentThread = Thread.currentThread().name
        print(headers.requestHeaders)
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
package org.radomskii.resources

import io.quarkus.logging.Log
import jakarta.inject.Named
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.QueryParam
import jakarta.ws.rs.core.MediaType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.radomskii.components.RequestCounter
import org.radomskii.components.ThreadPrinter
import java.net.InetAddress

@Path("/hello")
class ExampleResource(
    private val counter: RequestCounter,
    private val printer: ThreadPrinter,
    @Named("CustomCoroutineScope") private val scope: CoroutineScope
) {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    fun hello(
        @QueryParam("param") param: String?,
    ): String {

        when (param) {
            "1" -> scope.launch { printer.dumpStack() }
            "2" -> scope.launch { printer.printAllThreadNames() }
        }

        val c = counter.increment()
        var host: String? = null;
        try {
            host = InetAddress.getLocalHost().hostAddress
        } catch (e: Exception) {
            Log.error("Could not get localhost name", e);
        }
        return "Hello from pod: host is $host, request number is $c";
    }

}
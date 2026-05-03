package org.radomskii.resources

import io.quarkus.logging.Log
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType
import org.eclipse.microprofile.config.inject.ConfigProperty
import org.jboss.logging.Logger
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

@Path("/nginx")
class NginxResource() {

    @ConfigProperty(name = "nginx.service.name")
    lateinit var nginxServiceName: String

    @GET
    @Produces(MediaType.TEXT_HTML)
    fun nginx(): String? {
        Log.log(Logger.Level.INFO, "GET /nginx\n")
        Log.log(Logger.Level.INFO, "Nginx svc name: $nginxServiceName\n")
        HttpClient.newHttpClient().use {
            val request = HttpRequest.newBuilder()
                .uri(URI.create("http://$nginxServiceName:80"))
                .GET()
                .build()
            return runCatching {
                Log.log(Logger.Level.INFO, "Requesting nginx: ${request.method()}: ${request.uri()}")
                val response = it.send(request, HttpResponse.BodyHandlers.ofString())
                return response.body()
            }.getOrElse { e ->
                Log.log(Logger.Level.ERROR, "Exception while nginx request\n", e)
                e.message;
            }
        }
    }
}
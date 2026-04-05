package org.radomskii.resources

import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.Context
import jakarta.ws.rs.core.HttpHeaders
import jakarta.ws.rs.core.MediaType
import org.eclipse.microprofile.config.inject.ConfigProperty
import java.net.InetAddress
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.util.concurrent.atomic.AtomicLong

@Path("/nginx")
class NginxResource() {

    @ConfigProperty(name = "nginx.service.name")
    lateinit var nginxServiceName: String

    @GET
    @Produces(MediaType.TEXT_HTML)
    fun nginx(): String {
        HttpClient.newHttpClient().use{
            val request = HttpRequest.newBuilder()
                .uri(URI.create("http://$nginxServiceName:80"))
                .GET()
                .build()
            val response = it.send(request, HttpResponse.BodyHandlers.ofString())
            return response.body()
        }
    }

}
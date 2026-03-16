package org.radomskii.resources

import io.quarkus.qute.Location
import io.quarkus.qute.Template
import io.quarkus.qute.TemplateInstance
import io.quarkus.runtime.ApplicationConfig
import jakarta.inject.Inject
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.QueryParam
import jakarta.ws.rs.core.MediaType
import org.radomskii.dto.Info

@Path("/info")
class InfoResource(
    private val config: ApplicationConfig
) {

    @Inject
    private lateinit var hello: Template
    @Inject
    @Location("hiss/cat_hisses.html")
    private lateinit var catHisses: Template

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    fun info(): Info {
        return Info(
            config.name().orElse("no name"),
            config.version().orElse("no version"),
        )
    }

    @GET
    @Path("/template")
    @Produces(MediaType.TEXT_HTML)
    fun get(@QueryParam("name") name: String?): TemplateInstance {
        if (name != null && name == "cat") {
            return catHisses.instance()
        }
        return hello.data("name", name)
    }

}
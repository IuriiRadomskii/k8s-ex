package org.radomskii.resources

import io.quarkus.qute.Location
import io.quarkus.qute.Template
import io.quarkus.qute.TemplateInstance
import io.quarkus.runtime.ApplicationConfig
import jakarta.inject.Inject
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import org.radomskii.components.CalcHistory
import org.radomskii.dto.HistoryItem
import kotlin.math.roundToInt


@Path("/calc")
class CalcResource(
    private val appConfig: ApplicationConfig,
    private val history: CalcHistory
) {

    @Inject
    @Location("calculator.html")
    lateinit var calcTemplate: Template

    @GET
    @Produces(MediaType.TEXT_HTML)
    fun page(): TemplateInstance = calcTemplate
        .data("appVersion", appConfig.version().orElse(null))
        .data("history", history.items.reversed())
        .data("result", null)
        .data("expression", null)
        .data("error", null)

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.TEXT_HTML)
    fun calculate(
        @FormParam("a") a: Double,
        @FormParam("b") b: Double,
        @FormParam("op") op: String
    ): TemplateInstance {
        val (result, error) = try {
            val res = when (op) {
                "+" -> a + b
                "-" -> a - b
                "*" -> a * b
                "/" -> if (b == 0.0) throw ArithmeticException("Division by zero") else a / b
                else -> throw IllegalArgumentException("Unknown op: $op")
            }
            val rounded = (res * 1e10).roundToInt() / 1e10
            Pair(rounded.toString(), null)
        } catch (e: Exception) {
            Pair(null, e.message)
        }

        val opSymbol = mapOf("+" to "+", "-" to "−", "*" to "×", "/" to "÷")
        val expr = "$a ${opSymbol[op] ?: op} $b"
        if (result != null) history.add(HistoryItem(expr, result))

        return calcTemplate
            .data("appVersion", appConfig.version().orElse(null))
            .data("history", history.items.reversed())
            .data("result", result)
            .data("expression", if (result != null) "$expr =" else expr)
            .data("error", error)
    }
}
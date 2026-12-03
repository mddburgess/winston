package ca.metricalsky.winston.web

import jakarta.servlet.http.HttpServletRequest
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping

@Controller
class ApiSpecController {

    @GetMapping("/api/spec/**")
    fun getApiSpec(request: HttpServletRequest): String {
        val specPath = request.requestURI.split("${request.contextPath}/api/spec/")
        return when {
            specPath.size <= 1 || specPath[1].isEmpty() -> "/spec/openapi.yaml"
            else -> "/spec/" + specPath[1]
        }
    }

    @get:GetMapping("/api/docs")
    val apiDocs = "/docs/index.html"
}

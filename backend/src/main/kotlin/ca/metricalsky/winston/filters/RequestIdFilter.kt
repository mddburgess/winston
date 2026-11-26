package ca.metricalsky.winston.filters

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.slf4j.MDC
import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter
import java.util.UUID
import kotlin.uuid.Uuid

@Component
@Order(Filters.REQUEST_ID)
class RequestIdFilter : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain,
    ) {
        val requestId = UUID.randomUUID().toString().substring(24)
        response.addHeader("X-Request-Id", requestId)
        MDC.put("X-Request-Id", requestId)
        filterChain.doFilter(request, response)
    }
}

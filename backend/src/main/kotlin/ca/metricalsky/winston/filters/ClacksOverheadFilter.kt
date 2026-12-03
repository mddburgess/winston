package ca.metricalsky.winston.filters

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
@Order(Filters.CLACKS_OVERHEAD)
class ClacksOverheadFilter : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain,
    ) {
        response.addHeader("X-Clacks-Overhead", "GNU Terry Pratchett")
        filterChain.doFilter(request, response)
    }
}

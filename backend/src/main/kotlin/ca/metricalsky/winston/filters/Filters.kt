package ca.metricalsky.winston.filters

import org.springframework.core.Ordered

object Filters {
    const val REQUEST_ID = Ordered.HIGHEST_PRECEDENCE
    const val CLACKS_OVERHEAD = REQUEST_ID + 1
}

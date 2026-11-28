package ca.metricalsky.winston.convert.event

import ca.metricalsky.winston.api.model.Event
import ca.metricalsky.winston.api.model.PullOperation
import ca.metricalsky.winston.api.model.PullResults
import ca.metricalsky.winston.api.model.PullResultsEvent
import ca.metricalsky.winston.domain.PullOperationContext
import org.springframework.context.annotation.Lazy
import org.springframework.core.convert.ConversionService
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class PullOperationContextToEventConverter(
    @Lazy private val conversionService: ConversionService,
) : Converter<PullOperationContext, Event> {

    override fun convert(source: PullOperationContext) = PullResultsEvent().apply {
        eventType = "pull-results"
        operation = conversionService.convert(source.operation, PullOperation::class.java)
        results = PullResults().apply {
            count = source.results?.size ?: 0
            totalCount = source.totalCount
            items = source.results
        }
    }
}

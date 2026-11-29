package ca.metricalsky.winston.convert.event

import ca.metricalsky.winston.api.model.Event
import ca.metricalsky.winston.api.model.PullResults
import ca.metricalsky.winston.api.model.PullResultsEvent
import ca.metricalsky.winston.convert.api.pull.toPullOperation
import ca.metricalsky.winston.domain.PullOperationContext
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class PullOperationContextToEventConverter : Converter<PullOperationContext, Event> {

    override fun convert(source: PullOperationContext) = source.toPullResultsEvent()
}

fun PullOperationContext.toPullResultsEvent() = PullResultsEvent().also {
    it.eventType = "pull-results"
    it.operation = operation?.toPullOperation()
    it.results = PullResults().also {
        it.count = results?.size ?: 0
        it.totalCount = totalCount
        it.items = results
    }
}

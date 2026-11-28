package ca.metricalsky.winston.convert.event

import ca.metricalsky.winston.api.model.Event
import ca.metricalsky.winston.api.model.PullRequest
import ca.metricalsky.winston.api.model.PullRequestEvent
import ca.metricalsky.winston.database.entity.fetch.FetchRequestEntity
import org.springframework.context.annotation.Lazy
import org.springframework.core.convert.ConversionService
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class FetchRequestEntityToEventConverter(
    @Lazy private val conversionService: ConversionService,
) : Converter<FetchRequestEntity, Event> {

    override fun convert(source: FetchRequestEntity) = PullRequestEvent().apply {
        eventType = "pull-request"
        request = conversionService.convert(source, PullRequest::class.java)
    }
}

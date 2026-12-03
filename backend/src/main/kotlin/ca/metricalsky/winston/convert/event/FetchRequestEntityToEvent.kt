package ca.metricalsky.winston.convert.event

import ca.metricalsky.winston.api.model.Event
import ca.metricalsky.winston.api.model.PullRequestEvent
import ca.metricalsky.winston.convert.api.pull.toPullRequest
import ca.metricalsky.winston.database.entity.fetch.FetchRequestEntity
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class FetchRequestEntityToEventConverter : Converter<FetchRequestEntity, Event> {

    override fun convert(source: FetchRequestEntity) = source.toPullRequestEvent()
}

fun FetchRequestEntity.toPullRequestEvent() = PullRequestEvent().also {
    it.eventType = "pull-request"
    it.request = toPullRequest()
}

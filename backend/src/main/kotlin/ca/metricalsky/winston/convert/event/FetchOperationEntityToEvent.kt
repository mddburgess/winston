package ca.metricalsky.winston.convert.event

import ca.metricalsky.winston.api.model.Event
import ca.metricalsky.winston.api.model.PullOperationEvent
import ca.metricalsky.winston.convert.api.pull.toPullOperation
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class FetchOperationEntityToEventConverter : Converter<FetchOperationEntity, Event> {

    override fun convert(source: FetchOperationEntity) = source.toPullOperationEvent()
}

fun FetchOperationEntity.toPullOperationEvent() = PullOperationEvent().also {
    it.eventType = "pull-operation"
    it.operation = toPullOperation()
}

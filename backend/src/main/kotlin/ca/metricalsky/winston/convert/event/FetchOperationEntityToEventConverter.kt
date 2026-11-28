package ca.metricalsky.winston.convert.event

import ca.metricalsky.winston.api.model.Event
import ca.metricalsky.winston.api.model.PullOperation
import ca.metricalsky.winston.api.model.PullOperationEvent
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity
import org.springframework.context.annotation.Lazy
import org.springframework.core.convert.ConversionService
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class FetchOperationEntityToEventConverter(
    @Lazy private val conversionService: ConversionService,
) : Converter<FetchOperationEntity, Event> {

    override fun convert(source: FetchOperationEntity) = PullOperationEvent().apply {
        eventType = "pull-operation"
        operation = conversionService.convert(source, PullOperation::class.java)
    }
}

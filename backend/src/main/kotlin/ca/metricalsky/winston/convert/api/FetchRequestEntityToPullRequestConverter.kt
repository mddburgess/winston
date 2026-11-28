package ca.metricalsky.winston.convert.api

import ca.metricalsky.winston.api.model.PullOperation
import ca.metricalsky.winston.api.model.PullRequest
import ca.metricalsky.winston.database.entity.fetch.FetchRequestEntity
import org.springframework.context.annotation.Lazy
import org.springframework.core.convert.ConversionService
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class FetchRequestEntityToPullRequestConverter(
    @Lazy private val conversionService: ConversionService,
) : Converter<FetchRequestEntity, PullRequest> {

    override fun convert(source: FetchRequestEntity) = PullRequest().apply {
        id = source.id?.toString()
        status = PullRequest.StatusEnum.valueOf(source.status.name)
        operations = source.operations.map {
            conversionService.convert(it, PullOperation::class.java)
        }
    }
}

package ca.metricalsky.winston.convert.api.pull

import ca.metricalsky.winston.api.model.PullRequest
import ca.metricalsky.winston.database.entity.fetch.FetchRequestEntity
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class FetchRequestEntityToPullRequestConverter : Converter<FetchRequestEntity, PullRequest> {

    override fun convert(source: FetchRequestEntity) = source.toPullRequest()
}

fun FetchRequestEntity.toPullRequest() = PullRequest().also {
    it.id = id?.toString()
    it.status = PullRequest.StatusEnum.valueOf(status.name)
    it.operations = operations.map { it.toPullOperation() }
}

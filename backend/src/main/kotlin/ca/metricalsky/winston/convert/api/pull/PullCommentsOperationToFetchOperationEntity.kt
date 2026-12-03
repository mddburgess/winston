package ca.metricalsky.winston.convert.api.pull

import ca.metricalsky.winston.api.model.PullCommentsOperation
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class PullCommentsOperationToFetchOperationEntityConverter: Converter<PullCommentsOperation, FetchOperationEntity> {

    override fun convert(source: PullCommentsOperation) = source.toFetchOperationEntity()
}

fun PullCommentsOperation.toFetchOperationEntity() = FetchOperationEntity(
    operationType = FetchOperationEntity.Type.COMMENTS,
    objectId = videoId,
)

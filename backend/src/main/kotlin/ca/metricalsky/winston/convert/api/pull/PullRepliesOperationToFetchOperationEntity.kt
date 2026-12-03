package ca.metricalsky.winston.convert.api.pull

import ca.metricalsky.winston.api.model.PullRepliesOperation
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class PullRepliesOperationToFetchOperationEntityConverter: Converter<PullRepliesOperation, FetchOperationEntity> {

    override fun convert(source: PullRepliesOperation) = source.toFetchOperationEntity()
}

fun PullRepliesOperation.toFetchOperationEntity() = FetchOperationEntity(
    operationType = FetchOperationEntity.Type.REPLIES,
    objectId = when {
        commentId.isNullOrBlank() -> videoId.orEmpty()
        else -> commentId
    },
    mode = when {
        commentId.isNullOrBlank() -> "FOR_VIDEO"
        else -> "FOR_COMMENT"
    },
)

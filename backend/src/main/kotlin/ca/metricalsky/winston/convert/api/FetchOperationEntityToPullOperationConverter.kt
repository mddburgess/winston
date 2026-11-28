package ca.metricalsky.winston.convert.api

import ca.metricalsky.winston.api.model.PullChannelOperation
import ca.metricalsky.winston.api.model.PullCommentsOperation
import ca.metricalsky.winston.api.model.PullOperation
import ca.metricalsky.winston.api.model.PullRepliesOperation
import ca.metricalsky.winston.api.model.PullVideosOperation
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity.Type.CHANNELS
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity.Type.COMMENTS
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity.Type.REPLIES
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity.Type.VIDEOS
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class FetchOperationEntityToPullOperationConverter : Converter<FetchOperationEntity, PullOperation> {

    override fun convert(source: FetchOperationEntity) = when (source.operationType) {
        CHANNELS -> convertChannel(source)
        VIDEOS -> convertVideos(source)
        COMMENTS -> convertComments(source)
        REPLIES -> convertReplies(source)
    }

    private fun convertChannel(source: FetchOperationEntity) = PullChannelOperation().apply {
        commonProperties(source)
        pull = "channel"
        channelHandle = source.objectId
    }

    private fun convertVideos(source: FetchOperationEntity) = PullVideosOperation().apply {
        commonProperties(source)
        pull = "videos"
        channelHandle = source.objectId
        range = source.mode?.let { PullVideosOperation.RangeEnum.valueOf(it) }
    }

    private fun convertComments(source: FetchOperationEntity) = PullCommentsOperation().apply {
        commonProperties(source)
        pull = "comments"
        videoId = source.objectId
    }

    private fun convertReplies(source: FetchOperationEntity) = PullRepliesOperation().apply {
        commonProperties(source)
        pull = "replies"
        when (source.mode) {
            "FOR_VIDEO" -> videoId = source.objectId
            "FOR_COMMENT" -> commentId = source.objectId
        }
    }

    private fun PullOperation.commonProperties(source: FetchOperationEntity) {
        id = source.id?.toString()
        status = PullOperation.StatusEnum.valueOf(source.status.name)
    }
}

package ca.metricalsky.winston.convert.api

import ca.metricalsky.winston.api.model.Channel
import ca.metricalsky.winston.api.model.ChannelProperties
import ca.metricalsky.winston.api.model.ChannelStatistics
import ca.metricalsky.winston.database.entity.channel.ChannelEntity
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component
import java.net.URI

@Component
class ChannelEntityToChannelConverter : Converter<ChannelEntity, Channel> {

    override fun convert(source: ChannelEntity) = Channel().apply {
        statistics = ChannelStatistics().apply {
            videoCount = source.videoCount ?: 0
            viewCount = source.viewCount ?: 0
            subscriberCount = source.subscriberCount ?: 0
        }
        handle = source.customUrl
        thumbnailUrl = when (source.thumbnailUrl) {
            null -> null
            else -> "/api/v1/channels/${source.id}/thumbnail"
        }
        id = source.id
        title = source.title
        description = source.description
        properties = ChannelProperties().apply {
            archived = source.properties?.archived ?: false
        }
        topics = source.topics.map { URI.create(it) }.toList()
        keywords = source.keywords.toList()
        publishedAt = source.publishedAt
        lastFetchedAt = source.lastFetchedAt
        uploadsPlaylistId = source.uploadsPlaylistId
    }
}

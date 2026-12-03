package ca.metricalsky.winston.convert.api.channels

import ca.metricalsky.winston.api.model.Channel
import ca.metricalsky.winston.api.model.ChannelProperties
import ca.metricalsky.winston.api.model.ChannelStatistics
import ca.metricalsky.winston.database.entity.channel.ChannelEntity
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component
import java.net.URI

@Component
class ChannelEntityToChannelConverter : Converter<ChannelEntity, Channel> {

    override fun convert(source: ChannelEntity) = source.toChannel()
}

fun ChannelEntity.toChannel() = Channel().also {
    it.statistics = ChannelStatistics().also {
        it.videoCount = videoCount ?: 0
        it.viewCount = viewCount ?: 0
        it.subscriberCount = subscriberCount ?: 0
    }
    it.handle = customUrl
    it.thumbnailUrl = when (thumbnailUrl) {
        null -> null
        else -> "/api/v1/channels/${id}/thumbnail"
    }
    it.id = id
    it.title = title
    it.description = description
    it.properties = ChannelProperties().also {
        it.archived = properties?.archived ?: false
    }
    it.topics = topics.map { URI.create(it) }.toList()
    it.keywords = keywords.toList()
    it.publishedAt = publishedAt
    it.lastFetchedAt = lastFetchedAt
    it.uploadsPlaylistId = uploadsPlaylistId
}

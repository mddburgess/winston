package ca.metricalsky.winston.convert.youtube

import ca.metricalsky.winston.database.entity.channel.ChannelEntity
import com.google.api.services.youtube.model.Channel
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component
import kotlin.collections.orEmpty
import kotlin.collections.toMutableSet
import kotlin.sequences.toMutableSet

@Component
class ChannelToChannelEntityConverter : Converter<Channel, ChannelEntity> {

    override fun convert(source: Channel) = source.toChannelEntity()
}

fun Channel.toChannelEntity() = ChannelEntity(
    id = id,
    title = snippet?.title,
    description = snippet?.description,
    customUrl = snippet?.customUrl,
    thumbnailUrl = snippet?.thumbnails?.high?.url,
    uploadsPlaylistId = contentDetails?.relatedPlaylists?.uploads,
    videoCount = statistics?.videoCount?.toLong(),
    viewCount = statistics?.viewCount?.toLong(),
    subscriberCount = statistics?.subscriberCount?.toLong(),
    publishedAt = snippet?.publishedAt?.toOffsetDateTime(),
    topics = topicDetails?.topicCategories.orEmpty().toMutableSet(),
    keywords = convertKeywords(brandingSettings?.channel?.keywords),
)

private fun convertKeywords(keywords: String?) = when (keywords) {
    null -> mutableSetOf()
    else -> Regex("\".+?\"|[^ ]+").findAll(keywords).map { it.value.trimQuotes() }.toMutableSet()
}

private fun String.trimQuotes() = when {
    startsWith('"') && endsWith('"') -> substring(1, length - 1)
    else -> this
}

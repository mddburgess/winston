package ca.metricalsky.winston.convert.api.authors

import ca.metricalsky.winston.api.model.AuthorStatistics
import ca.metricalsky.winston.api.model.VideoStatistics
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class VideoStatisticsListToAuthorStatisticsConverter : Converter<List<VideoStatistics>, AuthorStatistics> {

    override fun convert(source: List<VideoStatistics>) = source.toAuthorStatistics()
}

fun List<VideoStatistics>.toAuthorStatistics() = AuthorStatistics().also {
    it.channelCount = distinctBy { it.channelId }.count().toLong()
    it.videoCount = distinctBy { it.videoId }.count().toLong()
    it.commentCount = sumOf { it.commentCount }
    it.replyCount = sumOf { it.replyCount }
}

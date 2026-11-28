package ca.metricalsky.winston.convert.api

import ca.metricalsky.winston.api.model.AuthorStatistics
import ca.metricalsky.winston.api.model.VideoStatistics
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class VideoStatisticsListToAuthorStatisticsConverter : Converter<List<VideoStatistics>, AuthorStatistics> {

    override fun convert(source: List<VideoStatistics>) = AuthorStatistics().apply {
        channelCount = source.distinctBy { it.channelId }.count().toLong()
        videoCount = source.distinctBy { it.videoId }.count().toLong()
        commentCount = source.sumOf { it.commentCount }
        replyCount = source.sumOf { it.replyCount }
    }
}

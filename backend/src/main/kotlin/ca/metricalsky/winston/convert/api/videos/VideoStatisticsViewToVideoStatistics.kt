package ca.metricalsky.winston.convert.api.videos

import ca.metricalsky.winston.api.model.VideoStatistics
import ca.metricalsky.winston.database.view.VideoStatisticsView
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class VideoStatisticsViewToVideoStatisticsConverter: Converter<VideoStatisticsView, VideoStatistics> {

    override fun convert(source: VideoStatisticsView) = source.toVideoStatistics()
}

fun VideoStatisticsView.toVideoStatistics() = VideoStatistics().also {
    it.channelId = getChannelId()
    it.videoId = getVideoId()
    it.commentCount = getCommentCount()
    it.replyCount = getReplyCount()
    it.lastCommentedAt = getLastCommentedAt()
}

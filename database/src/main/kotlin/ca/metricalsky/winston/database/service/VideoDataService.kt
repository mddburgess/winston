package ca.metricalsky.winston.database.service

import ca.metricalsky.winston.database.entity.video.VideoEntity
import ca.metricalsky.winston.database.repository.video.VideoRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class VideoDataService(
    private val videoRepository: VideoRepository,
) {
    fun countAllVideosByChannelId(): Map<String, Int> =
        videoRepository.countAllGroupByChannelId()
            .associate { it.channelId to it.videos }
            .withDefault { 0 }

    fun countVideosByChannelId(channelId: String): Int =
        videoRepository.countByChannelId(channelId)

    fun getVideoById(id: String): VideoEntity? =
        videoRepository.findById(id).orElse(null)
}

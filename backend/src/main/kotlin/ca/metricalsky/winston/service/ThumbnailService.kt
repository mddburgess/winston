package ca.metricalsky.winston.service

import ca.metricalsky.winston.client.ThumbnailClient
import ca.metricalsky.winston.database.entity.ThumbnailEntity
import ca.metricalsky.winston.database.repository.ThumbnailRepository
import ca.metricalsky.winston.database.view.ThumbnailLookupView
import ca.metricalsky.winston.exception.ErrorCode
import ca.metricalsky.winston.exception.WinstonException
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class ThumbnailService(
    private val thumbnailClient: ThumbnailClient,
    private val thumbnailRepository: ThumbnailRepository,
) {

    private val log = KotlinLogging.logger {}

    fun getChannelThumbnail(channelId: String): ByteArray {
        val lookup = thumbnailRepository.lookupByChannelId(channelId)
            ?: throw WinstonException(ErrorCode.CHANNEL_NOT_FOUND)
        return getOrFetchThumbnail(channelId, lookup)
    }

    fun getVideoThumbnail(videoId: String): ByteArray {
        val lookup = thumbnailRepository.lookupByVideoId(videoId)
            ?: throw WinstonException(ErrorCode.VIDEO_NOT_FOUND)
        return getOrFetchThumbnail(videoId, lookup)
    }

    fun getAuthorThumbnail(authorId: String): ByteArray {
        val lookup = thumbnailRepository.lookupByAuthorId(authorId)
            ?: throw WinstonException(ErrorCode.AUTHOR_NOT_FOUND)
        return getOrFetchThumbnail(authorId, lookup)
    }

    private fun getOrFetchThumbnail(id: String, lookup: ThumbnailLookupView): ByteArray {
        val cachedThumbnail = lookup.getThumbnail()
        return when {
            cachedThumbnail == null -> {
                log.info { "No cached thumbnail found for ID '${id}', fetching" }
                fetchAndSaveThumbnail(id, lookup.getThumbnailUrl())
                    ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
            }

            cachedThumbnail.url != lookup.getThumbnailUrl() -> {
                log.info { "Cached thumbnail for ID '${id}' is out of date, re-fetching" }
                fetchAndSaveThumbnail(id, lookup.getThumbnailUrl()) ?: cachedThumbnail.image
            }

            else -> {
                log.info { "Found cached thumbnail for ID '${id}'" }
                cachedThumbnail.image
            }
        }
    }

    private fun fetchAndSaveThumbnail(id: String, thumbnailUrl: String) =
        thumbnailClient.getThumbnailFromUrl(thumbnailUrl)?.also {
            thumbnailRepository.save(ThumbnailEntity(id = id, url = thumbnailUrl, image = it))
        }
}

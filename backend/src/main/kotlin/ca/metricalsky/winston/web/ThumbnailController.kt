package ca.metricalsky.winston.web

import ca.metricalsky.winston.api.ThumbnailsApi
import ca.metricalsky.winston.service.ThumbnailService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController

@RestController
class ThumbnailController(
    private val thumbnailService: ThumbnailService,
) : ThumbnailsApi {

    override fun getAuthorThumbnail(authorId: String): ResponseEntity<ByteArray> {
        val thumbnail = thumbnailService.getAuthorThumbnail(authorId)
        return ResponseEntity.ok(thumbnail)
    }

    override fun getChannelThumbnail(channelId: String): ResponseEntity<ByteArray> {
        val thumbnail = thumbnailService.getChannelThumbnail(channelId)
        return ResponseEntity.ok(thumbnail)
    }

    override fun getVideoThumbnail(videoId: String): ResponseEntity<ByteArray> {
        val thumbnail = thumbnailService.getVideoThumbnail(videoId)
        return ResponseEntity.ok(thumbnail)
    }
}

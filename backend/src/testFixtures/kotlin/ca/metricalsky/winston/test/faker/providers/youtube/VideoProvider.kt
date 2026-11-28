package ca.metricalsky.winston.test.faker.providers.youtube

import ca.metricalsky.winston.test.faker.WinstonFaker
import com.google.api.client.util.DateTime
import com.google.api.services.youtube.model.ContentRating
import com.google.api.services.youtube.model.Thumbnail
import com.google.api.services.youtube.model.ThumbnailDetails
import com.google.api.services.youtube.model.Video
import com.google.api.services.youtube.model.VideoContentDetails
import com.google.api.services.youtube.model.VideoSnippet
import com.google.api.services.youtube.model.VideoStatus
import net.datafaker.providers.base.AbstractProvider

class VideoProvider(faker: WinstonFaker) : AbstractProvider<WinstonFaker>(faker) {

    fun id(): String = faker.regexify("[A-Za-z0-9_-]{11}")

    fun minimalObject() = Video().apply {
        id = id()
    }

    fun completeObject() = Video().apply {
        id = id()
        snippet = VideoSnippet().apply {
            title = faker.massEffect().planet()
            description = faker.massEffect().quote()
            thumbnails = ThumbnailDetails().apply {
                high = Thumbnail().apply {
                    url = faker.internet().url()
                }
            }
            publishedAt = DateTime.parseRfc3339("2025-01-01T00:00:00Z")
        }
        status = VideoStatus().apply {
            privacyStatus = "public"
        }
        contentDetails = VideoContentDetails().apply {
            contentRating = ContentRating().apply {
                catvRating = "catvG"
            }
        }
    }
}

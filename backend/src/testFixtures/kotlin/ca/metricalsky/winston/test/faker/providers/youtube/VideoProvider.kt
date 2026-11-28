package ca.metricalsky.winston.test.faker.providers.youtube

import ca.metricalsky.winston.test.faker.WinstonFaker
import com.google.api.client.util.DateTime
import com.google.api.services.youtube.model.ContentRating
import com.google.api.services.youtube.model.GeoPoint
import com.google.api.services.youtube.model.Thumbnail
import com.google.api.services.youtube.model.ThumbnailDetails
import com.google.api.services.youtube.model.Video
import com.google.api.services.youtube.model.VideoContentDetails
import com.google.api.services.youtube.model.VideoLiveStreamingDetails
import com.google.api.services.youtube.model.VideoPaidProductPlacementDetails
import com.google.api.services.youtube.model.VideoRecordingDetails
import com.google.api.services.youtube.model.VideoSnippet
import com.google.api.services.youtube.model.VideoStatistics
import com.google.api.services.youtube.model.VideoStatus
import com.google.api.services.youtube.model.VideoTopicDetails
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
            categoryId = "category"
            tags = listOf("tag")
        }
        topicDetails = VideoTopicDetails().apply {
            topicCategories = listOf("topic")
        }
        status = VideoStatus().apply {
            privacyStatus = "public"
            madeForKids = faker.bool().bool()
            containsSyntheticMedia = faker.bool().bool()
        }
        contentDetails = VideoContentDetails().apply {
            duration = "PT5M"
            contentRating = ContentRating().apply {
                catvRating = "catvG"
            }
            recordingDetails = VideoRecordingDetails().apply {
                recordingDate = DateTime.parseRfc3339("2025-01-01T00:00:00Z")
                locationDescription = faker.massEffect().quote()
                location = GeoPoint().apply {
                    latitude = faker.number().numberBetween(-90.0, 90.0)
                    longitude = faker.number().numberBetween(-180.0, 180.0)
                    altitude = faker.number().numberBetween(0.0, 1000.0)
                }
            }
        }
        paidProductPlacementDetails = VideoPaidProductPlacementDetails().apply {
            hasPaidProductPlacement = faker.bool().bool()
        }
        liveStreamingDetails = VideoLiveStreamingDetails().apply {
            actualStartTime = DateTime.parseRfc3339("2025-01-01T00:00:00Z")
        }
        statistics = VideoStatistics().apply {
            viewCount = faker.number().numberBetween(0, 10_000).toBigInteger()
            likeCount = faker.number().numberBetween(0, 10_000).toBigInteger()
            commentCount = faker.number().numberBetween(0, 100).toBigInteger()
        }
    }
}

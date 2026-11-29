package ca.metricalsky.winston.convert.youtube

import ca.metricalsky.winston.convert.common.toDuration
import ca.metricalsky.winston.database.entity.video.VideoContentRatingEntity
import ca.metricalsky.winston.database.entity.video.VideoDetailsEntity
import ca.metricalsky.winston.database.entity.video.VideoDetailsEntity.Visibility
import ca.metricalsky.winston.database.entity.video.VideoEntity
import ca.metricalsky.winston.database.entity.video.VideoRecordingLocationEntity
import ca.metricalsky.winston.database.entity.video.VideoRestrictionEntity
import ca.metricalsky.winston.database.entity.video.VideoRestrictionEntity.Restriction
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper
import com.google.api.services.youtube.model.Video
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class VideoToVideoEntityConverter : Converter<Video, VideoEntity> {

    override fun convert(source: Video) = source.toVideoEntity()
}

fun Video.toVideoEntity() = VideoEntity(
    id = id,
    channelId = snippet?.channelId,
    title = snippet?.title,
    description = snippet?.description,
    thumbnailUrl = snippet?.thumbnails?.high?.url,
    publishedAt = snippet?.publishedAt?.toOffsetDateTime(),
).also {
    it.details = details
}

private val Video.details: VideoDetailsEntity
    get() = VideoDetailsEntity(
        videoId = id,
        visibility = status?.privacyStatus?.let { Visibility.valueOf(it.uppercase()) },
        duration = contentDetails?.duration?.toDuration(),
        category = snippet?.categoryId,
        topics = topicDetails?.topicCategories.orEmpty().toMutableSet(),
        tags = snippet?.tags.orEmpty().toMutableSet(),
        restrictions = restrictions,
        contentRatings = contentRatings,
        madeForKids = status?.madeForKids,
        containsSyntheticMedia = status?.containsSyntheticMedia,
        hasPaidProductPlacement = paidProductPlacementDetails?.hasPaidProductPlacement,
        recordingLocation = recordingLocation,
        recordedAt = recordingDetails?.recordingDate?.toOffsetDateTime(),
        liveStreamedAt = liveStreamingDetails?.actualStartTime?.toOffsetDateTime(),
        viewCount = statistics?.viewCount?.longValueExact(),
        likeCount = statistics?.likeCount?.longValueExact(),
        commentCount = statistics?.commentCount?.longValueExact(),
    )

private val Video.restrictions: MutableList<VideoRestrictionEntity>
    get() = when {
        contentDetails?.regionRestriction == null -> mutableListOf()
        else -> when {
            contentDetails.regionRestriction.allowed.isNullOrEmpty() -> {
                contentDetails.regionRestriction.blocked?.map {
                    VideoRestrictionEntity(
                        videoId = id,
                        restriction = Restriction.BLOCKED,
                        country = it,
                    )
                }.orEmpty().toMutableList()
            }

            else -> {
                contentDetails.regionRestriction.allowed.map {
                    VideoRestrictionEntity(
                        videoId = id,
                        restriction = Restriction.ALLOWED,
                        country = it,
                    )
                }.toMutableList()
            }
        }
    }

private val Video.contentRatings: MutableList<VideoContentRatingEntity>
    get() = when {
        contentDetails?.contentRating == null -> mutableListOf()
        else -> {
            val contentRatings: JsonNode = ObjectMapper().valueToTree(contentDetails.contentRating)
            contentRatings.fieldNames().asSequence().filter {
                it.endsWith("Rating") && contentRatings[it] != null
            }.map {
                VideoContentRatingEntity(
                    videoId = id,
                    authority = it.substring(0, it.indexOf("Rating")),
                    rating = contentRatings[it].textValue()
                )
            }.toMutableList()
        }
    }

private val Video.recordingLocation: VideoRecordingLocationEntity?
    get() = when {
        recordingDetails?.location?.latitude == null -> null
        recordingDetails?.location?.longitude == null -> null
        else -> VideoRecordingLocationEntity(
            videoId = id,
            description = recordingDetails.locationDescription,
            latitude = recordingDetails.location.latitude,
            longitude = recordingDetails.location.longitude,
            altitude = recordingDetails.location.altitude,
        )
    }

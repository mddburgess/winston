package ca.metricalsky.winston.convert.youtube

import ca.metricalsky.winston.database.entity.video.VideoDetailsEntity.Visibility
import ca.metricalsky.winston.database.entity.video.VideoRestrictionEntity.Restriction
import ca.metricalsky.winston.test.faker.WinstonFaker
import com.google.api.services.youtube.model.ThumbnailDetails
import com.google.api.services.youtube.model.VideoContentDetails
import com.google.api.services.youtube.model.VideoContentDetailsRegionRestriction
import com.google.api.services.youtube.model.VideoLiveStreamingDetails
import com.google.api.services.youtube.model.VideoRecordingDetails
import com.google.api.services.youtube.model.VideoSnippet
import com.google.api.services.youtube.model.VideoStatistics
import com.google.api.services.youtube.model.VideoStatus
import com.google.api.services.youtube.model.VideoTopicDetails
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.collections.shouldContainExactlyInAnyOrder
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe

class VideoToVideoEntityTest : WordSpec({

    val faker = WinstonFaker()

    "Video.toVideoEntity()" should {

        "convert a minimal object" {
            val video = faker.youtube().video().minimalObject()

            video.toVideoEntity() shouldNotBeNull {
                id shouldBe video.id
                channelId shouldBe null
                title shouldBe null
                description shouldBe null
                thumbnailUrl shouldBe null
                publishedAt shouldBe null
                lastFetchedAt shouldBe null
                details shouldNotBeNull {
                    videoId shouldBe video.id
                    visibility shouldBe null
                    duration shouldBe null
                    category shouldBe null
                    topics shouldBe emptySet()
                    tags shouldBe emptySet()
                    restrictions shouldBe emptyList()
                    contentRatings shouldBe emptyList()
                    madeForKids shouldBe null
                    containsSyntheticMedia shouldBe null
                    hasPaidProductPlacement shouldBe null
                    recordingLocation shouldBe null
                    recordedAt shouldBe null
                    liveStreamedAt shouldBe null
                    viewCount shouldBe null
                    likeCount shouldBe null
                    commentCount shouldBe null
                }
                comments shouldBe null
            }
        }

        "convert a complete object" {
            val video = faker.youtube().video().completeObject()

            video.toVideoEntity() shouldNotBeNull {
                id shouldBe video.id
                channelId shouldBe video.snippet.channelId
                title shouldBe video.snippet.title
                description shouldBe video.snippet.description
                thumbnailUrl shouldBe video.snippet.thumbnails.high.url
                publishedAt shouldNotBe null
                lastFetchedAt shouldBe null
                details shouldNotBeNull {
                    videoId shouldBe video.id
                    visibility shouldBe Visibility.PUBLIC
                    duration shouldNotBe null
                    category shouldBe video.snippet.categoryId
                    topics shouldContainExactlyInAnyOrder video.topicDetails.topicCategories
                    tags shouldContainExactlyInAnyOrder video.snippet.tags
                    contentRatings.firstOrNull() shouldNotBeNull {
                        videoId shouldBe video.id
                        authority shouldBe "catv"
                        rating shouldBe "catvG"
                    }
                    madeForKids shouldBe video.status.madeForKids
                    containsSyntheticMedia shouldBe video.status.containsSyntheticMedia
                    hasPaidProductPlacement shouldBe video.paidProductPlacementDetails.hasPaidProductPlacement
                    recordingLocation shouldNotBeNull {
                        description shouldBe video.recordingDetails.locationDescription
                        latitude shouldBe video.recordingDetails.location.latitude
                        longitude shouldBe video.recordingDetails.location.longitude
                        altitude shouldBe video.recordingDetails.location.altitude
                    }
                    recordedAt shouldNotBe null
                    liveStreamedAt shouldNotBe null
                    viewCount shouldBe video.statistics.viewCount.longValueExact()
                    likeCount shouldBe video.statistics.likeCount.longValueExact()
                    commentCount shouldBe video.statistics.commentCount.longValueExact()
                }
                comments shouldBe null
            }
        }

        "handle an allowlist restriction" {
            val video = faker.youtube().video().minimalObject().apply {
                contentDetails = VideoContentDetails().apply {
                    regionRestriction = VideoContentDetailsRegionRestriction().apply {
                        allowed = listOf("CA")
                    }
                }
            }

            video.toVideoEntity() shouldNotBeNull {
                details shouldNotBeNull {
                    restrictions.firstOrNull() shouldNotBeNull {
                        videoId shouldBe video.id
                        restriction shouldBe Restriction.ALLOWED
                        country shouldBe "CA"
                    }
                }
            }
        }

        "handle a blocklist restriction" {
            val video = faker.youtube().video().minimalObject().apply {
                contentDetails = VideoContentDetails().apply {
                    regionRestriction = VideoContentDetailsRegionRestriction().apply {
                        blocked = listOf("US")
                    }
                }
            }

            video.toVideoEntity() shouldNotBeNull {
                details shouldNotBeNull {
                    restrictions.firstOrNull() shouldNotBeNull {
                        videoId shouldBe video.id
                        restriction shouldBe Restriction.BLOCKED
                        country shouldBe "US"
                    }
                }
            }
        }

        "handle an empty content details" {
            val video = faker.youtube().video().minimalObject().apply {
                contentDetails = VideoContentDetails()
            }

            video.toVideoEntity() shouldNotBeNull {
                details shouldNotBeNull {
                    duration shouldBe null
                }
            }
        }

        "handle an empty live streaming details" {
            val video = faker.youtube().video().minimalObject().apply {
                liveStreamingDetails = VideoLiveStreamingDetails()
            }

            video.toVideoEntity() shouldNotBeNull {
                details shouldNotBeNull {
                    liveStreamedAt shouldBe null
                }
            }
        }

        "handle an empty recording details" {
            val video = faker.youtube().video().minimalObject().apply {
                recordingDetails = VideoRecordingDetails()
            }

            video.toVideoEntity() shouldNotBeNull {
                details shouldNotBeNull {
                    recordingLocation shouldBe null
                    recordedAt shouldBe null
                }
            }
        }

        "handle an empty snippet" {
            val video = faker.youtube().video().minimalObject().apply {
                snippet = VideoSnippet()
            }

            video.toVideoEntity() shouldNotBeNull {
                thumbnailUrl shouldBe null
                publishedAt shouldBe null
                details shouldNotBeNull {
                    tags shouldBe emptySet()
                }
            }
        }

        "handle an empty statistics" {
            val video = faker.youtube().video().minimalObject().apply {
                statistics = VideoStatistics()
            }

            video.toVideoEntity() shouldNotBeNull {
                details shouldNotBeNull {
                    viewCount shouldBe null
                    likeCount shouldBe null
                    commentCount shouldBe null
                }
            }
        }

        "handle an empty status" {
            val video = faker.youtube().video().minimalObject().apply {
                status = VideoStatus()
            }

            video.toVideoEntity() shouldNotBeNull {
                details shouldNotBeNull {
                    visibility shouldBe null
                    madeForKids shouldBe null
                    containsSyntheticMedia shouldBe null
                }
            }
        }

        "handle an empty thumbnail" {
            val video = faker.youtube().video().minimalObject().apply {
                snippet = VideoSnippet().apply {
                    thumbnails = ThumbnailDetails()
                }
            }

            video.toVideoEntity() shouldNotBeNull {
                thumbnailUrl shouldBe null
            }
        }

        "handle an empty topic details" {
            val video = faker.youtube().video().minimalObject().apply {
                topicDetails = VideoTopicDetails()
            }

            video.toVideoEntity() shouldNotBeNull {
                details shouldNotBeNull {
                    topics shouldBe emptySet()
                }
            }
        }
    }
})

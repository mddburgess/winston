package ca.metricalsky.winston.convert.youtube

import ca.metricalsky.winston.database.entity.video.VideoDetailsEntity.Visibility
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe

class VideoToVideoEntityTest: WordSpec({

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
                    contentRatings.firstOrNull() shouldNotBeNull {
                        videoId shouldBe video.id
                        authority shouldBe "catv"
                        rating shouldBe "catvG"
                    }
                }
                comments shouldBe null
            }
        }
    }
})

package ca.metricalsky.winston.convert.api.authors

import ca.metricalsky.winston.api.model.VideoStatistics
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe

class VideoStatisticsListToAuthorStatisticsTest : WordSpec({

    "List<VideoStatistics>.toAuthorStatistics()" should {

        "convert a list" {
            val videoStatisticsList = listOf(
                VideoStatistics().apply {
                    channelId = "channel1"
                    videoId = "video1"
                    commentCount = 1
                    replyCount = 10
                },
                VideoStatistics().apply {
                    channelId = "channel1"
                    videoId = "video2"
                    commentCount = 2
                    replyCount = 20
                }
            )

            videoStatisticsList.toAuthorStatistics() shouldNotBeNull {
                channelCount shouldBe 1
                videoCount shouldBe 2
                commentCount shouldBe 3
                replyCount shouldBe 30
            }
        }
    }
})

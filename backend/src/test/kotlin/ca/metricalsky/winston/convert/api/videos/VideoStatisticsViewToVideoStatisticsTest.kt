package ca.metricalsky.winston.convert.api.videos

import ca.metricalsky.winston.database.view.VideoStatisticsView
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldNotBe
import io.mockk.every
import io.mockk.mockk
import java.time.ZoneOffset
import java.util.concurrent.TimeUnit

class VideoStatisticsViewToVideoStatisticsTest : WordSpec({

    val faker = WinstonFaker()

    "VideoStatisticsView.toVideoStatistics()" should {

        "convert a view" {
            val videoStatisticsView = mockk<VideoStatisticsView> {
                every { getChannelId() } returns faker.youtube().channel().id()
                every { getVideoId() } returns faker.youtube().video().id()
                every { getCommentCount() } returns faker.number().numberBetween(0L, 10_000L)
                every { getReplyCount() } returns faker.number().numberBetween(0L, 10_000L)
                every { getLastCommentedAt() } returns faker.timeAndDate().past(7, TimeUnit.DAYS)
                    .atOffset(ZoneOffset.UTC)
            }

            videoStatisticsView.toVideoStatistics() shouldNotBeNull {
                channelId shouldNotBe null
                videoId shouldNotBe null
                commentCount shouldNotBe null
                replyCount shouldNotBe null
                lastCommentedAt shouldNotBe null
            }
        }
    }
})

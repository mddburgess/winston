package ca.metricalsky.winston.database.service

import ca.metricalsky.winston.database.repository.video.VideoRepository
import ca.metricalsky.winston.database.test.faker.DatabaseFaker
import ca.metricalsky.winston.database.view.VideoCountView
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk
import java.util.Optional

class VideoDataServiceTest : WordSpec({

    val faker = DatabaseFaker()

    val videoRepository = mockk<VideoRepository>()
    val videoDataService = VideoDataService(videoRepository)

    "countAllVideosByChannelId()" should {

        "count all videos by channel ID" {
            var videoCount = mockk<VideoCountView> {
                every { channelId } returns "channelId"
                every { videos } returns 1
            }
            every { videoRepository.countAllGroupByChannelId() } returns listOf(videoCount)

            videoDataService.countAllVideosByChannelId() shouldNotBeNull {
                getValue("channelId") shouldBe 1
                getValue("default") shouldBe 0
            }
        }
    }

    "countVideosByChannelId()" should {

        "return the count from the repository" {
            val channelId = faker.channel().id()
            val videoCount = faker.number().numberBetween(0, 100)
            every { videoRepository.countByChannelId(channelId) } returns videoCount

            videoDataService.countVideosByChannelId(channelId) shouldBe videoCount
        }
    }

    "getVideoById()" should {

        "return a channel from the repository" {
            val videoId = faker.video().id()
            val video = faker.video().minimalEntity()
            every { videoRepository.findById(videoId) } returns Optional.of(video)

            videoDataService.getVideoById(videoId) shouldBe video
        }

        "return null when the repository returns an empty Optional" {
            val videoId = faker.video().id()
            every { videoRepository.findById(videoId) } returns Optional.empty()

            videoDataService.getVideoById(videoId) shouldBe null
        }
    }
})

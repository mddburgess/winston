package ca.metricalsky.winston.database.service

import ca.metricalsky.winston.database.repository.video.VideoRepository
import ca.metricalsky.winston.database.test.faker.DatabaseFaker
import ca.metricalsky.winston.database.view.ChannelVideoView
import ca.metricalsky.winston.database.view.VideoCountView
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk
import org.springframework.data.domain.PageRequest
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

    "getVideosByAuthorHandle()" should {

        "return a list of channel video views from the repository" {
            val authorHandle = faker.author().handle()
            val channelVideoView = mockk<ChannelVideoView>()
            every { videoRepository.findAllChannelVideosByAuthorDisplayName(authorHandle) } returns listOf(
                channelVideoView
            )

            videoDataService.getVideosByAuthorHandle(authorHandle) shouldBe listOf(channelVideoView)
        }

        "return an empty list when the repository returns an empty list" {
            val authorHandle = faker.author().handle()
            every { videoRepository.findAllChannelVideosByAuthorDisplayName(authorHandle) } returns emptyList()

            videoDataService.getVideosByAuthorHandle(authorHandle) shouldBe emptyList()
        }
    }

    "getVideoPageByChannelId()" should {

        "return a list of channels from the repository" {
            val channelId = faker.channel().id()
            val video = faker.video().minimalEntity()
            every { videoRepository.findPageByChannelId(channelId, any()) } returns listOf(video)

            videoDataService.getVideosPageByChannelId(channelId, PageRequest.ofSize(10)) shouldBe listOf(video)
        }

        "return an empty list when the repository returns an empty list" {
            val channelId = faker.channel().id()
            every { videoRepository.findPageByChannelId(channelId, any()) } returns emptyList()

            videoDataService.getVideosPageByChannelId(channelId, PageRequest.ofSize(10)) shouldBe emptyList()
        }
    }
})

package ca.metricalsky.winston.database.service

import ca.metricalsky.winston.database.repository.channel.ChannelRepository
import ca.metricalsky.winston.database.test.faker.DatabaseFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk
import java.util.Optional

class ChannelDataServiceTest : WordSpec({

    val faker = DatabaseFaker()

    val channelRepository = mockk<ChannelRepository>()
    val channelDataService = ChannelDataService(channelRepository)

    "getAllChannels()" should {

        "find all channels when includeArchived is true" {
            val channel = faker.channel().minimalEntity()
            every { channelRepository.findAll() } returns listOf(channel)

            channelDataService.getAllChannels(true) shouldBe listOf(channel)
        }

        "find unarchived channels when includeArchived is false" {
            val channel = faker.channel().minimalEntity()
            every { channelRepository.findAllUnarchived() } returns listOf(channel)

            channelDataService.getAllChannels(false) shouldBe listOf(channel)
        }
    }

    "getChannelByHandle" should {

        "return a channel from the repository" {
            val handle = faker.channel().handle()
            val channel = faker.channel().minimalEntity()
            every { channelRepository.findByCustomUrl(any()) } returns Optional.of(channel)

            channelDataService.getChannelByHandle(handle) shouldBe channel
        }

        "return null when the repository returns an empty Optional" {
            val handle = faker.channel().handle()
            every { channelRepository.findByCustomUrl(any()) } returns Optional.empty()

            channelDataService.getChannelByHandle(handle) shouldBe null
        }
    }
})

package ca.metricalsky.winston.convert.api.channels

import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.collections.shouldContainExactlyInAnyOrder
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe

class ChannelEntityToChannelTest : WordSpec({

    val faker = WinstonFaker()

    "ChannelEntity.toChannel()" should {

        "convert a minimal object" {
            val channelEntity = faker.database().channel().minimalEntity()

            channelEntity.toChannel() shouldNotBeNull {
                id shouldBe channelEntity.id
                title shouldBe null
                description shouldBe null
                handle shouldBe null
                thumbnailUrl shouldBe null
                properties shouldNotBeNull {
                    archived shouldBe false
                }
                statistics shouldNotBeNull {
                    videoCount shouldBe 0
                    viewCount shouldBe 0
                    subscriberCount shouldBe 0
                }
                topics shouldBe emptyList()
                keywords shouldBe emptyList()
                videoCount shouldBe null
                publishedAt shouldBe null
                lastFetchedAt shouldNotBe null
            }
        }

        "convert a complete object" {
            val channelEntity = faker.database().channel().completeEntity()

            channelEntity.toChannel() shouldNotBeNull {
                id shouldBe channelEntity.id
                title shouldBe channelEntity.title
                description shouldBe channelEntity.description
                handle shouldBe channelEntity.customUrl
                thumbnailUrl shouldBe "/api/v1/channels/${channelEntity.id}/thumbnail"
                properties shouldNotBeNull {
                    archived shouldBe false
                }
                statistics shouldNotBeNull {
                    videoCount shouldBe channelEntity.videoCount
                    viewCount shouldBe channelEntity.viewCount
                    subscriberCount shouldBe channelEntity.subscriberCount
                }
                topics shouldNotBeNull {
                    map { it.toString() } shouldContainExactlyInAnyOrder channelEntity.topics
                }
                keywords shouldContainExactlyInAnyOrder channelEntity.keywords
                videoCount shouldBe null
                publishedAt shouldBe channelEntity.publishedAt
                lastFetchedAt shouldBe channelEntity.lastFetchedAt
            }
        }
    }
})

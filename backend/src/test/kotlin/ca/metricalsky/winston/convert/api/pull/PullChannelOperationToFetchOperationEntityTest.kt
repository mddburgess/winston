package ca.metricalsky.winston.convert.api.pull

import ca.metricalsky.winston.api.model.PullChannelOperation
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe

class PullChannelOperationToFetchOperationEntityTest : WordSpec({

    val faker = WinstonFaker()

    "PullChannelOperation.toFetchOperationEntity()" should {

        "convert an operation" {
            val pullChannelOperation = PullChannelOperation().apply {
                channelHandle = faker.youtube().channel().handle()
            }

            pullChannelOperation.toFetchOperationEntity() shouldNotBeNull {
                operationType shouldBe FetchOperationEntity.Type.CHANNELS
                objectId = pullChannelOperation.channelHandle
            }
        }
    }
})

package ca.metricalsky.winston.convert.event

import ca.metricalsky.winston.api.model.PullChannelOperation
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeTypeOf

class FetchOperationEntityToEventTest : WordSpec({

    val faker = WinstonFaker()

    "FetchOperationEntity.toPullOperationEvent()" should {

        "convert an object" {
            val fetchOperation = faker.database().fetchOperation().minimalEntity()

            fetchOperation.toPullOperationEvent() shouldNotBeNull {
                eventType shouldBe "pull-operation"
                operation.shouldBeTypeOf<PullChannelOperation> {
                    it.pull shouldBe "channel"
                    it.channelHandle shouldBe fetchOperation.objectId
                }
            }
        }
    }
})

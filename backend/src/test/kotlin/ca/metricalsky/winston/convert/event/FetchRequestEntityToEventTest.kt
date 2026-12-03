package ca.metricalsky.winston.convert.event

import ca.metricalsky.winston.api.model.PullChannelOperation
import ca.metricalsky.winston.api.model.PullRequest.StatusEnum.ACCEPTED
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeTypeOf

class FetchRequestEntityToEventTest : WordSpec({

    val faker = WinstonFaker()

    "FetchRequestEntity.toPullRequestEvent()" should {

        "convert an object" {
            val fetchRequest = faker.database().fetchRequest().minimalEntity()
            val fetchOperation = faker.database().fetchOperation().channels(fetchRequest)
            fetchRequest.operations += fetchOperation

            fetchRequest.toPullRequestEvent() shouldNotBeNull {
                eventType shouldBe "pull-request"
                request shouldNotBeNull {
                    status shouldBe ACCEPTED
                    operations.firstOrNull().shouldBeTypeOf<PullChannelOperation>() {
                        it.pull shouldBe "channel"
                        it.channelHandle shouldBe fetchOperation.objectId
                    }
                }
            }
        }
    }
})

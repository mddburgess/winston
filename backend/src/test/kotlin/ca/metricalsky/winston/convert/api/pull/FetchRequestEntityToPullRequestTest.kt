package ca.metricalsky.winston.convert.api.pull

import ca.metricalsky.winston.api.model.PullChannelOperation
import ca.metricalsky.winston.api.model.PullOperation
import ca.metricalsky.winston.api.model.PullRequest
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeTypeOf

class FetchRequestEntityToPullRequestTest : WordSpec({

    val faker = WinstonFaker()

    "FetchRequestEntity.toPullRequest()" should {

        "convert an object" {
            val fetchRequest = faker.database().fetchRequest().minimalEntity().apply {
                id = faker.number().positive().toLong()
            }
            val fetchOperation = faker.database().fetchOperation().channels(fetchRequest)
            fetchRequest.operations += fetchOperation

            fetchRequest.toPullRequest() shouldNotBeNull {
                id shouldBe fetchRequest.id.toString()
                status shouldBe PullRequest.StatusEnum.ACCEPTED
                operations.firstOrNull().shouldBeTypeOf<PullChannelOperation> {
                    it.pull shouldBe "channel"
                    it.channelHandle shouldBe fetchOperation.objectId
                    it.status shouldBe PullOperation.StatusEnum.READY
                }
            }
        }
    }
})

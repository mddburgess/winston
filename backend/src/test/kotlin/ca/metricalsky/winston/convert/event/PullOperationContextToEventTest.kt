package ca.metricalsky.winston.convert.event

import ca.metricalsky.winston.api.model.PullChannelOperation
import ca.metricalsky.winston.domain.PullOperationContext
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeTypeOf

class PullOperationContextToEventTest : WordSpec({

    val faker = WinstonFaker()

    "PullOperationContext.toPullResultsEvent()" should {

        "convert the context" {
            val fetchOperation = faker.database().fetchOperation().minimalEntity()
            val pullOperationContext = PullOperationContext(
                operation = fetchOperation,
                totalCount = 100,
                results = listOf(Any())
            )

            pullOperationContext.toPullResultsEvent() shouldNotBeNull {
                eventType shouldBe "pull-results"
                operation.shouldBeTypeOf<PullChannelOperation> {
                    it.channelHandle shouldBe fetchOperation.objectId
                }
                results shouldNotBeNull {
                    count shouldBe pullOperationContext.results!!.size
                    totalCount shouldBe pullOperationContext.totalCount
                    items shouldBe pullOperationContext.results
                }
            }
        }
    }
})

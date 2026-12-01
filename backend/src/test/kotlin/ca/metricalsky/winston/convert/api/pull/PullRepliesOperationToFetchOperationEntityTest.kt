package ca.metricalsky.winston.convert.api.pull

import ca.metricalsky.winston.api.model.PullRepliesOperation
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity.Status
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity.Type
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe

class PullRepliesOperationToFetchOperationEntityTest : WordSpec({

    val faker = WinstonFaker()

    "PullRepliesOperation.toFetchOperationEntity()" should {

        "convert an operation with a videoId" {
            val pullRepliesOperation = PullRepliesOperation().apply {
                videoId = faker.youtube().video().id()
            }

            pullRepliesOperation.toFetchOperationEntity() shouldNotBeNull {
                operationType shouldBe Type.REPLIES
                objectId shouldBe pullRepliesOperation.videoId
                mode shouldBe "FOR_VIDEO"
                status shouldBe Status.READY
            }
        }

        "convert an operation with a commentId" {
            val pullRepliesOperation = PullRepliesOperation().apply {
                commentId = faker.youtube().comment().id()
            }

            pullRepliesOperation.toFetchOperationEntity() shouldNotBeNull {
                operationType shouldBe Type.REPLIES
                objectId shouldBe pullRepliesOperation.commentId
                mode shouldBe "FOR_COMMENT"
                status shouldBe Status.READY
            }
        }
    }
})

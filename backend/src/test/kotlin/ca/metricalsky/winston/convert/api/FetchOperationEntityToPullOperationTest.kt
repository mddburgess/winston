package ca.metricalsky.winston.convert.api

import ca.metricalsky.winston.api.model.PullChannelOperation
import ca.metricalsky.winston.api.model.PullCommentsOperation
import ca.metricalsky.winston.api.model.PullOperation.StatusEnum
import ca.metricalsky.winston.api.model.PullRepliesOperation
import ca.metricalsky.winston.api.model.PullVideosOperation
import ca.metricalsky.winston.api.model.PullVideosOperation.RangeEnum
import ca.metricalsky.winston.convert.api.pull.toPullOperation
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeTypeOf

class FetchOperationEntityToPullOperationTest : WordSpec({

    val faker = WinstonFaker()

    "FetchOperationEntity.toPullOperation()" should {

        val fetchRequest = faker.database().fetchRequest().minimalEntity()

        "convert a channel operation" {
            val fetchOperation = faker.database().fetchOperation().channels(fetchRequest)

            fetchOperation.toPullOperation().shouldBeTypeOf<PullChannelOperation> {
                it.pull shouldBe "channel"
                it.channelHandle shouldBe fetchOperation.objectId
                it.status shouldBe StatusEnum.READY
            }
        }

        "convert a videos operation" {
            val fetchOperation = faker.database().fetchOperation().videos(fetchRequest).apply {
                mode = "LATEST"
            }

            fetchOperation.toPullOperation().shouldBeTypeOf<PullVideosOperation> {
                it.pull shouldBe "videos"
                it.channelHandle shouldBe fetchOperation.objectId
                it.range shouldBe RangeEnum.LATEST
                it.status shouldBe StatusEnum.READY
            }
        }

        "convert a comments operation" {
            val fetchOperation = faker.database().fetchOperation().comments(fetchRequest)

            fetchOperation.toPullOperation().shouldBeTypeOf<PullCommentsOperation> {
                it.pull shouldBe "comments"
                it.videoId shouldBe fetchOperation.objectId
                it.status shouldBe StatusEnum.READY
            }
        }

        "convert a replies operation for a video" {
            val fetchOperation = faker.database().fetchOperation().replies(fetchRequest).apply {
                mode = "FOR_VIDEO"
            }

            fetchOperation.toPullOperation().shouldBeTypeOf<PullRepliesOperation> {
                it.pull shouldBe "replies"
                it.videoId shouldBe fetchOperation.objectId
                it.status shouldBe StatusEnum.READY
            }
        }

        "convert a replies operation for a comment" {
            val fetchOperation = faker.database().fetchOperation().replies(fetchRequest).apply {
                mode = "FOR_COMMENT"
            }

            fetchOperation.toPullOperation().shouldBeTypeOf<PullRepliesOperation> {
                it.pull shouldBe "replies"
                it.commentId shouldBe fetchOperation.objectId
                it.status shouldBe StatusEnum.READY
            }
        }
    }
})

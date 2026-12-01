package ca.metricalsky.winston.convert.api.pull

import ca.metricalsky.winston.api.model.PullVideosOperation
import ca.metricalsky.winston.api.model.PullVideosOperation.RangeEnum
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity.Type
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe

class PullVideosOperationToFetchOperationEntityTest : WordSpec({

    val faker = WinstonFaker()

    "PullVideosOperation.toFetchOperationEntity()" should {

        "convert an operation" {
            val pullVideosOperation = PullVideosOperation().apply {
                channelHandle = faker.youtube().channel().handle()
                range = RangeEnum.LATEST
            }

            pullVideosOperation.toFetchOperationEntity() shouldNotBeNull {
                operationType shouldBe Type.VIDEOS
                objectId shouldBe pullVideosOperation.channelHandle
                mode shouldBe "LATEST"
            }
        }
    }
})

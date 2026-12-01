package ca.metricalsky.winston.convert.api.pull

import ca.metricalsky.winston.api.model.PullCommentsOperation
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull

class PullCommentsOperationToFetchOperationEntityTest : WordSpec({

    val faker = WinstonFaker()

    "PullCommentsOperation.toFetchOperationEntity()" should {

        "convert an operation" {
            val pullCommentsOperation = PullCommentsOperation().apply {
                videoId = faker.youtube().video().id()
            }

            pullCommentsOperation.toFetchOperationEntity() shouldNotBeNull {
                operationType = FetchOperationEntity.Type.COMMENTS
                objectId = pullCommentsOperation.videoId
            }
        }
    }
})

package ca.metricalsky.winston.convert.api.authors

import ca.metricalsky.winston.database.view.AuthorDetailsView
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldNotBe
import io.mockk.every
import io.mockk.mockk

class AuthorDetailsViewToAuthorStatisticsTest : WordSpec({

    val faker = WinstonFaker()

    "AuthorDetailsView.toAuthorStatistics()" should {

        "convert a view" {
            val authorDetailsView = mockk<AuthorDetailsView> {
                every { getChannelCount() } returns faker.number().numberBetween(0L, 100L)
                every { getVideoCount() } returns faker.number().numberBetween(0L, 100L)
                every { getCommentCount() } returns faker.number().numberBetween(0L, 100L)
                every { getReplyCount() } returns faker.number().numberBetween(0L, 100L)
            }

            authorDetailsView.toAuthorStatistics() shouldNotBeNull {
                channelCount shouldNotBe null
                videoCount shouldNotBe null
                commentCount shouldNotBe null
                replyCount shouldNotBe null
            }
        }
    }
})

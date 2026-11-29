package ca.metricalsky.winston.convert.api

import ca.metricalsky.winston.convert.api.authors.toAuthorChannel
import ca.metricalsky.winston.database.view.AuthorChannelView
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldNotBe
import io.mockk.every
import io.mockk.mockk
import java.time.ZoneOffset
import java.util.concurrent.TimeUnit

class AuthorChannelViewToAuthorChannelTest : WordSpec({

    val faker = WinstonFaker()

    "AuthorChannelView.toAuthorChannel()" should {

        "convert a view" {
            val authorChannelView = mockk<AuthorChannelView> {
                every { getChannelTitle() } returns faker.massEffect().character()
                every { getChannelHandle() } returns faker.youtube().channel().handle()
                every { getVideoCount() } returns faker.number().numberBetween(0L, 100L)
                every { getCommentCount() } returns faker.number().numberBetween(0L, 10_000L)
                every { getReplyCount() } returns faker.number().numberBetween(0L, 10_000L)
                every { getFirstCommentedAt() } returns faker.timeAndDate().past(7, TimeUnit.DAYS)
                    .atOffset(ZoneOffset.UTC)
                every { getLastCommentedAt() } returns faker.timeAndDate().past(7, TimeUnit.DAYS)
                    .atOffset(ZoneOffset.UTC)
            }

            authorChannelView.toAuthorChannel() shouldNotBeNull {
                title shouldNotBe null
                handle shouldNotBe null
                videoCount shouldNotBe null
                commentCount shouldNotBe null
                replyCount shouldNotBe null
                firstCommentedAt shouldNotBe null
                lastCommentedAt shouldNotBe null
            }
        }
    }
})

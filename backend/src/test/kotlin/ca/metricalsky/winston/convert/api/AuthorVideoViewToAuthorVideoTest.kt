package ca.metricalsky.winston.convert.api

import ca.metricalsky.winston.convert.api.authors.toAuthorVideo
import ca.metricalsky.winston.database.view.AuthorVideoView
import ca.metricalsky.winston.test.faker.WinstonFaker
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldNotBe
import io.mockk.every
import io.mockk.mockk
import java.time.ZoneOffset
import java.util.concurrent.TimeUnit

class AuthorVideoViewToAuthorVideoTest : WordSpec({

    val faker = WinstonFaker()

    "AuthorVideoView.toAuthorVideo()" should {

        "convert a view" {
            val authorVideo = mockk<AuthorVideoView> {
                every { getVideoId() } returns faker.youtube().video().id()
                every { getVideoTitle() } returns faker.massEffect().character()
                every { getVideoThumbnailUrl() } returns faker.internet().url()
                every { getCommentCount() } returns faker.number().numberBetween(0L, 10_000L)
                every { getReplyCount() } returns faker.number().numberBetween(0L, 10_000L)
                every { getFirstCommentedAt() } returns faker.timeAndDate().past(7, TimeUnit.DAYS)
                    .atOffset(ZoneOffset.UTC)
                every { getLastCommentedAt() } returns faker.timeAndDate().past(7, TimeUnit.DAYS)
                    .atOffset(ZoneOffset.UTC)
            }

            authorVideo.toAuthorVideo() shouldNotBeNull {
                id shouldNotBe null
                title shouldNotBe null
                thumbnailUrl shouldNotBe null
                commentCount shouldNotBe null
                replyCount shouldNotBe null
                firstCommentedAt shouldNotBe null
                lastCommentedAt shouldNotBe null
            }
        }
    }
})

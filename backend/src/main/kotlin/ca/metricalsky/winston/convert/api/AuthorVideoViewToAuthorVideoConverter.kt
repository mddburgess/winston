package ca.metricalsky.winston.convert.api

import ca.metricalsky.winston.api.model.AuthorVideo
import ca.metricalsky.winston.database.view.AuthorVideoView
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class AuthorVideoViewToAuthorVideoConverter : Converter<AuthorVideoView, AuthorVideo> {

    override fun convert(source: AuthorVideoView) = AuthorVideo().apply {
        id = source.getVideoId()
        title = source.getVideoTitle()
        thumbnailUrl = source.getVideoThumbnailUrl()
        commentCount = source.getCommentCount().toInt()
        replyCount = source.getReplyCount().toInt()
        firstCommentedAt = source.getFirstCommentedAt()
        lastCommentedAt = source.getLastCommentedAt()
    }
}

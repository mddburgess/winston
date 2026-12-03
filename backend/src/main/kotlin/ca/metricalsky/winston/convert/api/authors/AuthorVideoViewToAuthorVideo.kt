package ca.metricalsky.winston.convert.api.authors

import ca.metricalsky.winston.api.model.AuthorVideo
import ca.metricalsky.winston.database.view.AuthorVideoView
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class AuthorVideoViewToAuthorVideoConverter : Converter<AuthorVideoView, AuthorVideo> {

    override fun convert(source: AuthorVideoView) = source.toAuthorVideo()
}

fun AuthorVideoView.toAuthorVideo() = AuthorVideo().also {
    it.id = getVideoId()
    it.title = getVideoTitle()
    it.thumbnailUrl = getVideoThumbnailUrl()
    it.commentCount = getCommentCount().toInt()
    it.replyCount = getReplyCount().toInt()
    it.firstCommentedAt = getFirstCommentedAt()
    it.lastCommentedAt = getLastCommentedAt()
}

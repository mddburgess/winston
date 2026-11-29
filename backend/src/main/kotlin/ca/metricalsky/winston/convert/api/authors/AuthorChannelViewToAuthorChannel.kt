package ca.metricalsky.winston.convert.api.authors

import ca.metricalsky.winston.api.model.AuthorChannel
import ca.metricalsky.winston.database.view.AuthorChannelView
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class AuthorChannelViewToAuthorChannelConverter : Converter<AuthorChannelView, AuthorChannel> {

    override fun convert(source: AuthorChannelView) = source.toAuthorChannel()
}

fun AuthorChannelView.toAuthorChannel() = AuthorChannel().also {
    it.title = getChannelTitle()
    it.handle = getChannelHandle()
    it.videoCount = getVideoCount().toInt()
    it.commentCount = getCommentCount().toInt()
    it.replyCount = getReplyCount().toInt()
    it.firstCommentedAt = getFirstCommentedAt()
    it.lastCommentedAt = getLastCommentedAt()
}

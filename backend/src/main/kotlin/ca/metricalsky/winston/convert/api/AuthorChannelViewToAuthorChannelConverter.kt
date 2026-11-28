package ca.metricalsky.winston.convert.api

import ca.metricalsky.winston.api.model.AuthorChannel
import ca.metricalsky.winston.database.view.AuthorChannelView
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class AuthorChannelViewToAuthorChannelConverter : Converter<AuthorChannelView, AuthorChannel> {

    override fun convert(source: AuthorChannelView) = AuthorChannel().apply {
        title = source.getChannelTitle()
        handle = source.getChannelHandle()
        videoCount = source.getVideoCount().toInt()
        commentCount = source.getCommentCount().toInt()
        replyCount = source.getReplyCount().toInt()
        firstCommentedAt = source.getFirstCommentedAt()
        lastCommentedAt = source.getLastCommentedAt()
    }
}

package ca.metricalsky.winston.convert.api.authors

import ca.metricalsky.winston.api.model.AuthorStatistics
import ca.metricalsky.winston.database.view.AuthorDetailsView
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class AuthorDetailsViewToAuthorStatisticsConverter : Converter<AuthorDetailsView, AuthorStatistics> {

    override fun convert(source: AuthorDetailsView) = source.toAuthorStatistics()
}

fun AuthorDetailsView.toAuthorStatistics() = AuthorStatistics().also {
    it.channelCount = getChannelCount()
    it.videoCount = getVideoCount()
    it.commentCount = getCommentCount()
    it.replyCount = getReplyCount()
}

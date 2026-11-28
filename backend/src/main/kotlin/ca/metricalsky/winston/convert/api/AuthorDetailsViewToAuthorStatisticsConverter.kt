package ca.metricalsky.winston.convert.api

import ca.metricalsky.winston.api.model.AuthorStatistics
import ca.metricalsky.winston.database.view.AuthorDetailsView
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class AuthorDetailsViewToAuthorStatisticsConverter : Converter<AuthorDetailsView, AuthorStatistics> {

    override fun convert(source: AuthorDetailsView) = AuthorStatistics().apply {
        channelCount = source.getChannelCount()
        videoCount = source.getVideoCount()
        commentCount = source.getCommentCount()
        replyCount = source.getReplyCount()
    }
}

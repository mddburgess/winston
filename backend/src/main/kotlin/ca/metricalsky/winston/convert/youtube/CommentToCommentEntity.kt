package ca.metricalsky.winston.convert.youtube

import ca.metricalsky.winston.database.entity.author.AuthorEntity
import ca.metricalsky.winston.database.entity.comment.CommentEntity
import com.google.api.services.youtube.model.Comment
import org.apache.commons.lang3.StringUtils
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class CommentToCommentEntityConverter : Converter<Comment, CommentEntity> {

    override fun convert(source: Comment) = source.toCommentEntity()
}

fun Comment.toCommentEntity() = CommentEntity(
    id = id,
    videoId = snippet?.videoId,
    parentId = snippet?.parentId,
    author = AuthorEntity(
        id = snippet?.authorChannelId?.value,
        displayName = snippet?.authorDisplayName,
        channelUrl = snippet?.authorChannelUrl,
        profileImageUrl = snippet?.authorProfileImageUrl,
    ),
    textDisplay = snippet?.textDisplay,
    textOriginal = snippet?.textOriginal?.sanitized(),
    likeCount = snippet?.likeCount,
    publishedAt = snippet?.publishedAt?.toOffsetDateTime(),
    updatedAt = snippet?.updatedAt?.toOffsetDateTime(),
)

private fun String.sanitized() = StringUtils.remove(this, "\u0000")

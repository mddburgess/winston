package ca.metricalsky.winston.convert.youtube

import ca.metricalsky.winston.database.entity.comment.CommentEntity
import com.google.api.services.youtube.model.CommentThread
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class CommentThreadToCommentEntityConverter : Converter<CommentThread, CommentEntity> {

    override fun convert(source: CommentThread) = source.toCommentEntity()
}

fun CommentThread.toCommentEntity() = snippet?.topLevelComment?.toCommentEntity()?.also {
    it.totalReplyCount = snippet.totalReplyCount
    it.replies = replies?.comments.orEmpty().mapNotNull { it.toCommentEntity() }.toMutableList()
}

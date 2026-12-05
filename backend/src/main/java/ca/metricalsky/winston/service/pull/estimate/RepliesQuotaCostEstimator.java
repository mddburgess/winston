package ca.metricalsky.winston.service.pull.estimate;

import ca.metricalsky.winston.api.model.PullRepliesOperation;
import ca.metricalsky.winston.api.model.Video;
import ca.metricalsky.winston.api.model.VideoDetails;
import ca.metricalsky.winston.database.repository.comment.CommentRepository;
import ca.metricalsky.winston.database.service.VideoDataService;
import ca.metricalsky.winston.mappers.api.VideoMapper;
import ca.metricalsky.winston.service.pull.PullStatisticsService;
import ca.metricalsky.winston.utils.NumberUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RepliesQuotaCostEstimator implements QuotaCostEstimator<PullRepliesOperation> {

    private final CommentRepository commentRepository;
    private final PullStatisticsService pullStatisticsService;
    private final VideoDataService videoDataService;
    private final VideoMapper videoMapper;

    @Override
    public int estimateQuotaCost(PullRepliesOperation operation) {
        return operation.getCommentId() != null
                ? estimateQuotaCostForComment(operation)
                : estimateQuotaCostForVideo(operation);
    }

    private int estimateQuotaCostForVideo(PullRepliesOperation operation) {
        var commentCount = Optional.of(videoDataService.getVideoById(operation.getVideoId()))
                .map(videoMapper::toVideo)
                .map(Video::getDetails)
                .map(VideoDetails::getCommentCount)
                .map(this::estimateTopLevelCommentCount)
                .orElseGet(pullStatisticsService::getAverageCommentsPerVideo);

        return Math.max((int) Math.ceil(commentCount / 100), 1);
    }

    private double estimateTopLevelCommentCount(int totalCommentCount) {
        var topLevelCommentPercentage = pullStatisticsService.getTopLevelCommentPercentage();
        return totalCommentCount * topLevelCommentPercentage;
    }

    private int estimateQuotaCostForComment(PullRepliesOperation operation) {
        var estimatedCost = 1;

        var maybeStatistics = commentRepository.getReplyStatisticsByCommentId(operation.getCommentId());
        if (maybeStatistics.isPresent()) {
            var statistics = maybeStatistics.get();

            var value = statistics.getFetchedReplyCount();
            var asOfDate = statistics.getMostRecentReplyPublishedAt();

            if (value == null || asOfDate == null || asOfDate.isBefore(statistics.getCommentLastFetchedAt())) {
                value = statistics.getCommentReplyCount();
                asOfDate  = statistics.getCommentLastFetchedAt();
            }

            estimatedCost = Math.max(NumberUtils.scaleToNow(value, statistics.getCommentPublishedAt(), asOfDate), 1);
        }

        return estimatedCost;
    }
}

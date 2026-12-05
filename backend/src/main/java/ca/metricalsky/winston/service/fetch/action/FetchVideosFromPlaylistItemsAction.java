package ca.metricalsky.winston.service.fetch.action;

import ca.metricalsky.winston.api.model.Video;
import ca.metricalsky.winston.convert.youtube.VideoToVideoEntityKt;
import ca.metricalsky.winston.database.entity.fetch.FetchActionEntity;
import ca.metricalsky.winston.database.repository.video.VideoRepository;
import ca.metricalsky.winston.database.service.ChannelDataService;
import ca.metricalsky.winston.exception.ErrorCode;
import ca.metricalsky.winston.exception.WinstonException;
import ca.metricalsky.winston.mappers.api.VideoMapper;
import ca.metricalsky.winston.service.YouTubeService;
import ca.metricalsky.winston.service.fetch.FetchResult;
import com.google.api.services.youtube.model.PlaylistItem;
import com.google.api.services.youtube.model.PlaylistItemContentDetails;
import com.google.api.services.youtube.model.PlaylistItemListResponse;
import com.google.api.services.youtube.model.VideoListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FetchVideosFromPlaylistItemsAction implements FetchAction<Video> {

    private final ChannelDataService channelDataService;
    private final VideoMapper videoMapper;
    private final VideoRepository videoRepository;
    private final YouTubeService youTubeService;

    @Override
    public FetchResult<Video> fetch(FetchActionEntity fetchAction) {
        if (fetchAction.getObjectId().startsWith("@")) {
            var channel = channelDataService.getChannelByHandle(fetchAction.getObjectId());
            if (channel == null) {
                throw new WinstonException(ErrorCode.CHANNEL_NOT_PULLED);
            }
            fetchAction.setObjectId(channel.getId());
        }

        var playlistItemsResponse = youTubeService.getPlaylistItems(fetchAction);
        var nextFetchAction = getNextFetchAction(fetchAction, playlistItemsResponse);

        var videoIds = Optional.ofNullable(playlistItemsResponse.getItems())
                .orElse(Collections.emptyList())
                .stream()
                .map(PlaylistItem::getContentDetails)
                .map(PlaylistItemContentDetails::getVideoId)
                .toList();
        if (videoIds.isEmpty()) {
            return new FetchResult<>(fetchAction, Collections.emptyList(), nextFetchAction);
        }

        var videosResponse = youTubeService.getVideos(fetchAction.getId(), videoIds);
        var videos = saveVideos(videosResponse);

        return new FetchResult<>(fetchAction, videos, nextFetchAction);
    }

    private static FetchActionEntity getNextFetchAction(
            FetchActionEntity fetchAction,
            PlaylistItemListResponse youTubeResponse
    ) {
        var nextPageToken = youTubeResponse.getNextPageToken();
        if (nextPageToken == null || nextPageToken.equals(fetchAction.getPageToken())) {
            return null;
        }

        var nextFetchAction = new FetchActionEntity();
        nextFetchAction.setFetchOperationId(fetchAction.getFetchOperationId());
        nextFetchAction.setActionType(fetchAction.getActionType());
        nextFetchAction.setObjectId(fetchAction.getObjectId());
        nextFetchAction.setPageToken(nextPageToken);
        return nextFetchAction;
    }

    public List<Video> saveVideos(VideoListResponse videoListResponse) {
        var videoEntities = Optional.ofNullable(videoListResponse)
                .map(VideoListResponse::getItems)
                .orElse(Collections.emptyList())
                .stream()
                .map(VideoToVideoEntityKt::toVideoEntity)
                .toList();

        videoEntities = videoRepository.saveAll(videoEntities);

        return videoEntities.stream()
                .map(videoMapper::toVideo)
                .toList();
    }
}

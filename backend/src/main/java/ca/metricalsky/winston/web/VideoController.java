package ca.metricalsky.winston.web;

import ca.metricalsky.winston.api.VideosApi;
import ca.metricalsky.winston.api.model.ListVideosResponse;
import ca.metricalsky.winston.api.model.ListVideosResponseResults;
import ca.metricalsky.winston.api.model.Video;
import ca.metricalsky.winston.config.properties.VideosApiConfig;
import ca.metricalsky.winston.database.service.ChannelDataService;
import ca.metricalsky.winston.database.service.VideoDataService;
import ca.metricalsky.winston.exception.ErrorCode;
import ca.metricalsky.winston.exception.WinstonException;
import ca.metricalsky.winston.mappers.api.VideoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import static com.google.common.base.MoreObjects.firstNonNull;

@RestController
@RequiredArgsConstructor
public class VideoController implements VideosApi {

    private final ChannelDataService channelDataService;
    private final VideoDataService videoDataService;
    private final ca.metricalsky.winston.dao.VideoDataService oldVideoDataService;
    private final VideoMapper videoMapper;
    private final VideosApiConfig config;

    @Override
    public ResponseEntity<ListVideosResponse> listVideos(String handle, Integer page, Integer size) {
        var pageRequest = PageRequest.of(firstNonNull(page, 0), firstNonNull(size, config.getDefaultPageSize()));

        var channelId = channelDataService.getChannelIdByHandle(handle);
        if (channelId == null) {
            throw new WinstonException(ErrorCode.CHANNEL_NOT_FOUND);
        }

        var totalCount = videoDataService.countVideosByChannelId(channelId);
        var videos = videoDataService.getVideosPageByChannelId(channelId, pageRequest)
                .stream()
                .map(videoMapper::toVideo)
                .toList();

        var response = new ListVideosResponse()
                .channelHandle(handle)
                .results(new ListVideosResponseResults()
                        .pageCount(videos.size())
                        .totalCount(totalCount))
                .videos(videos);

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<Video> getVideo(String id) {
        var videoEntity = videoDataService.getVideoById(id);
        if (videoEntity == null) {
            throw new WinstonException(ErrorCode.VIDEO_NOT_FOUND);
        }
        var video = videoMapper.toVideo(videoEntity);

        return ResponseEntity.ok(video);
    }
}

package ca.metricalsky.winston.dao;

import ca.metricalsky.winston.api.model.Video;
import ca.metricalsky.winston.database.entity.video.VideoEntity;
import ca.metricalsky.winston.database.repository.video.VideoRepository;
import ca.metricalsky.winston.mappers.api.VideoMapper;
import com.google.api.services.youtube.model.VideoListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.ConversionService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service("oldVideoDataService")
@Transactional
@RequiredArgsConstructor
public class VideoDataService {

    private final ConversionService conversionService;
    private final VideoMapper videoMapper;
    private final VideoRepository videoRepository;

    public List<Video> listVideosByChannelId(String channelId, PageRequest page) {
        var pageRequest = page.withSort(Sort.Direction.DESC, "publishedAt");

        return videoRepository.findPageByChannelId(channelId, pageRequest)
                .stream()
                .map(videoMapper::toVideo)
                .toList();
    }

    public List<Video> getVideosForAuthor(String authorHandle) {
        return videoRepository.findAllChannelVideosByAuthorDisplayName(authorHandle)
                .stream()
                .map(videoMapper::toVideo)
                .toList();
    }

    public List<Video> saveVideos(VideoListResponse videoListResponse) {
        var videoEntities = Optional.ofNullable(videoListResponse)
                .map(VideoListResponse::getItems)
                .orElse(Collections.emptyList())
                .stream()
                .map(video -> conversionService.convert(video, VideoEntity.class))
                .toList();

        videoEntities = videoRepository.saveAll(videoEntities);

        return videoEntities.stream()
                .map(videoMapper::toVideo)
                .toList();
    }
}

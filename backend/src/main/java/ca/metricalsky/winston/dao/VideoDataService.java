package ca.metricalsky.winston.dao;

import ca.metricalsky.winston.api.model.Video;
import ca.metricalsky.winston.database.entity.video.VideoEntity;
import ca.metricalsky.winston.database.repository.video.VideoRepository;
import ca.metricalsky.winston.mappers.api.VideoMapper;
import com.google.api.services.youtube.model.VideoListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.ConversionService;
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

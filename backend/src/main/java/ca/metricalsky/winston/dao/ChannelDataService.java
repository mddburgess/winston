package ca.metricalsky.winston.dao;

import ca.metricalsky.winston.api.model.Channel;
import ca.metricalsky.winston.database.entity.channel.ChannelEntity;
import ca.metricalsky.winston.database.repository.channel.ChannelRepository;
import com.google.api.services.youtube.model.ChannelListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.ConversionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Optional;

@Service("oldChannelDataService")
@Transactional
@RequiredArgsConstructor
public class ChannelDataService {

    private final ChannelRepository channelRepository;
    private final ConversionService conversionService;

    public Optional<String> findChannelIdByHandle(String handle) {
        return Optional.ofNullable(channelRepository.findIdByCustomUrl(handle));
    }

    public Optional<Channel> saveChannel(ChannelListResponse channelListResponse) {
        return Optional.ofNullable(channelListResponse)
                .map(ChannelListResponse::getItems)
                .orElse(Collections.emptyList())
                .stream()
                .findFirst()
                .map(channel -> conversionService.convert(channel, ChannelEntity.class))
                .map(channelRepository::save)
                .map(this::convert);
    }

    private Channel convert(ChannelEntity channelEntity) {
        return conversionService.convert(channelEntity, Channel.class);
    }
}

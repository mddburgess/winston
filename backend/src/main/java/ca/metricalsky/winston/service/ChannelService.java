package ca.metricalsky.winston.service;

import ca.metricalsky.winston.api.model.Channel;
import ca.metricalsky.winston.convert.api.channels.ChannelEntityToChannelKt;
import ca.metricalsky.winston.dao.VideoDataService;
import ca.metricalsky.winston.database.service.ChannelDataService;
import ca.metricalsky.winston.exception.ErrorCode;
import ca.metricalsky.winston.exception.WinstonException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChannelService {

    private final ChannelDataService channelDataService;
    private final VideoDataService videoDataService;

    public List<Channel> getAllChannels(boolean includeArchived) {
        var channels = channelDataService.getAllChannels(includeArchived)
                .stream()
                .map(ChannelEntityToChannelKt::toChannel)
                .toList();
        var videoCounts = videoDataService.countAllVideosByChannelId();

        return channels.stream()
                .map(channel -> channel.videoCount(videoCounts.get(channel.getId())))
                .sorted(Comparator.comparing(Channel::getTitle))
                .toList();
    }

    public Channel getChannelByHandle(String handle) {
        var channelEntity = channelDataService.getChannelByHandle(handle);
        if (channelEntity == null) {
            throw new WinstonException(ErrorCode.CHANNEL_NOT_FOUND);
        }

        var channel = ChannelEntityToChannelKt.toChannel(channelEntity);
        var videoCount = videoDataService.countByChannelId(channel.getId());
        channel.setVideoCount(videoCount);

        return channel;
    }
}

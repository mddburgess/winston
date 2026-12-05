package ca.metricalsky.winston.service.fetch.action;

import ca.metricalsky.winston.api.model.Channel;
import ca.metricalsky.winston.convert.api.channels.ChannelEntityToChannelKt;
import ca.metricalsky.winston.convert.youtube.ChannelToChannelEntityKt;
import ca.metricalsky.winston.database.entity.fetch.FetchActionEntity;
import ca.metricalsky.winston.database.service.ChannelDataService;
import ca.metricalsky.winston.exception.ErrorCode;
import ca.metricalsky.winston.exception.WinstonException;
import ca.metricalsky.winston.service.YouTubeService;
import ca.metricalsky.winston.service.fetch.FetchResult;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.ListUtils;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FetchChannelAction implements FetchAction<Channel> {

    private final ChannelDataService channelDataService;
    private final YouTubeService youTubeService;

    @Override
    public FetchResult<Channel> fetch(FetchActionEntity fetchAction) {
        var ytChannel = ListUtils.emptyIfNull(youTubeService.getChannels(fetchAction).getItems())
                .stream()
                .findFirst()
                .orElseThrow(() -> new WinstonException(ErrorCode.CHANNEL_NOT_FOUND));
        var channelEntity = channelDataService.saveChannel(ChannelToChannelEntityKt.toChannelEntity(ytChannel));
        var channel = ChannelEntityToChannelKt.toChannel(channelEntity);

        return new FetchResult<>(fetchAction, channel, null);
    }
}

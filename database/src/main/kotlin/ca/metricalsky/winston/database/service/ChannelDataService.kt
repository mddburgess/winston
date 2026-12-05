package ca.metricalsky.winston.database.service

import ca.metricalsky.winston.database.entity.channel.ChannelEntity
import ca.metricalsky.winston.database.repository.channel.ChannelRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class ChannelDataService(
    private val channelRepository: ChannelRepository,
){
    fun getAllChannels(includeArchived: Boolean): List<ChannelEntity> = when {
        includeArchived -> channelRepository.findAll()
        else -> channelRepository.findAllUnarchived()
    }

    fun getChannelByHandle(handle: String): ChannelEntity? =
        channelRepository.findByCustomUrl(handle).orElse(null)

    fun getChannelIdByHandle(handle: String): String? =
        channelRepository.findIdByCustomUrl(handle)

    fun saveChannel(channel: ChannelEntity): ChannelEntity =
        channelRepository.save(channel)
}

package ca.metricalsky.winston.test.faker.providers.youtube

import ca.metricalsky.winston.test.faker.WinstonFaker
import net.datafaker.providers.base.AbstractProvider

class YoutubeProvider(faker: WinstonFaker): AbstractProvider<WinstonFaker>(faker) {

    fun activity(): ActivityProvider = faker.getProvider(ActivityProvider::class.java) {
        ActivityProvider(it)
    }

    fun channel(): ChannelProvider = faker.getProvider(ChannelProvider::class.java) {
        ChannelProvider(it)
    }

    fun comment(): CommentProvider = faker.getProvider(CommentProvider::class.java) {
        CommentProvider(it)
    }

    fun commentThread(): CommentThreadProvider = faker.getProvider(CommentThreadProvider::class.java) {
        CommentThreadProvider(it)
    }

    fun playlistId(): String = faker.regexify("UU[A-Za-z0-9_-]{22}")

    fun response(): YoutubeResponseProvider = faker.getProvider(YoutubeResponseProvider::class.java) {
            YoutubeResponseProvider(it)
    }

    fun video(): VideoProvider = faker.getProvider(VideoProvider::class.java) {
        VideoProvider(it)
    }
}

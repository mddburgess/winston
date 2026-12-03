package ca.metricalsky.winston.client

import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.stereotype.Service
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.net.MalformedURLException
import java.net.URI
import javax.imageio.ImageIO

@Service
class ThumbnailClient {

    private val log = KotlinLogging.logger {}

    fun getThumbnailFromUrl(thumbnailUrl: String) = try {
        log.debug { "Fetching thumbnail from ${thumbnailUrl}" }

        val url = URI.create(thumbnailUrl).toURL()
        val image = ImageIO.read(url)

        val outputStream = ByteArrayOutputStream()
        ImageIO.write(image, "jpg", outputStream)

        outputStream.toByteArray()
    } catch (ex: MalformedURLException) {
        log.error(ex) { "Invalid thumbnail URL ${thumbnailUrl}" }
        null
    } catch (ex: IOException) {
        log.error(ex) { "Failed to read thumbnail from ${thumbnailUrl}" }
        null
    }
}

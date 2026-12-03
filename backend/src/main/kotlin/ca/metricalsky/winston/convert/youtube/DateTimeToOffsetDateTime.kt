package ca.metricalsky.winston.convert.youtube

import com.google.api.client.util.DateTime
import java.time.OffsetDateTime

fun DateTime.toOffsetDateTime(): OffsetDateTime =
    OffsetDateTime.parse(toString())

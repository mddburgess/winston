package ca.metricalsky.winston.convert.youtube

import java.time.Duration

fun String.toDuration(): Duration =
    Duration.parse(this)

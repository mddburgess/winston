package ca.metricalsky.winston.convert.common

import java.time.Duration

fun String.toDuration(): Duration =
    Duration.parse(this)

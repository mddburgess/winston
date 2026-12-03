package ca.metricalsky.winston.domain

import ca.metricalsky.winston.database.entity.fetch.FetchActionEntity
import ca.metricalsky.winston.database.entity.fetch.FetchOperationEntity


class PullOperationContext(
    val operation: FetchOperationEntity? = null,
    var nextAction: FetchActionEntity? = null,
    var totalCount: Int = 0,
    var results: List<*>? = null,
) {
    fun addResults(results: List<*>?) {
        this.results = results
        this.totalCount += results?.size ?: 0
    }

    fun hasNextAction(): Boolean {
        return nextAction != null
    }
}

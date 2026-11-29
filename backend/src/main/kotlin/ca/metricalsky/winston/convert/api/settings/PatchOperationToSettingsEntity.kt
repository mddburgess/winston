package ca.metricalsky.winston.convert.api.settings

import ca.metricalsky.winston.api.model.PatchOperation
import ca.metricalsky.winston.database.entity.SettingsEntity
import org.springframework.core.convert.converter.Converter
import org.springframework.stereotype.Component

@Component
class PatchOperationToSettingsEntityConverter : Converter<PatchOperation, SettingsEntity> {

    override fun convert(patchOperation: PatchOperation) = patchOperation.toSettingsEntity()
}

fun PatchOperation.toSettingsEntity() = SettingsEntity(
    name = path,
    value = when {
        op == PatchOperation.OpEnum.REMOVE -> null
        else -> value?.toString()
    },
)

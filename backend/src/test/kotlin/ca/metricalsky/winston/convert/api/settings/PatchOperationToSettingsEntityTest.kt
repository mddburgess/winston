package ca.metricalsky.winston.convert.api.settings

import ca.metricalsky.winston.api.model.PatchOperation
import ca.metricalsky.winston.api.model.PatchOperation.OpEnum
import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe

class PatchOperationToSettingsEntityTest : WordSpec({

    "PatchOperation.toSettingsEntity()" should {

        "convert an add operation" {
            val patchOperation = PatchOperation().apply {
                op = OpEnum.ADD
                path = "path"
                value = "value"
            }

            patchOperation.toSettingsEntity() shouldNotBeNull {
                name shouldBe "path"
                value shouldBe "value"
            }
        }

        "convert a replace operation" {
            val patchOperation = PatchOperation().apply {
                op = OpEnum.REPLACE
                path = "path"
                value = "value"
            }

            patchOperation.toSettingsEntity() shouldNotBeNull {
                name shouldBe "path"
                value shouldBe "value"
            }
        }

        "convert a remove operation" {
            val patchOperation = PatchOperation().apply {
                op = OpEnum.REMOVE
                path = "path"
            }

            patchOperation.toSettingsEntity() shouldNotBeNull {
                name shouldBe "path"
                value shouldBe null
            }
        }
    }
})

package io.github.xianyudawang.ftbquestsearch.mixin;

import dev.ftb.mods.ftbquests.quest.QuestObjectBase;
import io.github.xianyudawang.ftbquestsearch.QuestSearchText;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "dev.ftb.mods.ftbquests.client.gui.SelectQuestObjectScreen$QuestObjectButton", remap = false)
public abstract class QuestObjectButtonMixin {
    @Shadow @Final public QuestObjectBase object;

    @Inject(method = "extendedSearch", at = @At("RETURN"), cancellable = true)
    private void ftbquestsearch$includeQuestContents(String query, CallbackInfoReturnable<Boolean> callback) {
        // FTB Library already lowercases the query and checks the button title first.
        if (!callback.getReturnValueZ() && QuestSearchText.forObject(object).contains(query)) {
            callback.setReturnValue(true);
        }
    }
}

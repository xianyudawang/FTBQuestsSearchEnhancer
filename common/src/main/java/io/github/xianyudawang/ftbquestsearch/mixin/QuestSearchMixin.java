package io.github.xianyudawang.ftbquestsearch.mixin;

import dev.ftb.mods.ftblibrary.ui.Widget;
import io.github.xianyudawang.ftbquestsearch.QuestSearchText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = {
        "dev.ftb.mods.ftblibrary.ui.misc.ButtonListBaseScreen",
        "dev.ftb.mods.ftblibrary.ui.misc.AbstractButtonListScreen"
}, remap = false)
public abstract class QuestSearchMixin {

    @Inject(method = "getFilterText", at = @At("RETURN"), cancellable = true)
    private void ftbquestsearch$includeQuestContents(Widget widget, CallbackInfoReturnable<String> callback) {
        if (widget instanceof QuestObjectButtonAccessor button) {
            String contents = QuestSearchText.forObject(button.ftbquestsearch$getObject());
            if (!contents.isEmpty()) {
                callback.setReturnValue(callback.getReturnValue() + contents);
            }
        }
    }
}

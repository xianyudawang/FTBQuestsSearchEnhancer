package org.gtlcore.ftbquestsearch.mixin;

import dev.ftb.mods.ftbquests.quest.Quest;
import dev.ftb.mods.ftbquests.quest.TeamData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "dev.ftb.mods.ftbxmodcompat.ftbquests.recipemod_common.WrappedQuestCache", remap = false)
public abstract class QuestRewardLookupMixin {

    @Redirect(method = "lambda$rebuildWrappedQuestCache$1",
              at = @At(value = "INVOKE",
                       target = "Ldev/ftb/mods/ftbquests/quest/TeamData;canStartTasks(Ldev/ftb/mods/ftbquests/quest/Quest;)Z"))
    private boolean ftbquestsearch$allowSearchableQuestsBeforeUnlock(TeamData team, Quest quest) {
        // XMod Compat checks isSearchable immediately after this prerequisite check.
        return true;
    }
}

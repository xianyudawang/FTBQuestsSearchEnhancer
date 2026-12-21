package io.github.xianyudawang.ftbquestsearch.mixin;

import dev.ftb.mods.ftbquests.quest.Quest;
import dev.ftb.mods.ftbquests.quest.TeamData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "dev.ftb.mods.ftbxmodcompat.ftbquests.recipemod_common.WrappedQuestCache", remap = false)
public abstract class WrappedQuestCacheMixin {
    @Redirect(method = "lambda$rebuildWrappedQuestCache$0(Ldev/ftb/mods/ftbquests/client/ClientQuestFile;Ldev/ftb/mods/ftbquests/quest/Quest;)V",
              at = @At(value = "INVOKE",
                       target = "Ldev/ftb/mods/ftbquests/quest/TeamData;canStartTasks(Ldev/ftb/mods/ftbquests/quest/Quest;)Z"),
              require = 0, expect = 0)
    private boolean ftbquestsearch$allowSearchableQuestsBeforeUnlock(TeamData team, Quest quest) {
        // XMod Compat still checks isSearchable, showInRecipeMod and reward visibility.
        return true;
    }
}

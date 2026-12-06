package io.github.xianyudawang.ftbquestsearch.mixin;

import dev.ftb.mods.ftbquests.quest.QuestObjectBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets = "dev.ftb.mods.ftbquests.client.gui.SelectQuestObjectScreen$QuestObjectButton", remap = false)
public interface QuestObjectButtonAccessor {

    @Accessor("object")
    QuestObjectBase ftbquestsearch$getObject();
}

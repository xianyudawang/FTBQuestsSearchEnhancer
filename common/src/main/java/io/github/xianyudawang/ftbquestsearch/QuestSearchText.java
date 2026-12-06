package io.github.xianyudawang.ftbquestsearch;

import dev.ftb.mods.ftbquests.quest.Quest;
import dev.ftb.mods.ftbquests.quest.QuestLink;
import dev.ftb.mods.ftbquests.quest.QuestObjectBase;
import net.minecraft.network.chat.Component;

import java.util.Collection;
import java.util.Locale;

public final class QuestSearchText {

    private QuestSearchText() {}

    public static String forObject(QuestObjectBase object) {
        if (object instanceof QuestLink link) {
            object = link.getQuest().orElse(null);
        }
        if (!(object instanceof Quest quest)) {
            return "";
        }

        StringBuilder text = new StringBuilder();
        append(text, quest.getSubtitle());
        for (Component line : quest.getDescription()) {
            append(text, line);
        }
        appendChildren(text, quest.getTasks());
        appendChildren(text, quest.getRewards());
        return text.toString().toLowerCase(Locale.ROOT);
    }

    private static void appendChildren(StringBuilder text, Collection<? extends QuestObjectBase> children) {
        for (QuestObjectBase child : children) {
            append(text, child.getTitle());
            append(text, child.getAltTitle());
        }
    }

    private static void append(StringBuilder text, Component component) {
        text.append(' ').append(component.getString());
    }
}

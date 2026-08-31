package me.RedEagle3.rankProgression.Utils;

import me.RedEagle3.rankProgression.Managers.RankManager;
import me.RedEagle3.rankProgression.Models.RankMilestone;

public class TextFormatter {

    public static String capitalize(String s) {

        if (s == null || s.isEmpty()) return s;

        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }

    public static String color(String text) {
        return org.bukkit.ChatColor.translateAlternateColorCodes('&', text);
    }

    public static String getRankPrintLine(RankManager rankManager, int rankIndex) {

        if (rankIndex < 0) {
            return "§7[§fUnranked§7]";
        }

        RankMilestone rank = rankManager.getRank(rankIndex);

        if (rank == null) {
            return "§7[§fUnknown§7]";
        }

        String color = TextFormatter.color(rank.getColor());
        String name = TextFormatter.capitalize(rank.getRankName());

        return "§7[" + color + name + "§7]";
    }
}

package org.example;

import java.util.List;

public class Stats {

    private static final List<Minion> minions = List.of(
            new Minion("Iron", 12, 567, 1, true, 1),
            new Minion("Mithril", 70, 384, 1, false, 1),
            new Minion("Coal", 12, 576, 1, true, 1),
            new Minion("Diamond", 25, 384, 1, true, 1),
            new Minion("Redstone", 25, 384, 4.5, false, 2),
            new Minion("Gold", 18, 576, 1, false, 1)
    );

    static void printTimePerItem(String target) {
        System.out.println("\nTime per item:");
        Recepies.rawNeeds(target).forEach((item, amount) ->
                System.out.println(item + ": " + describe(item, amount)));
    }

    private static String describe(String item, int amount) {
        double perDay = minions.stream()
                .filter(minion -> minion.item().equals(item))
                .mapToDouble(Minion::perDay)
                .sum();

        if (perDay == 0) return amount + " needed, no minion";

        return String.format("%d needed, %.0f/day → %.1f days", amount, perDay, amount / perDay);
    }
}

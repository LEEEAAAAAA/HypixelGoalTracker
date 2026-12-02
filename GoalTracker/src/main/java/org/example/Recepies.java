package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Recepies {

    static final Map<String, Map<String, Integer>> recipes = new HashMap<>();
    static final Map<String, Integer> inventory = new HashMap<>();

    static {
        recipes.put("Drill", Map.of("Mithril Bar", 3, "Tube", 1, "Drill Monitor", 1));
        recipes.put("Mithril Bar", Map.of("Enchanted Mithril", 160));
        recipes.put("Enchanted Mithril", Map.of("Mithril", 160));

        recipes.put("Tube", Map.of("Enchanted Coal Block", 2));
        recipes.put("Enchanted Coal Block", Map.of("Enchanted Coal", 160));
        recipes.put("Enchanted Coal", Map.of("Coal", 160));

        recipes.put("Drill Monitor", Map.of("Golden Plate", 1, "Enchanted Redstone Block", 3, "Enchanted Iron Block", 1, "Treasurite", 10));
        recipes.put("Golden Plate", Map.of("Enchanted Gold Block", 2, "Refined Diamond", 1, "Glacite Jewel", 5));
        recipes.put("Enchanted Gold Block", Map.of("Enchanted Gold", 160));
        recipes.put("Enchanted Gold", Map.of("Gold", 160));

        recipes.put("Refined Diamond", Map.of("Enchanted Diamond Block", 2));
        recipes.put("Enchanted Diamond Block", Map.of("Enchanted Diamond", 160));
        recipes.put("Enchanted Diamond", Map.of("Diamond", 160));

        recipes.put("Enchanted Iron Block", Map.of("Enchanted Iron", 160));
        recipes.put("Enchanted Iron", Map.of("Iron", 160));
    }

    static void addItem(String item, int amount) {
        inventory.merge(item, amount, Integer::sum);
        System.out.println("Added " + amount + "x " + item);
    }

    static void printNeeds(String target) {
        Map<String, Integer> available = new HashMap<>(inventory);
        Map<String, Integer> stillNeeded = new TreeMap<>();

        breakDown(target, 1, "", available, stillNeeded);

        System.out.println("\nStill needed:");
        stillNeeded.forEach((item, amount) ->
                System.out.println(amount + "x " + item));
    }

    private static void breakDown(String item, int amount, String indent,
                                  Map<String, Integer> available,
                                  Map<String, Integer> stillNeeded) {
        int owned = available.getOrDefault(item, 0);
        int used = Math.min(owned, amount);
        int missing = amount - used;
        available.put(item, owned - used);

        if (missing == 0) {
            System.out.println(indent + "✓ " + item);
            return;
        }

        System.out.println(indent + missing + "x " + item);

        if (!recipes.containsKey(item)) {
            stillNeeded.merge(item, missing, Integer::sum);
            return;
        }

        recipes.get(item).forEach((ingredient, count) ->
                breakDown(ingredient, count * missing, indent + "   ", available, stillNeeded));
    }
}
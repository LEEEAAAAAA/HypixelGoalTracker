package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Recepies {

    private static final Map<String, Map<String, Integer>> recipes = new HashMap<>();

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

        recipes.put("Enchanted Redstone Block", Map.of("Enchanted Redstone", 160));
        recipes.put("Enchanted Redstone", Map.of("Redstone", 160));
    }

    static void printNeeds(String target, boolean detailed) {
        List<String> tree = new ArrayList<>();
        Map<String, Integer> stillNeeded = calculate(target, detailed, tree);

        tree.forEach(System.out::println);

        System.out.println("\nStill needed:");
        stillNeeded.forEach((item, amount) ->
                System.out.println(amount + "x " + item));
    }

    static Map<String, Integer> rawNeeds(String target) {
        return calculate(target, true, new ArrayList<>());
    }

    private static Map<String, Integer> calculate(String target, boolean detailed, List<String> tree) {
        Map<String, Integer> available = Inventory.copy();
        Map<String, Integer> stillNeeded = new TreeMap<>();

        breakDown(target, 1, "", detailed, available, stillNeeded, tree);

        return stillNeeded;
    }

    private static void breakDown(String item, int amount, String indent, boolean detailed,
                                  Map<String, Integer> available,
                                  Map<String, Integer> stillNeeded,
                                  List<String> tree) {
        int owned = available.getOrDefault(item, 0);
        int used = Math.min(owned, amount);
        int missing = amount - used;
        available.put(item, owned - used);

        if (missing == 0) {
            tree.add(indent + "✓ " + item);
            return;
        }

        tree.add(indent + missing + "x " + item);

        if (isBaseItem(item) || (!detailed && isLastCraftStep(item))) {
            stillNeeded.merge(item, missing, Integer::sum);
            return;
        }

        recipes.get(item).forEach((ingredient, count) ->
                breakDown(ingredient, count * missing, indent + "   ", detailed, available, stillNeeded, tree));
    }

    private static boolean isBaseItem(String item) {
        return !recipes.containsKey(item);
    }

    private static boolean isLastCraftStep(String item) {
        return recipes.get(item).keySet().stream().allMatch(Recepies::isBaseItem);
    }
}
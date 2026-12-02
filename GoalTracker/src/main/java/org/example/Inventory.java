package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Inventory {

    private static final Path SAVE_FILE = Path.of("inventory.txt");
    private static final Map<String, Integer> items = new HashMap<>();

    static void load() {
        if (!Files.exists(SAVE_FILE)) return;

        try {
            Files.readAllLines(SAVE_FILE).forEach(line -> {
                String[] parts = line.split("=");
                items.put(parts[0], Integer.parseInt(parts[1]));
            });
        } catch (IOException e) {
            System.out.println("Could not load inventory.");
        }
    }

    static void add(String item, int amount) {
        items.merge(item, amount, Integer::sum);
        save();
        System.out.println("Added " + amount + "x " + item);
    }

    static Map<String, Integer> copy() {
        return new HashMap<>(items);
    }

    static void print() {
        System.out.println("\nYou have:");

        if (items.isEmpty()) {
            System.out.println("Nothing yet.");
            return;
        }

        new TreeMap<>(items).forEach((item, amount) ->
                System.out.println(amount + "x " + item));
    }

    private static void save() {
        List<String> lines = items.entrySet().stream()
                .map(e -> e.getKey() + "=" + e.getValue())
                .toList();

        try {
            Files.write(SAVE_FILE, lines);
        } catch (IOException e) {
            System.out.println("Could not save inventory.");
        }
    }
}
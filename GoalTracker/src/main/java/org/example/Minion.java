package org.example;

public record Minion(String item, int secondsPerAction, int storage,
                     double dropsPerHarvest, boolean compactor, int count) {

    private static final double ACTIVE_HOURS = 4;
    private static final double IDLE_HOURS = 20;

    double perDay() {
        double perSecond = count * dropsPerHarvest / (secondsPerAction * 2.0);
        double capacity = storage * (compactor ? 9 : 1) * count;

        double active = perSecond * ACTIVE_HOURS * 3600;
        double idle = Math.min(capacity, perSecond * IDLE_HOURS * 3600);

        return active + idle;
    }
}

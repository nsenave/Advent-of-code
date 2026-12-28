package fr.nsenave.aoc2026.day06;

public record Instruction(Integer light, Integer[] lights) {

    public static Instruction from(String inputLine) {
        String[] parts = inputLine.split("-");
        Integer light = Integer.parseInt(parts[0]);
        String[] values = parts[1].split(",");
        Integer[] lights = new Integer[values.length];
        for (int i = 0; i < values.length; i ++) {
            lights[i] = Integer.parseInt(values[i]);
        }
        return new Instruction(light, lights);
    }

}

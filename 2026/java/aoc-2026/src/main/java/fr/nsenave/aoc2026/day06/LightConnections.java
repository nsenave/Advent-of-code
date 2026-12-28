package fr.nsenave.aoc2026.day06;

import java.util.*;

public class LightConnections {

    private final Map<Integer, Set<Integer>> connections = new HashMap<>();

    public static LightConnections from(InstructionManual instructionManual) {
        LightConnections lightConnections = new LightConnections();
        for (Instruction instruction : instructionManual.instructions()) {
            // Connection light -> lights
            lightConnections.getOrCreate(instruction.light())
                    .addAll(Arrays.asList(instruction.lights()));
            // Connection in the other direction
            for (Integer light : instruction.lights()) {
                lightConnections.getOrCreate(light).add(instruction.light());
            }
        }
        return lightConnections;
    }

    public Set<Integer> getOrCreate(Integer light) {
        if (! connections.containsKey(light))
            connections.put(light, new HashSet<>());
        return connections.get(light);
    }

    public Set<Integer> get(Integer light) {
        return connections.get(light);
    }

    public int size() {
        return connections.size();
    }

    public int leastConnectionCount() {
        Integer leastConnected = null;
        int minConnections = Integer.MAX_VALUE;
        for (Integer light : connections.keySet()) {
            Set<Integer> lights = connections.get(light);
            int size = lights.size();
            if (size < minConnections) {
                minConnections = size;
                leastConnected = light;
            }
        }
        if (leastConnected == null)
            throw new IllegalStateException("Least connected light not found.");
        return minConnections;
    }

    public void removeLights(int connectionCount) {
        List<Integer> forRemoval = new ArrayList<>();
        for (Integer light : connections.keySet()) {
            if (connections.get(light).size() == connectionCount)
                forRemoval.add(light);
        }
        for (Integer light : forRemoval) {
            removeLight(light);
        }
    }

    public void removeLight(Integer light) {
        for (Set<Integer> lights : connections.values()) {
            lights.remove(light);
        }
        connections.remove(light);
    }

    public Integer getLastRemaining() {
        if (connections.size() > 1)
            throw new IllegalStateException("Multiple entries still.");
        return connections.keySet().iterator().next();
    }
}

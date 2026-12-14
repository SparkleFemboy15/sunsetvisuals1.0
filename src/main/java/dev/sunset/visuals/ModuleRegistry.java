package dev.sunset.visuals;

import java.util.*;

public final class ModuleRegistry {
    private static final Map<String, List<VisualModule>> MODULES = new LinkedHashMap<>();
    private static boolean registered;
    private ModuleRegistry() {}

    public static void add(String category, String name, String description) {
        MODULES.computeIfAbsent(category, ignored -> new ArrayList<>())
                .add(new VisualModule(name, description, false));
    }
    public static Set<String> categories() { return Collections.unmodifiableSet(MODULES.keySet()); }
    public static List<VisualModule> modules(String category) {
        return Collections.unmodifiableList(MODULES.getOrDefault(category, List.of()));
    }
    public static void registerDefaults() {
        if (registered) return;
        registered = true;
        add("Visuals", "FullBright", "Adjusts client-side world brightness.");
        add("Visuals", "Motion Blur", "Configurable camera motion blur effect.");
        add("Visuals", "Custom FOV", "Custom field-of-view control.");
        add("Visuals", "Crosshair", "Custom crosshair appearance and behavior.");
        add("Visuals", "Block Overlay", "Custom block selection outline.");
        add("Visuals", "World Particles", "Configurable ambient world particles.");
        add("Visuals", "Atmosphere", "World atmosphere and color adjustments.");
        add("Visuals", "Item Physics", "Client-side dropped-item motion style.");
        add("Visuals", "Hit Color", "Custom hit feedback colors.");
        add("Visuals", "Hit Effect", "Visual feedback when a hit is registered.");
        add("Visuals", "Armor Tint", "Custom armor color tinting.");
        add("Visuals", "Custom Hand", "First-person hand rendering options.");
        add("Visuals", "Aspect Ratio", "Custom game view aspect ratio.");
        add("HUD", "HUD Editor", "Move and configure visual HUD elements.");
        add("HUD", "Target Info", "Configurable target information panel.");
        add("HUD", "Damage Numbers", "Floating damage number display.");
        add("HUD", "Totem Tracker", "Tracks totem pops in the current session.");
        add("HUD", "Keybinds", "Displays currently pressed keybinds.");
        add("HUD", "Notifications", "Animated client notifications.");
        add("Cosmetics", "China Hat", "Optional cosmetic hat above the player.");
        add("Cosmetics", "Jump Circle", "Circle effect when landing from a jump.");
        add("Cosmetics", "Trails", "Configurable cosmetic movement trails.");
        add("Cosmetics", "Custom Cape", "Client-side cape appearance options.");
        add("Utilities", "FreeLook", "Camera look controls independent of player rotation.");
        add("Utilities", "Fullbright Toggle", "Quick brightness toggle.");
        add("Utilities", "Low HP Alert", "Visual low-health notification.");
        add("Utilities", "Buff Notify", "Potion-effect notifications.");
        add("Utilities", "Death Coordinates", "Shows the last death location.");
        add("Utilities", "Performance", "Client performance and render settings.");
    }
}

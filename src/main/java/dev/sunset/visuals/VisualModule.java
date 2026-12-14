package dev.sunset.visuals;

public final class VisualModule {
    private final String name;
    private final String description;
    private boolean enabled;

    public VisualModule(String name, String description, boolean enabled) {
        this.name = name;
        this.description = description;
        this.enabled = enabled;
    }
    public String name() { return name; }
    public String description() { return description; }
    public boolean enabled() { return enabled; }
    public void toggle() { enabled = !enabled; }
}

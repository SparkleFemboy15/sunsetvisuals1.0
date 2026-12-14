package dev.sunset.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public final class SunsetClickGui extends Screen {
    private static final int BG = 0xF012121A;
    private static final int PANEL = 0xF01C1C28;
    private static final int PANEL_HOVER = 0xFF292938;
    private static final int ACCENT = 0xFFFF8A45;
    private static final int TEXT = 0xFFF4F1F0;
    private static final int MUTED = 0xFFAAA5B0;
    private String selectedCategory = "Visuals";
    private final List<Row> rows = new ArrayList<>();
    private int panelX, panelY, panelW = 430, panelH = 286;

    public SunsetClickGui() { super(Text.literal("Sunset Visuals")); }

    @Override
    protected void init() {
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
        rebuildRows();
    }

    private void rebuildRows() {
        rows.clear();
        int y = panelY + 72;
        for (VisualModule module : ModuleRegistry.modules(selectedCategory)) {
            rows.add(new Row(module, panelX + 154, y, panelW - 174, 25));
            y += 30;
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0x9907070D);
        ctx.fill(panelX, panelY, panelX + panelW, panelY + panelH, BG);
        ctx.fill(panelX, panelY, panelX + panelW, panelY + 3, ACCENT);
        ctx.fill(panelX + 12, panelY + 14, panelX + 15, panelY + 48, ACCENT);
        ctx.drawText(textRenderer, "SUNSET", panelX + 24, panelY + 15, TEXT, false);
        ctx.drawText(textRenderer, "VISUALS", panelX + 24 + textRenderer.getWidth("SUNSET") + 5, panelY + 15, ACCENT, false);
        ctx.drawText(textRenderer, "1.21.11  •  RIGHT SHIFT", panelX + 24, panelY + 32, MUTED, false);
        ctx.fill(panelX + 12, panelY + 58, panelX + panelW - 12, panelY + 59, 0x553D3945);

        int cy = panelY + 72;
        for (String category : ModuleRegistry.categories()) {
            boolean active = category.equals(selectedCategory);
            int x1 = panelX + 12, x2 = panelX + 139;
            ctx.fill(x1, cy, x2, cy + 27, active ? 0xFF352A2A : PANEL);
            if (active) ctx.fill(x1, cy, x1 + 3, cy + 27, ACCENT);
            ctx.drawText(textRenderer, category, x1 + 12, cy + 9, active ? TEXT : MUTED, false);
            cy += 32;
        }

        ctx.drawText(textRenderer, selectedCategory, panelX + 154, panelY + 59, TEXT, false);
        ctx.drawText(textRenderer, "Toggle modules • More settings coming next", panelX + 154, panelY + 72, MUTED, false);
        for (Row row : rows) {
            boolean hover = mouseX >= row.x && mouseX <= row.x + row.w && mouseY >= row.y && mouseY <= row.y + row.h;
            ctx.fill(row.x, row.y, row.x + row.w, row.y + row.h, hover ? PANEL_HOVER : PANEL);
            ctx.drawText(textRenderer, row.module.name(), row.x + 9, row.y + 8, row.module.enabled() ? ACCENT : TEXT, false);
            String state = row.module.enabled() ? "ON" : "OFF";
            int sw = textRenderer.getWidth(state);
            ctx.drawText(textRenderer, state, row.x + row.w - sw - 9, row.y + 8, row.module.enabled() ? ACCENT : MUTED, false);
        }
        ctx.drawText(textRenderer, "Independent project • Original Sunset interface", panelX + 12, panelY + panelH - 17, MUTED, false);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();
        if (click.button() != 0) return super.mouseClicked(click, doubled);
        int cy = panelY + 72;
        for (String category : ModuleRegistry.categories()) {
            if (mouseX >= panelX + 12 && mouseX <= panelX + 139 && mouseY >= cy && mouseY <= cy + 27) {
                selectedCategory = category;
                rebuildRows();
                return true;
            }
            cy += 32;
        }
        for (Row row : rows) {
            if (mouseX >= row.x && mouseX <= row.x + row.w && mouseY >= row.y && mouseY <= row.y + row.h) {
                row.module.toggle();
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (input.key() == GLFW.GLFW_KEY_ESCAPE) { close(); return true; }
        return super.keyPressed(input);
    }

    @Override public boolean shouldPause() { return false; }

    private record Row(VisualModule module, int x, int y, int w, int h) {}
}

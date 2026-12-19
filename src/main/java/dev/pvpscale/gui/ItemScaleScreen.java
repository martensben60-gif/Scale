package dev.pvpscale.gui;

import net.minecraft.client.gui.Click;
import dev.pvpscale.ScaleConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class ItemScaleScreen extends Screen {
    private final List<String> itemIds = new ArrayList<>();
    private int selectedIndex;
    private int page;
    private static final int ROWS = 9;
    private float previewScale = 1.0f;

    public ItemScaleScreen() {
        super(Text.literal("PvP Item Scale"));
    }

    @Override
    protected void init() {
        if (itemIds.isEmpty()) {
            for (Identifier id : Registries.ITEM.getIds()) itemIds.add(id.toString());
            itemIds.sort(Comparator.naturalOrder());
        }
        selectedIndex = Math.max(0, Math.min(selectedIndex, itemIds.size() - 1));
        syncScale();
    }

    private String selectedId() {
        return itemIds.isEmpty() ? "minecraft:air" : itemIds.get(selectedIndex);
    }

    private void syncScale() {
        previewScale = ScaleConfig.getScale(selectedId());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int cx = width / 2;
        int panelW = Math.min(520, width - 24);
        int left = cx - panelW / 2;
        int top = Math.max(12, height / 2 - 150);
        int right = left + panelW;

        context.fill(0, 0, width, height, 0x99050912);
        context.fill(left, top, right, top + 300, 0xF0181D2B);
        context.fill(left, top, right, top + 38, 0xFF242D43);
        context.drawTextWithShadow(textRenderer, Text.literal("PvP ITEM SCALE"), left + 14, top + 14, 0xFF75E6FF);
        context.drawTextWithShadow(textRenderer, Text.literal("RIGHT SHIFT  •  Itemgröße nur in deiner Ich-Perspektive"), left + 14, top + 47, 0xFFB8C2D8);

        int listLeft = left + 14;
        int listTop = top + 72;
        int listW = panelW / 2 - 20;
        context.drawTextWithShadow(textRenderer, Text.literal("ITEMS"), listLeft, listTop - 14, 0xFFFFFFFF);

        int start = page * ROWS;
        for (int row = 0; row < ROWS; row++) {
            int index = start + row;
            int y = listTop + row * 21;
            if (index >= itemIds.size()) break;
            boolean selected = index == selectedIndex;
            context.fill(listLeft, y - 3, listLeft + listW, y + 15, selected ? 0xFF24536A : 0xFF20283A);
            String label = ScaleConfig.displayName(itemIds.get(index));
            if (label.length() > 25) label = label.substring(0, 22) + "...";
            context.drawTextWithShadow(textRenderer, Text.literal(label), listLeft + 6, y, selected ? 0xFF8DEBFF : 0xFFE0E6F2);
        }

        int rightX = left + panelW / 2 + 8;
        int rightW = right - rightX - 14;
        context.drawTextWithShadow(textRenderer, Text.literal("AUSGEWÄHLTES ITEM"), rightX, listTop - 14, 0xFFFFFFFF);
        String selectedName = ScaleConfig.displayName(selectedId());
        context.drawTextWithShadow(textRenderer, Text.literal(selectedName), rightX, listTop + 12, 0xFF8DEBFF);
        context.drawTextWithShadow(textRenderer, Text.literal(String.format(java.util.Locale.ROOT, "%.0f%%", previewScale * 100)), rightX, listTop + 49, 0xFFFFFFFF);

        int barY = listTop + 83;
        context.fill(rightX, barY, rightX + rightW, barY + 8, 0xFF39445B);
        int knobX = rightX + Math.round((previewScale - 0.25f) / 1.75f * rightW);
        context.fill(rightX, barY, knobX, barY + 8, 0xFF35C8E8);
        context.fill(knobX - 3, barY - 4, knobX + 4, barY + 12, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("25%"), rightX, barY + 17, 0xFFB8C2D8);
        context.drawTextWithShadow(textRenderer, Text.literal("200%"), rightX + rightW - 30, barY + 17, 0xFFB8C2D8);

        drawButton(context, rightX, barY + 48, 34, 22, "-");
        drawButton(context, rightX + 42, barY + 48, 34, 22, "+");
        drawButton(context, rightX + 84, barY + 48, Math.max(50, rightW - 84), 22, "RESET");

        drawButton(context, left + 14, top + 270, 70, 20, "<");
        context.drawTextWithShadow(textRenderer, Text.literal("Seite " + (page + 1) + " / " + Math.max(1, (itemIds.size() + ROWS - 1) / ROWS)), left + 94, top + 276, 0xFFB8C2D8);
        drawButton(context, left + panelW - 84, top + 270, 70, 20, ">");
        context.drawTextWithShadow(textRenderer, Text.literal("ESC zum Schließen • Änderungen werden automatisch gespeichert"), left + 14, top + 250, 0xFF9BA8BE);
        super.render(context, mouseX, mouseY, delta);
    }

    private void drawButton(DrawContext context, int x, int y, int w, int h, String label) {
        context.fill(x, y, x + w, y + h, 0xFF304158);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal(label), x + w / 2, y + 6, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
    double mouseX = click.x();
    double mouseY = click.y();
    int button = click.button();
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        int cx = width / 2;
        int panelW = Math.min(520, width - 24);
        int left = cx - panelW / 2;
        int top = Math.max(12, height / 2 - 150);
        int listLeft = left + 14;
        int listTop = top + 72;
        int listW = panelW / 2 - 20;

        for (int row = 0; row < ROWS; row++) {
            int index = page * ROWS + row;
            int y = listTop + row * 21;
            if (index < itemIds.size() && inside(mouseX, mouseY, listLeft, y - 3, listW, 18)) {
                selectedIndex = index;
                syncScale();
                return true;
            }
        }

        int rightX = left + panelW / 2 + 8;
        int rightW = left + panelW - rightX - 14;
        int barY = listTop + 83;
        if (inside(mouseX, mouseY, rightX - 3, barY - 7, rightW + 6, 22)) {
            setFromMouse(mouseX, rightX, rightW);
            return true;
        }
        if (inside(mouseX, mouseY, rightX, barY + 45, 34, 26)) {
            updateScale(previewScale - 0.05f);
            return true;
        }
        if (inside(mouseX, mouseY, rightX + 42, barY + 45, 34, 26)) {
            updateScale(previewScale + 0.05f);
            return true;
        }
        if (inside(mouseX, mouseY, rightX + 84, barY + 45, Math.max(50, rightW - 84), 26)) {
            updateScale(1.0f);
            return true;
        }
        if (inside(mouseX, mouseY, left + 14, top + 270, 70, 20)) {
            page = Math.max(0, page - 1);
            return true;
        }
        if (inside(mouseX, mouseY, left + panelW - 84, top + 270, 70, 20)) {
            int pages = Math.max(1, (itemIds.size() + ROWS - 1) / ROWS);
            page = Math.min(pages - 1, page + 1);
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    private void setFromMouse(double mouseX, int x, int w) {
        float value = 0.25f + (float) ((mouseX - x) / w) * 1.75f;
        updateScale(value);
    }

    private void updateScale(float value) {
        previewScale = ScaleConfig.clamp(value);
        ScaleConfig.setScale(selectedId(), previewScale);
    }

    private boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}

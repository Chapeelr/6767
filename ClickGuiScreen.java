package com.nova.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class ClickGuiScreen extends Screen {
    public ClickGuiScreen() { super(Text.literal("Nova Client")); }
    @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = this.width / 2 - 105;
        int top = 35;
        context.fill(left, top, left + 210, top + 28, 0xEE171923);
        context.drawTextWithShadow(this.textRenderer, "NOVA CLIENT  |  1.21.11", left + 10, top + 10, 0xFF65D6FF);
        int y = top + 36;
        String lastCategory = "";
        for (Module module : NovaClient.MODULES) {
            if (!module.category().equals(lastCategory)) {
                context.fill(left, y, left + 210, y + 19, 0xCC252A38);
                context.drawTextWithShadow(this.textRenderer, module.category(), left + 8, y + 5, 0xFFFFC857);
                y += 21; lastCategory = module.category();
            }
            int color = module.enabled() ? 0xCC164C43 : 0xCC202431;
            context.fill(left, y, left + 210, y + 19, color);
            context.drawTextWithShadow(this.textRenderer, module.name(), left + 10, y + 5, 0xFFFFFFFF);
            context.drawTextWithShadow(this.textRenderer, module.enabled() ? "ON" : "OFF", left + 177, y + 5,
                    module.enabled() ? 0xFF65FF9A : 0xFFFF7777);
            y += 20;
        }
        context.drawTextWithShadow(this.textRenderer, "Right Shift: close/open  |  Click module to toggle", left - 25, this.height - 22, 0xFFB8BBC7);
        super.render(context, mouseX, mouseY, delta);
    }
    @Override public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int left = this.width / 2 - 105;
            int y = 35 + 36;
            String lastCategory = "";
            for (Module module : NovaClient.MODULES) {
                if (!module.category().equals(lastCategory)) { y += 21; lastCategory = module.category(); }
                if (mouseX >= left && mouseX <= left + 210 && mouseY >= y && mouseY <= y + 19) {
                    module.toggle(); return true;
                }
                y += 20;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
    @Override public boolean shouldPause() { return false; }
}

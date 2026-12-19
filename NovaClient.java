package com.nova.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import java.util.ArrayList;
import java.util.List;

public final class NovaClient implements ClientModInitializer {
    public static final List<Module> MODULES = new ArrayList<>();
    private static KeyBinding clickGuiKey;
    private static double previousGamma = 0.5;
    private static boolean fullBrightWasEnabled = false;

    @Override public void onInitializeClient() {
        MODULES.add(new Module("FullBright", "Render", false));
        MODULES.add(new Module("Watermark", "HUD", true));
        MODULES.add(new Module("KeyBinds", "HUD", true));
        MODULES.add(new Module("Crosshair", "HUD", false));
        MODULES.add(new Module("ChinaHat", "Visuals", false));
        MODULES.add(new Module("JumpCircles", "Visuals", false));
        MODULES.add(new Module("Trails", "Visuals", false));
        MODULES.add(new Module("Particles", "Visuals", false));
        MODULES.add(new Module("WorldTime", "World", false));
        MODULES.add(new Module("CustomFog", "Render", false));
        MODULES.add(new Module("NoRender", "Render", false));
        clickGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.novaclient.clickgui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.novaclient"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (clickGuiKey.wasPressed()) client.setScreen(new ClickGuiScreen());
            Module fullBright = getModule("FullBright");
            if (client.options != null && fullBright != null) {
                if (fullBright.enabled() && !fullBrightWasEnabled) {
                    previousGamma = client.options.getGamma().getValue();
                    client.options.getGamma().setValue(16.0);
                } else if (!fullBright.enabled() && fullBrightWasEnabled) {
                    client.options.getGamma().setValue(previousGamma);
                }
                fullBrightWasEnabled = fullBright.enabled();
            }
        });
    }
    public static Module getModule(String name) {
        return MODULES.stream().filter(m -> m.name().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}

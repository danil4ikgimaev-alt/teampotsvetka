package totemswap;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class Teammates implements ClientModInitializer {
    public static final Set<String> NICKS = new HashSet<>();

    @Override
    public void onInitializeClient() {
        KeyBinding open = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.totemswap.team", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_6,
                KeyBinding.Category.create(Identifier.of("totemswap", "team"))));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (open.wasPressed()) client.setScreen(new TeamScreen());
        });
    }

    // обводим только тиммейта, которого реально видно (не сквозь стены)
    public static boolean highlighted(Entity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        return client.player != null && entity != client.player
                && entity instanceof PlayerEntity p
                && NICKS.contains(p.getGameProfile().name().toLowerCase(Locale.ROOT))
                && client.player.canSee(p);
    }
}

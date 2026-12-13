package mod.netpix.plumepixmod;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@EventBusSubscriber(modid = "netpixelmod", bus = EventBusSubscriber.Bus.GAME)
public class WelcomeMessage {

    private static final Path CONFIG = Path.of("config", "netpixelmod-server.toml");
    private static final Pattern ENTRY = Pattern.compile("^(\\w+)\\s*=\\s*(.*)$");

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (player.level().isClientSide) return;

        String raw = readConfig().replace("%player%", player.getName().getString());
        player.sendSystemMessage(parse(raw, player.registryAccess()));
    }

    private static Component parse(String raw, net.minecraft.core.HolderLookup.Provider registries) {
        String s = raw.trim();
        if (s.startsWith("{") || s.startsWith("[")) {
            try {
                JsonElement el = JsonParser.parseString(s);
                return Component.Serializer.fromJson(el, registries);
            } catch (Exception ignored) {}
        }
        return Component.literal(s);
    }

    private static String readConfig() {
        String def = "Добро пожаловать на сервер, %player%!";
        try {
            if (Files.notExists(CONFIG)) {
                Files.createDirectories(CONFIG.getParent());
                Files.writeString(CONFIG, """
                        # Приветствие игроку при входе. %player% = ник игрока.
                        # Можно обычный текст с §-кодами или JSON как в /tellraw.
                        welcomeMessage = "Добро пожаловать на сервер, %player%!"
                        """);
            }
            for (String line : Files.readString(CONFIG).split("\n")) {
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#") || trimmed.startsWith("[")) continue;
                Matcher m = ENTRY.matcher(trimmed);
                if (m.matches() && m.group(1).equals("welcomeMessage")) {
                    String value = m.group(2).trim();
                    if (value.startsWith("\"") && value.endsWith("\"") && value.length() >= 2) {
                        value = value.substring(1, value.length() - 1)
                                .replace("\\\"", "\"")
                                .replace("\\\\", "\\");
                    }
                    return value;
                }
            }
        } catch (IOException ignored) {}
        return def;
    }
}
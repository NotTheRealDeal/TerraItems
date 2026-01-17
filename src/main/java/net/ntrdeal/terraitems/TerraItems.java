package net.ntrdeal.terraitems;

import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import net.ntrdeal.terraitems.interactions.TeleportToSpawnInteraction;
import org.jetbrains.annotations.NotNull;

public class TerraItems extends JavaPlugin {
    public TerraItems(@NotNull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        super.setup();
        Interaction.CODEC.register("TeleportSpawn", TeleportToSpawnInteraction.class, TeleportToSpawnInteraction.CODEC);
    }
}

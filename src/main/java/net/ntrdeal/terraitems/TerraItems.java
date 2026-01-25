package net.ntrdeal.terraitems;

import com.hypixel.hytale.assetstore.event.LoadedAssetsEvent;
import com.hypixel.hytale.assetstore.map.IndexedLookupTableAssetMap;
import com.hypixel.hytale.server.core.modules.entitystats.asset.EntityStatType;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import net.ntrdeal.terraitems.entity.ModStats;
import net.ntrdeal.terraitems.entity.system.BrightnessSystem;
import net.ntrdeal.terraitems.interactions.TeleportToSpawnInteraction;
import org.jetbrains.annotations.NotNull;

public class TerraItems extends JavaPlugin {
    public TerraItems(@NotNull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        super.setup();
        this.getEventRegistry().register(LoadedAssetsEvent.class, EntityStatType.class, this::statsLoaded);
        this.getEntityStoreRegistry().registerSystem(new BrightnessSystem());
        Interaction.CODEC.register("TeleportSpawn", TeleportToSpawnInteraction.class, TeleportToSpawnInteraction.CODEC);
    }

    @Override
    protected void start() {
        super.start();
        ModStats.update();
    }

    private void statsLoaded(LoadedAssetsEvent<String, EntityStatType, IndexedLookupTableAssetMap<String, EntityStatType>> event) {
        ModStats.update();
    }
}

package net.ntrdeal.terraitems.entity.system;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.tick.EntityTickingSystem;
import com.hypixel.hytale.protocol.ColorLight;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.entity.component.DynamicLight;
import com.hypixel.hytale.server.core.modules.entitystats.EntityStatMap;
import com.hypixel.hytale.server.core.modules.entitystats.EntityStatValue;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import net.ntrdeal.terraitems.entity.ModStats;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BrightnessSystem extends EntityTickingSystem<EntityStore> {
    private final ComponentType<EntityStore, EntityStatMap> statMapType = EntityStatMap.getComponentType();
    private final ComponentType<EntityStore, Player> playerType = Player.getComponentType();
    private final ComponentType<EntityStore, DynamicLight> dynamicLightType = DynamicLight.getComponentType();
    private final Query<EntityStore> query = Query.and(this.statMapType, this.playerType);

    @Override
    public void tick(
            float dt,
            int index,
            @NotNull ArchetypeChunk<EntityStore> archetypeChunk,
            @NotNull Store<EntityStore> store,
            @NotNull CommandBuffer<EntityStore> commandBuffer) {
        if (archetypeChunk.getComponent(index, this.statMapType) instanceof EntityStatMap statMap) {
            float brightness = statMap.get(ModStats.brightness()) instanceof EntityStatValue value ? value.get() : 0f;
            DynamicLight light = archetypeChunk.getComponent(index, this.dynamicLightType);

            if (brightness > 0f) {
                if (light == null) commandBuffer.putComponent(archetypeChunk.getReferenceTo(index), this.dynamicLightType, new DynamicLight(getLight(brightness)));
                else if (!isEqual(light.getColorLight(), brightness)) light.setColorLight(getLight(brightness));
            } else if (light != null) commandBuffer.removeComponent(archetypeChunk.getReferenceTo(index), this.dynamicLightType);
        }
    }

    private static ColorLight getLight(float brightness) {
        byte r = (byte) (brightness * 15);
        byte g = (byte) (brightness * 14);
        byte b = (byte) (brightness * 11);
        return new ColorLight((byte) 0, r, g, b);
    }

    private static boolean isEqual(ColorLight light, float brightness) {
        return light.red == brightness * 15;
    }

    @Override
    public @Nullable Query<EntityStore> getQuery() {
        return this.query;
    }

    @Override
    public boolean isParallel(int archetypeChunkSize, int taskCount) {
        return EntityTickingSystem.maybeUseParallel(archetypeChunkSize, taskCount);
    }
}
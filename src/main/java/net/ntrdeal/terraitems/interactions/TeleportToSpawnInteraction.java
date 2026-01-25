package net.ntrdeal.terraitems.interactions;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.entity.component.HeadRotation;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;

public class TeleportToSpawnInteraction extends SimpleInstantInteraction {
    public static final BuilderCodec<TeleportToSpawnInteraction> CODEC = BuilderCodec.builder(TeleportToSpawnInteraction.class, TeleportToSpawnInteraction::new, SimpleInstantInteraction.CODEC).documentation("Returns a player to their spawn point").build();

    @Override
    protected void firstRun(@Nonnull InteractionType type, @Nonnull InteractionContext context, @Nonnull CooldownHandler cooldownHandler) {
        Ref<EntityStore> ref = context.getEntity();
        if (context.getCommandBuffer() instanceof CommandBuffer<EntityStore> commandBuffer && commandBuffer.getComponent(ref, Player.getComponentType()) instanceof Player player && player.getWorld() instanceof World world) {

            Player.getRespawnPosition(ref, world.getName(), commandBuffer).thenAcceptAsync(transform -> {
                if (ref.isValid()) {
                    Teleport teleport = Teleport.createForPlayer(transform);
                    if (ref.getStore().getComponent(ref, HeadRotation.getComponentType()) instanceof HeadRotation rotation) teleport.setHeadRotation(rotation.getRotation());
                    ref.getStore().addComponent(ref, Teleport.getComponentType(), teleport);
                }
            }, world);
        }
    }
}

package net.ntrdeal.terraitems.interactions;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.math.vector.Vector3f;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.asset.type.gameplay.respawn.HomeOrSpawnPoint;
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
            HomeOrSpawnPoint.INSTANCE.respawnPlayer(world, ref, commandBuffer);
            Vector3d pos = Player.getRespawnPosition(ref, world.getName(), commandBuffer).getPosition();
            Vector3f rot = commandBuffer.getComponent(ref, HeadRotation.getComponentType()) instanceof HeadRotation rotation ? rotation.getRotation() : Vector3f.NORTH;
            commandBuffer.addComponent(ref, Teleport.getComponentType(), Teleport.createForPlayer(world, pos, rot));
        }
    }
}

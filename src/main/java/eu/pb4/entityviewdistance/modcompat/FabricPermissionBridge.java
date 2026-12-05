package eu.pb4.entityviewdistance.modcompat;


import net.fabricmc.fabric.api.permission.v1.PermissionContext;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.server.players.NameAndId;

import java.util.function.Predicate;

public class FabricPermissionBridge {
    public static Predicate<CommandSourceStack> require(Identifier permission, PermissionLevel level) {
        return PermissionPredicates.require(permission, level);
    }

    public static Predicate<CommandSourceStack> require(Identifier permission, boolean def) {
        return PermissionPredicates.require(permission, def);
    }

    public static Predicate<CommandSourceStack> requireWithHostBypass(Identifier permission, PermissionLevel level) {
        return PermissionPredicates.custom(
                ctx -> ctx.checkPermission(permission, level)
                        || ctx.get(PermissionContext.SERVER) instanceof MinecraftServer server && server.isSingleplayerOwner(new NameAndId(ctx.uuid(), ctx.orElse(PermissionContext.NAME, ""))),
                false
        );
    }
}

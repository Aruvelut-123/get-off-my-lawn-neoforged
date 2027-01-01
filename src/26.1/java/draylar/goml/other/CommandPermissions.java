package draylar.goml.other;

import java.util.function.Predicate;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.PermissionLevel;

final class CommandPermissions {
    private CommandPermissions() {
    }

    static Predicate<CommandSourceStack> require(Identifier permission, PermissionLevel level) {
        return source -> PermissionBridge.checkPermission(source, permission, level);
    }

    static Predicate<CommandSourceStack> require(Identifier permission, boolean defaultValue) {
        return source -> PermissionBridge.checkPermission(source, permission, defaultValue);
    }
}

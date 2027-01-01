package draylar.goml.other;

import java.util.function.Predicate;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionLevel;

final class CommandPermissions {
    private CommandPermissions() {
    }

    static Predicate<CommandSourceStack> require(Identifier permission, PermissionLevel level) {
        return Commands.hasPermission(new PermissionCheck.Require(new Permission.HasCommandLevel(level)));
    }

    static Predicate<CommandSourceStack> require(Identifier permission, boolean defaultValue) {
        return Commands.hasPermission(defaultValue
                ? PermissionCheck.AlwaysPass.INSTANCE
                : new PermissionCheck.Require(Permission.Atom.create(permission)));
    }
}

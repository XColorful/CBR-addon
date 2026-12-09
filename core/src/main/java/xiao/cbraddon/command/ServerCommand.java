package xiao.cbraddon.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.server.permissions.PermissionProviderCheck;
import xiao.cbraddon.command.sub.ProgressBarCommand;

import static xiao.cbraddon.command.CommandArg.MOD_ID;
import static xiao.cbraddon.command.CommandArg.MOD_NAME_SHORT;

public class ServerCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(get(MOD_ID));
        dispatcher.register(get(MOD_NAME_SHORT));
    }

    public static LiteralArgumentBuilder<CommandSourceStack> get(String rootName) {
        LiteralArgumentBuilder<CommandSourceStack> root = Commands.literal(rootName);
        root.then(ProgressBarCommand.get()
                .requires(hasPermission(2)));
        return root;
    }

    private static PermissionProviderCheck<CommandSourceStack> hasPermission(int level) {
        return new PermissionProviderCheck<>(new PermissionCheck.Require(
                new Permission.HasCommandLevel(PermissionLevel.byId(level))));
    }
}

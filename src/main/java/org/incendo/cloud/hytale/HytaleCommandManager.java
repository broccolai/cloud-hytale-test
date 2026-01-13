package org.incendo.cloud.hytale;

import com.hypixel.hytale.server.core.command.system.CommandRegistry;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.incendo.cloud.CommandManager;
import org.incendo.cloud.execution.ExecutionCoordinator;

public class HytaleCommandManager<C> extends CommandManager<C> {

    protected HytaleCommandManager(
            @NonNull CommandRegistry commandRegistry,
            @NonNull ExecutionCoordinator<C> executionCoordinator
    ) {
        super(executionCoordinator, new HytaleCommandRegistrationHandler<>());
        ((HytaleCommandRegistrationHandler) this.commandRegistrationHandler()).initialize(this, commandRegistry);
    }

    @Override
    public boolean hasPermission(@NonNull C sender, @NonNull String permission) {
        return true;
    }
}

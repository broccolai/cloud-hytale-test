package org.incendo.cloud.hytale;

import com.hypixel.hytale.server.core.plugin.PluginBase;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.incendo.cloud.CommandManager;
import org.incendo.cloud.execution.ExecutionCoordinator;

public final class HytaleCommandManager<C> extends CommandManager<C> {

    @SuppressWarnings("this-escape")
    public HytaleCommandManager(
            final @NonNull PluginBase owner,
            final @NonNull ExecutionCoordinator<C> executionCoordinator
    ) {
        super(executionCoordinator, new HytaleCommandRegistrationHandler<>(owner));
        ((HytaleCommandRegistrationHandler<C>) this.commandRegistrationHandler()).initialize(this);
    }

    @Override
    public boolean hasPermission(final @NonNull C sender, final @NonNull String permission) {
        return true;
    }
}

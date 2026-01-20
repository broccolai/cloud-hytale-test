package org.incendo.cloud.hytale;

import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.CommandRegistration;
import com.hypixel.hytale.server.core.command.system.CommandRegistry;
import com.hypixel.hytale.server.core.plugin.PluginBase;
import java.util.concurrent.CompletableFuture;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.incendo.cloud.Command;
import org.incendo.cloud.internal.CommandRegistrationHandler;

final class HytaleCommandRegistrationHandler<C> implements CommandRegistrationHandler<C> {

    private final PluginBase owner;
    private final CommandRegistry commandRegistry;
    private HytaleCommandManager<C> commandManager = null;

    HytaleCommandRegistrationHandler(final PluginBase owner) {
        this.owner = owner;
        this.commandRegistry = owner.getCommandRegistry();
    }

    public void initialize(final HytaleCommandManager<C> commandManager) {
        this.commandManager = commandManager;
    }

    @Override
    public boolean registerCommand(final @NonNull Command<C> command) {
        final AbstractCommand hytaleCommand = new TestCommand<C>(
            this, command.rootComponent().name(), command.rootComponent().description().textDescription());
        final CommandRegistration commandRegistration = this.commandRegistry.registerCommand(hytaleCommand);
        System.out.println(commandRegistration.isRegistered());
        return true;
    }

    public static class TestCommand<C> extends AbstractCommand {

        private final @NonNull HytaleCommandRegistrationHandler<C> handler;

        TestCommand(
                final @NonNull HytaleCommandRegistrationHandler<C> handler,
                final @Nullable String name,
                final @Nullable String description
        ) {
            super(name, description);
            this.handler = handler;
            this.setOwner(handler.owner);
            this.setAllowsExtraArguments(true);
        }

        @SuppressWarnings("unchecked")
        @Override
        protected @Nullable CompletableFuture<Void> execute(final @NonNull CommandContext commandContext) {
            String inputString = commandContext.getInputString();
            System.out.println("inputString = " + inputString);
            return this.handler.commandManager.commandExecutor()
                    .executeCommand((C) commandContext.sender(), inputString)
                    .thenAccept(result -> {});
        }
    }
}

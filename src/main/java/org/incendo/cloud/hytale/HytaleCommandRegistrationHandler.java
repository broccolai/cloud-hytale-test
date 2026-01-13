package org.incendo.cloud.hytale;

import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.CommandRegistration;
import com.hypixel.hytale.server.core.command.system.CommandRegistry;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.incendo.cloud.Command;
import org.incendo.cloud.internal.CommandRegistrationHandler;

import java.util.concurrent.CompletableFuture;

public class HytaleCommandRegistrationHandler<C> implements CommandRegistrationHandler<C> {

    private HytaleCommandManager<C> commandManager = null;
    private CommandRegistry commandRegistry = null;

    public void initialize(HytaleCommandManager<C> commandManager, @NonNull CommandRegistry commandRegistry) {
        this.commandManager = commandManager;
        this.commandRegistry = commandRegistry;
    }

    @Override
    public boolean registerCommand(@NonNull Command<C> command) {
        AbstractCommand hytaleCommand = new TestCommand(command.rootComponent().name(), command.rootComponent().description().textDescription());
        CommandRegistration commandRegistration = commandRegistry.registerCommand(hytaleCommand);
        System.out.println(commandRegistration.isRegistered());
        return true;
    }

    public class TestCommand extends AbstractCommand {

        protected TestCommand(@Nullable String name, @Nullable String description) {
            super(name, description);
            setAllowsExtraArguments(true);
        }

        @Override
        protected @Nullable CompletableFuture<Void> execute(@NonNull CommandContext commandContext) {
            String inputString = commandContext.getInputString();
            System.out.println("inputString = " + inputString);
            return commandManager.commandExecutor()
                    .executeCommand((C) commandContext.sender(), inputString)
                    .thenAccept(result -> {});
        }
    }
}

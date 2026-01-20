package org.incendo.cloud.hytale;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandSender;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.incendo.cloud.description.Description;
import org.incendo.cloud.execution.ExecutionCoordinator;
import org.incendo.cloud.parser.standard.StringParser;

public final class CloudHytaleTestPlugin extends JavaPlugin {

    public CloudHytaleTestPlugin(final @NonNull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        final HytaleCommandManager<CommandSender> commandManager = new HytaleCommandManager<>(
            this, ExecutionCoordinator.simpleCoordinator());
        commandManager.command(commandManager.commandBuilder("cloudtest")
                .commandDescription(Description.description("A test command for the Cloud framework"))
                .handler(context -> {
                    CommandSender sender = context.sender();
                    sender.sendMessage(Message.raw("working!"));
                }));

        commandManager.command(commandManager.commandBuilder("cloudtest2")
                .commandDescription(Description.description("A test command for the Cloud framework"))
                .required("message", StringParser.greedyStringParser())
                .handler(context -> {
                    CommandSender sender = context.sender();
                    sender.sendMessage(Message.raw("you said: " + context.get("message")));
                }));
    }

}

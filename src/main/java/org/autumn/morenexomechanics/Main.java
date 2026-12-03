package org.autumn.morenexomechanics;

import org.autumn.morenexomechanics.api.MechanicFactories;
import org.autumn.morenexomechanics.factories.SwappableEnchantsFactory;
import org.autumn.morenexomechanics.factories.PotionAurasFactory;
import org.autumn.morenexomechanics.factories.StatTrackFactory;
import org.autumn.morenexomechanics.mechanics.events.SwappableEnchantsListener;
import org.autumn.morenexomechanics.mechanics.events.StatTrackListener;
import org.autumn.morenexomechanics.mechanics.tasks.PotionAurasTask;

import com.nexomc.nexo.api.events.NexoMechanicsRegisteredEvent;
import com.nexomc.nexo.mechanics.MechanicsManager;
import com.nexomc.nexo.utils.logs.Logs;

import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.PluginCommand;
import org.bukkit.event.EventHandler;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    private SwappableEnchantsFactory swappableEnchantsFactory;
    private PotionAurasFactory potionAurasFactory;
    private StatTrackFactory statTrackFactory;

    @Override
    public void onEnable() {
        swappableEnchantsFactory = new SwappableEnchantsFactory();
        potionAurasFactory = new PotionAurasFactory();
        statTrackFactory = new StatTrackFactory();

        MechanicFactories.bootstrap(
                swappableEnchantsFactory,
                potionAurasFactory,
                statTrackFactory
        );

        registerListeners();
        registerCommands();
        hookIntoNexoMechanics();

        new PotionAurasTask(this, potionAurasFactory).start();
    }

    private void registerListeners() {
        registerListener(new SwappableEnchantsListener(this, swappableEnchantsFactory));
        registerListener(new StatTrackListener(this, statTrackFactory));
    }

    private void registerCommands() {
        /* None Implemented */
    }

    private void hookIntoNexoMechanics() {
        Logs.logInfo("MoreNexoMechanics → Waiting for Nexo registry event...");

        registerListener(new Listener() {
            @EventHandler
            public void nRegister(NexoMechanicsRegisteredEvent event) {
                MechanicsManager.INSTANCE.registerMechanicFactory(swappableEnchantsFactory, true);
                MechanicsManager.INSTANCE.registerMechanicFactory(potionAurasFactory, true);
                MechanicsManager.INSTANCE.registerMechanicFactory(statTrackFactory, true);

                Logs.logInfo("Registered extra mechanics from MoreNexoMechanics!");
            }
        });
    }

    private void registerListener(Listener listener) {
        Bukkit.getPluginManager().registerEvents(listener, this);
    }

    private void registerCommand(String name, CommandExecutor executor) {
        PluginCommand command = getCommand(name);
        if (command == null) {
            throw new IllegalStateException("Command '" + name + "' is not registered!");
        }
        command.setExecutor(executor);
    }

}

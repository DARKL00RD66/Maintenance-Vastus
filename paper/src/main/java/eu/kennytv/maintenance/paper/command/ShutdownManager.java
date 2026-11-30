/*
 * This file is part of Maintenance - https://github.com/kennytv/Maintenance
 * Copyright (C) 2018-2024 kennytv (https://github.com/kennytv)
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package eu.kennytv.maintenance.paper.command;

import eu.kennytv.maintenance.core.util.Task;
import eu.kennytv.maintenance.paper.MaintenancePaperPlugin;
import java.time.Duration;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

/**
 * Gerencia o desligamento agendado do servidor Paper.
 * O processo é encerrado pelo próprio servidor; o painel externo decide se iniciará outro processo.
 */
public final class ShutdownManager implements Runnable {
    private final MaintenancePaperPlugin plugin;
    private Task task;
    private int secondsLeft;
    private int lastAnnounced = -1;

    public ShutdownManager(final MaintenancePaperPlugin plugin) {
        this.plugin = plugin;
    }

    public boolean schedule(final Duration duration) {
        if (task != null) {
            return false;
        }

        secondsLeft = (int) duration.getSeconds();
        lastAnnounced = secondsLeft;
        plugin.broadcast(plugin.getSettings().getMessage(
                "shutdownStarted", "%TIME%", plugin.getFormattedTime(secondsLeft)));
        showTitle("AVISO!", "O servidor será desligado em " + plugin.getFormattedTime(secondsLeft),
                Sound.BLOCK_NOTE_BLOCK_PLING);
        task = plugin.startMaintenanceRunnable(this);
        return true;
    }

    public boolean cancel() {
        if (task == null) {
            return false;
        }

        final Task running = task;
        task = null;
        running.cancel();
        plugin.broadcast(plugin.getSettings().getMessage("shutdownCancelled"));
        return true;
    }

    public boolean isRunning() {
        return task != null;
    }

    @Override
    public void run() {
        if (task == null) {
            return;
        }

        if (secondsLeft <= 0) {
            finish();
            return;
        }

        if (secondsLeft != lastAnnounced
                && plugin.getSettings().getBroadcastIntervals().contains(secondsLeft)) {
            plugin.broadcast(plugin.getSettings().getMessage(
                    "shutdownBroadcast", "%TIME%", plugin.getFormattedTime(secondsLeft)));
            showTitle("AVISO!", "O servidor será desligado em " + plugin.getFormattedTime(secondsLeft),
                    Sound.BLOCK_NOTE_BLOCK_PLING);
            lastAnnounced = secondsLeft;
        }

        secondsLeft--;
    }

    private void finish() {
        final Task running = task;
        task = null;
        if (running != null) {
            running.cancel();
        }

        plugin.broadcast(plugin.getSettings().getMessage("shutdownNow"));
        showTitle("DESLIGAMENTO", "O servidor será encerrado agora.", Sound.BLOCK_NOTE_BLOCK_BELL);
        plugin.setMaintenance(true, null);
        plugin.getServer().shutdown();
    }

    private void showTitle(final String title, final String subtitle, final Sound sound) {
        final Title display = Title.title(
                Component.text(title),
                Component.text(subtitle),
                Title.Times.times(Duration.ofMillis(250), Duration.ofMillis(1800), Duration.ofMillis(300))
        );
        for (final Player player : plugin.getServer().getOnlinePlayers()) {
            player.showTitle(display);
            player.playSound(player.getLocation(), sound, 1.0f, 1.0f);
        }
    }
}

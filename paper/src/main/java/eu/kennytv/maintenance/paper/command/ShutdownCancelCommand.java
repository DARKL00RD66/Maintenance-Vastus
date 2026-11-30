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

import eu.kennytv.maintenance.core.command.CommandInfo;
import eu.kennytv.maintenance.core.util.SenderInfo;
import eu.kennytv.maintenance.paper.MaintenancePaperPlugin;

public final class ShutdownCancelCommand extends CommandInfo {
    private final ShutdownManager shutdownManager;
    private final MaintenancePaperPlugin paperPlugin;

    public ShutdownCancelCommand(final MaintenancePaperPlugin plugin, final ShutdownManager shutdownManager) {
        super(plugin, "shutdown", false);
        this.paperPlugin = plugin;
        this.shutdownManager = shutdownManager;
    }

    @Override
    public void execute(final SenderInfo sender, final String[] args) {
        if (args.length != 1) {
            sender.send(getMessage("helpShutdown"));
            return;
        }

        if (shutdownManager.cancel()) {
            return;
        }

        if (paperPlugin.isTaskRunning()) {
            paperPlugin.cancelTask();
            sender.send(getMessage("timerCancelled"));
            return;
        }

        sender.send(getMessage("timerNotRunning"));
    }
}

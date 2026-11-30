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

import eu.kennytv.maintenance.core.MaintenancePlugin;
import eu.kennytv.maintenance.core.command.CommandInfo;
import eu.kennytv.maintenance.core.util.SenderInfo;
import eu.kennytv.maintenance.paper.MaintenancePaperPlugin;
import java.time.Duration;

public final class ShutdownCommand extends CommandInfo {
    private final ShutdownManager shutdownManager;

    public ShutdownCommand(final MaintenancePaperPlugin plugin, final ShutdownManager shutdownManager) {
        super(plugin, "shutdown");
        this.shutdownManager = shutdownManager;
    }

    @Override
    public void execute(final SenderInfo sender, final String[] args) {
        if (args.length != 2) {
            sender.send(getHelpMessage());
            return;
        }

        final Duration duration = plugin.getCommandManager().parseDurationAndCheckTask(sender, args[1], false);
        if (duration == null) {
            sender.send(getHelpMessage());
            return;
        }

        if (!shutdownManager.schedule(duration)) {
            sender.send(getMessage("shutdownAlreadyRunning"));
        }
    }
}

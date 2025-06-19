package org.example.command;

import org.example.core.CommandResult;


public interface Command {
    CommandResult run(String[] args);
}

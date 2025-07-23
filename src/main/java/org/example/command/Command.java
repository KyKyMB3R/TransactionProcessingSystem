package org.example.command;

import org.example.core.Result;


public interface Command {
    Result run(String[] args);
}

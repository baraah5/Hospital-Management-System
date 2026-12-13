package com.hospital.patterns.command;

public interface Command {
    void execute();
    void undo();
    String getName();
}
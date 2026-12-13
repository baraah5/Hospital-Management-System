package com.hospital.patterns.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandInvoker {
    private final Deque<Command> history = new ArrayDeque<>();
    public void execute(Command c) {
        c.execute();
        history.push(c);
        System.out.println("[INVOKER] executed: " + c.getName());
    }
    public void undoLast() {
        if (history.isEmpty()) { System.out.println("[INVOKER] nothing to undo"); return; }
        Command c = history.pop();
        c.undo();
        System.out.println("[INVOKER] undone: " + c.getName());
    }
    public int size() { return history.size(); }
}
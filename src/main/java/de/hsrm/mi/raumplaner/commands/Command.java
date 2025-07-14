package de.hsrm.mi.raumplaner.commands;

public interface Command {
    void execute();
    void undo();
}

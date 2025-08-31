package de.jemadem.app.command;

/**
 * Command interface for the Command design pattern. Each command knows how to
 * execute and undo itself.
 */
public interface Command
{
  void execute();

  void undo();

  String description();
}

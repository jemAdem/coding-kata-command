package de.jemadem.app.command;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Invoker that executes commands and manages undo/redo stacks.
 */
public class CommandInvoker
{
  private final Deque<Command> undoStack = new ArrayDeque<>();
  private final Deque<Command> redoStack = new ArrayDeque<>();

  public void run(Command command)
  {
    command.execute();
    undoStack.push(command);
    redoStack.clear();
  }

  public boolean canUndo()
  {
    return !undoStack.isEmpty();
  }

  public boolean canRedo()
  {
    return !redoStack.isEmpty();
  }

  public String undo()
  {
    if (!canUndo())
    {
      return "Nothing to undo";
    }
    Command cmd = undoStack.pop();
    cmd.undo();
    redoStack.push(cmd);
    return "Undid: " + cmd.description();
  }

  public String redo()
  {
    if (!canRedo())
    {
      return "Nothing to redo";
    }
    Command cmd = redoStack.pop();
    cmd.execute();
    undoStack.push(cmd);
    return "Redid: " + cmd.description();
  }
}

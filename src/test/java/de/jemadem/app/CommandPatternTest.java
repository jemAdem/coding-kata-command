package de.jemadem.app;

import de.jemadem.app.command.CommandInvoker;
import de.jemadem.app.command.DeleteTextCommand;
import de.jemadem.app.command.InsertTextCommand;
import de.jemadem.app.command.TextDocument;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CommandPatternTest
{
  @Test
  void insertDeleteUndoRedo()
  {
    TextDocument doc = new TextDocument();
    CommandInvoker invoker = new CommandInvoker();

    invoker.run(new InsertTextCommand(doc, "A"));
    invoker.run(new InsertTextCommand(doc, "B"));
    invoker.run(new InsertTextCommand(doc, "C"));

    assertEquals("ABC", doc.getContent());

    assertTrue(invoker.canUndo());
    invoker.undo();
    assertEquals("AB", doc.getContent());

    invoker.run(new DeleteTextCommand(doc, 1));
    assertEquals("A", doc.getContent());

    assertFalse(invoker.canRedo());
  }
}

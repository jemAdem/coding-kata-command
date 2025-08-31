package de.jemadem.app;

import de.jemadem.app.command.CommandInvoker;
import de.jemadem.app.command.DeleteTextCommand;
import de.jemadem.app.command.InsertTextCommand;
import de.jemadem.app.command.TextDocument;
import de.jemadem.app.util.Ansi;
import de.jemadem.app.util.Ansi.Code;

public final class Main
{
  private Main()
  {
  }

  public static void main(String[] args)
  {
    TextDocument doc = new TextDocument();
    CommandInvoker invoker = new CommandInvoker();

    invoker.run(new InsertTextCommand(doc, "Hallo "));
    invoker.run(new InsertTextCommand(doc, "Welt"));
    invoker.run(new InsertTextCommand(doc, "!"));

    System.out.println(Ansi.on("Inhalt:", Code.BRIGHT_GREEN, Code.BOLD) + " " + doc.getContent());

    System.out.println(Ansi.on(invoker.undo(), Code.BRIGHT_YELLOW));
    System.out.println(Ansi.on("Nach Undo:", Code.BRIGHT_YELLOW, Code.BOLD) + " " + doc.getContent());

    invoker.run(new DeleteTextCommand(doc, 2));
    System.out.println(Ansi.on("Nach Löschen:", Code.BRIGHT_RED, Code.BOLD) + " " + doc.getContent());

    System.out.println(Ansi.on(invoker.redo(), Code.BRIGHT_CYAN));
    System.out.println(Ansi.on("Nach Redo:", Code.BRIGHT_CYAN, Code.BOLD) + " " + doc.getContent());
  }
}

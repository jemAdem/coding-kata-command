package de.jemadem.app.command;

/**
 * Concrete command that deletes the last N characters.
 */
public class DeleteTextCommand implements Command
{
  private final TextDocument document;
  private final int count;
  private String deleted = "";

  public DeleteTextCommand(TextDocument document, int count)
  {
    this.document = document;
    this.count = count;
  }

  @Override
  public void execute()
  {
    deleted = document.deleteLast(count);
  }

  @Override
  public void undo()
  {
    document.insert(deleted);
  }

  @Override
  public String description()
  {
    return "Delete last " + count + " char(s)";
  }
}

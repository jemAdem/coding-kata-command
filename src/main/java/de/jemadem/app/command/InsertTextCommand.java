package de.jemadem.app.command;

/**
 * Concrete command that inserts text into the document.
 */
public class InsertTextCommand implements Command
{
  private final TextDocument document;
  private final String text;

  public InsertTextCommand(TextDocument document, String text)
  {
    this.document = document;
    this.text = text;
  }

  @Override
  public void execute()
  {
    document.insert(text);
  }

  @Override
  public void undo()
  {
    // Remove the same number of characters we inserted
    document.deleteLast(text.length());
  }

  @Override
  public String description()
  {
    return "Insert \"" + text + "\"";
  }
}

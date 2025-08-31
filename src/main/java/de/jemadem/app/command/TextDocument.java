package de.jemadem.app.command;

/**
 * Receiver in the Command pattern. Provides operations that concrete commands
 * call.
 */
public class TextDocument
{
  private final StringBuilder content = new StringBuilder();

  public void insert(String text)
  {
    content.append(text);
  }

  public String deleteLast(int length)
  {
    if (length <= 0)
    {
      return "";
    }

    int start = Math.max(0, content.length() - length);
    String removed = content.substring(start);
    content.delete(start, content.length());
    return removed;
  }

  public String getContent()
  {
    return content.toString();
  }
}

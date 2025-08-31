package de.jemadem.app.util;

/**
 * Minimal ANSI color utility for console output. Honors the NO_COLOR convention
 * and system property -Dansi=false to disable.
 */
public final class Ansi
{
  private static final String ESC = "\u001b[";
  private static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("ansi", "true"))
      && System.getenv("NO_COLOR") == null;

  private Ansi()
  {
  }

  public enum Code
  {
    RESET("0"), BOLD("1"), DIM("2"), ITALIC("3"), UNDERLINE("4"),

    // foreground colors
    BLACK("30"), RED("31"), GREEN("32"), YELLOW("33"), BLUE("34"), MAGENTA("35"), CYAN("36"), WHITE("37"),

    BRIGHT_BLACK("90"), BRIGHT_RED("91"), BRIGHT_GREEN("92"), BRIGHT_YELLOW("93"), BRIGHT_BLUE("94"), BRIGHT_MAGENTA(
        "95"), BRIGHT_CYAN("96"), BRIGHT_WHITE("97");

    private final String code;

    Code(String code)
    {
      this.code = code;
    }

    String code()
    {
      return code;
    }
  }

  public static boolean enabled()
  {
    return ENABLED;
  }

  /**
   * Wraps text with the given ANSI codes; returns text unchanged if disabled.
   */
  public static String on(String text, Code... codes)
  {
    if (!ENABLED || text == null)
    {
      return text;
    }
    StringBuilder sb = new StringBuilder();
    sb.append(ESC);
    for (int i = 0; i < codes.length; i++)
    {
      if (i > 0)
      {
        sb.append(';');
      }
      sb.append(codes[i].code());
    }
    sb.append('m');
    sb.append(text);
    sb.append(ESC).append(Code.RESET.code()).append('m');
    return sb.toString();
  }
}

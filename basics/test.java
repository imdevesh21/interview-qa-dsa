package basics;

import java.util.logging.Logger;
import java.util.logging.Level;

public class test {

  private static final Logger LOGGER = Logger.getLogger(test.class.getName());

  public static void run(int n) {
    int i = 1;
    int s = 1;
    while (s <= n) {
      i++;
      s += i;
      LOGGER.log(Level.INFO, "*");
    }
  }

  public static void main(String[] args) {
    int n = 5;
    if (args.length > 0) {
      try {
        n = Integer.parseInt(args[0]);
      } catch (NumberFormatException e) {
        LOGGER.log(Level.WARNING, "Invalid input, using default n=5", e);
      }
    }
    run(n);
  }
}

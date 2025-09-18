public class FramesEveryIntervalExample {
  public static void main(String[] args) throws InterruptedException {
    String red = "\033[31m";
    String green = "\033[32m";
    String reset = "\033[0m";
    String clear = "\033[2J";
    String moveHome = "\033[H"; // Moves to row = 1, col = 1.

    for (int i = 0; i < 10; i++) {
      System.out.print(clear + moveHome);
      System.out.println("Frame: " + i);
      System.out.println(red + "This is red " + i + "" + reset);
      System.out.println(green + "This is green" + i + "" + reset);
      Thread.sleep(500);
    }
  }
}

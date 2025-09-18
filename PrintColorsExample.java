public class PrintColorsExample {
  public static void main(String[] args) {
    String red = "\033[31m";
    String green = "\033[32m";
    String reset = "\033[0m";

    System.out.println(red + "This is red" + reset);
    System.out.println(green + "This is green" + reset);
  }
}

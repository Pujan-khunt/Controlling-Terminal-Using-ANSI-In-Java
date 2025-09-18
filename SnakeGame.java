import java.io.IOException;

public class SnakeGame {
  private static final String CLEAR = "\033[2J";
  private static final String RESET_CURSOR = "\033[H";

  private int snakeX = 5;
  private int snakeY = 5;
  private int width = 20;
  private int height = 10;
  private int frame = 1;

  public void render() {
    if (snakeX > width || snakeX <= 0 || snakeY > height || snakeY <= 0) {
      System.out.print(CLEAR + RESET_CURSOR);
      System.out.print("Game Over.\n");
      System.exit(0);
    }

    StringBuilder sb = new StringBuilder();
    sb.append(CLEAR).append(RESET_CURSOR);

    for (int y = 0; y < height; y++) {
      for (int x = 0; x < width; x++) {
        if (x == snakeX && y == snakeY) {
          sb.append("\033[32mO\033[0m"); // Green snake
        } else {
          sb.append(".");
        }
      }
      sb.append("\n");
    }
    System.out.print(sb.toString());
    System.out.println("Frame: " + (frame++) + ", snakeX: " + snakeX + ", snakeY: " + snakeY);
    System.out.println("Height: " + height + ", Width: " + width);
  }

  public void update() {
    int randomX = Math.random() >= 0.5 ? 1 : -1;
    int randomY = Math.random() >= 0.5 ? 1 : -1;

    char randomDirection = Math.random() >= 0.5 ? 'x' : 'y';

    if (randomDirection == 'x') {
      snakeX = (snakeX + randomX) % width; // Move random direction in x-axis
    } else {
      snakeY = (snakeY + randomY) % height; // Move random direction in y-axis
    }
  }

  public void run() throws InterruptedException {
    while (true) {
      render();
      update();
      Thread.sleep(200);
    }
  }

  public static void main(String[] args) throws InterruptedException, IOException {
    new SnakeGame().run();
  }
}

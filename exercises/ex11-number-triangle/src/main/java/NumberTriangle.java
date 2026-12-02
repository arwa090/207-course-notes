import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class NumberTriangle {

  private final int root;
  private NumberTriangle left;
  private NumberTriangle right;

  public NumberTriangle(int root) {
    this.root = root;
  }

  public void setLeft(NumberTriangle left) {
    this.left = left;
  }

  public void setRight(NumberTriangle right) {
    this.right = right;
  }

  public int getRoot() {
    return root;
  }

  public boolean isLeaf() {
    return right == null && left == null;
  }

  public int retrieve(String path) {
    NumberTriangle current = this;

    for (int i = 0; i < path.length(); i++) {
      if (path.charAt(i) == 'l') {
        current = current.left;
      } else {
        current = current.right;
      }
    }

    return current.root;
  }

  public static NumberTriangle loadTriangle(String fname)
          throws IOException {

    BufferedReader br = Files.newBufferedReader(Path.of(fname));

    NumberTriangle[] previousRow = null;
    NumberTriangle top = null;

    String line = br.readLine();

    while (line != null) {
      String[] numbers = line.trim().split("\\s+");

      NumberTriangle[] currentRow =
              new NumberTriangle[numbers.length];

      for (int i = 0; i < numbers.length; i++) {
        currentRow[i] =
                new NumberTriangle(Integer.parseInt(numbers[i]));
      }

      if (previousRow == null) {
        top = currentRow[0];
      } else {
        for (int i = 0; i < previousRow.length; i++) {
          previousRow[i].setLeft(currentRow[i]);
          previousRow[i].setRight(currentRow[i + 1]);
        }
      }

      previousRow = currentRow;
      line = br.readLine();
    }

    br.close();
    return top;
  }

  public static void main(String[] args) throws IOException {
    NumberTriangle mt =
            NumberTriangle.loadTriangle("input_tree.txt");

    System.out.println("Root of the triangle: " + mt.getRoot());
  }
}
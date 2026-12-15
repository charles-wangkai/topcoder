import java.util.ArrayDeque;
import java.util.Deque;

public class Resistors {
  public double getResistance(String[] resistors) {
    Deque<Double> stack = new ArrayDeque<>();
    for (int i = resistors.length - 1; i >= 0; --i) {
      if (resistors[i].equals("P")) {
        double r1 = stack.pop();
        double r2 = stack.pop();

        stack.push(1 / (1 / r1 + 1 / r2));
      } else if (resistors[i].equals("S")) {
        double r1 = stack.pop();
        double r2 = stack.pop();

        stack.push(r1 + r2);
      } else {
        stack.push(Double.parseDouble(resistors[i]));
      }
    }

    return stack.peek();
  }
}

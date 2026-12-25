import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LinearSolver {
  public String[] solve(String[] equations) {
    Equation[] equationArray =
        Arrays.stream(equations)
            .map(e -> {
              int[] fields =
                  Arrays.stream(e.split("[x+y=]"))
                      .filter(s -> !s.isEmpty())
                      .mapToInt(Integer::parseInt)
                      .toArray();
              int a = fields[0];
              int b = fields[1];
              int c = fields[2];

              return new Equation(a, b, c);
            })
            .toArray(Equation[]::new);

    List<String> result = new ArrayList<>();
    for (int x = 0; x <= 50; ++x) {
      for (int y = 0; y <= 50; ++y) {
        int x_ = x;
        int y_ = y;
        if (Arrays.stream(equationArray)
            .allMatch(equation -> equation.a * x_ + equation.b * y_ == equation.c)) {
          result.add("%d %d".formatted(x, y));
        }
      }
    }

    return result.stream().toArray(String[]::new);
  }

  record Equation(int a, int b, int c) {}
}

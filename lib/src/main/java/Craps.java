import java.util.Arrays;

public class Craps {
  public int difference(String[] rolls) {
    int wins = 0;
    int losses = 0;
    int point = -1;
    for (String roll : rolls) {
      int score = Arrays.stream(roll.split(",")).mapToInt(Integer::parseInt).sum();

      if (point != -1) {
        if (score == point) {
          ++wins;
          point = -1;
        } else if (score == 7) {
          ++losses;
          point = -1;
        }
      } else if (score == 2 || score == 3 || score == 12) {
        ++losses;
      } else if (score == 7 || score == 11) {
        ++wins;
      } else {
        point = score;
      }
    }

    return wins - losses;
  }
}

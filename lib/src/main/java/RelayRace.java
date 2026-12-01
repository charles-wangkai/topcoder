import java.util.Arrays;
import java.util.stream.IntStream;

public class RelayRace {
  public String fastest(String[] times) {
    long[] values = Arrays.stream(times).mapToLong(this::toValue).toArray();

    return toTime(
        IntStream.range(0, values.length)
            .mapToLong(i -> values[i] - ((i == 0) ? 0 : values[i - 1]))
            .min()
            .getAsLong());
  }

  long toValue(String time) {
    int[] fields = Arrays.stream(time.split("[:.]")).mapToInt(Integer::parseInt).toArray();
    int hour = fields[0];
    int minute = fields[1];
    int second = fields[2];
    int fraction = fields[3];

    return ((hour * 60L + minute) * 60 + second) * 10000 + fraction;
  }

  String toTime(long value) {
    int fraction = (int) (value % 10000);
    value /= 10000;

    int second = (int) (value % 60);
    value /= 60;

    int minute = (int) (value % 60);
    value /= 60;

    int hour = (int) value;

    return "%02d:%02d:%02d.%04d".formatted(hour, minute, second, fraction);
  }
}

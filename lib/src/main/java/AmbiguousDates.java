import java.util.Comparator;
import java.util.stream.Stream;

public class AmbiguousDates {
  static final int[] MONTH_DAYS = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

  public int[] earliestDate(int[] date) {
    Date minValidDate =
        Stream.of(
                new Date(date[0], date[1], date[2]),
                new Date(date[0], date[2], date[1]),
                new Date(date[1], date[0], date[2]),
                new Date(date[1], date[2], date[0]),
                new Date(date[2], date[0], date[1]),
                new Date(date[2], date[1], date[0]))
            .filter(this::isValid)
            .min(
                Comparator.comparing(Date::year)
                    .thenComparing(Date::month)
                    .thenComparing(Date::day))
            .get();

    return new int[] {minValidDate.month, minValidDate.day, minValidDate.year};
  }

  boolean isValid(Date date) {
    return (date.month >= 1
            && date.month <= 12
            && date.day >= 1
            && date.day <= MONTH_DAYS[date.month - 1])
        || (date.year % 4 == 0 && date.month == 2 && date.day == 29);
  }

  record Date(int year, int month, int day) {}
}

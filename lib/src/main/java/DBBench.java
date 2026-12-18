import java.util.Arrays;

public class DBBench {
  public int maxQueries(String[] queries) {
    return (int)
        Math.floor(
            10000
                / Arrays.stream(queries)
                    .mapToDouble(query -> {
                      double[] fields =
                          Arrays.stream(query.split(" "))
                              .mapToDouble(Double::parseDouble)
                              .toArray();
                      double percentOfQueries = fields[0];
                      double percentOfSystemResources = fields[1];

                      return percentOfQueries * percentOfSystemResources;
                    })
                    .sum());
  }
}

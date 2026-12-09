import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class DropRocks {
  public int maxWave(String[] rocks) {
    Rock[] pendings =
        Arrays.stream(rocks)
            .map(rock -> {
              int[] fields = Arrays.stream(rock.split(" ")).mapToInt(Integer::parseInt).toArray();
              int weight = fields[0];
              int time = fields[1];
              int x = fields[2];
              int y = fields[3];

              return new Rock(weight, time, x, y);
            })
            .sorted(Comparator.comparing(Rock::time))
            .toArray(Rock[]::new);

    PriorityQueue<Rock> pq = new PriorityQueue<>(Comparator.comparing(Rock::getMaxTime));

    int result = 0;
    int index = 0;
    int time = 0;
    while (true) {
      while (index != pendings.length && pendings[index].time == time) {
        pq.offer(pendings[index]);
        ++index;
      }
      while (!pq.isEmpty() && pq.peek().getMaxTime() < time) {
        pq.poll();
      }

      if (pq.isEmpty() && index == pendings.length) {
        break;
      }

      Map<Point, Integer> POINT_TO_LEVEL = new HashMap<>();
      for (Rock rock : pq) {
        int delta = time - rock.time;
        int minX = rock.x - delta;
        int maxX = rock.x + delta;
        int minY = rock.y - delta;
        int maxY = rock.y + delta;

        Set<Point> points = new HashSet<>();
        for (int x = minX; x <= maxX; ++x) {
          points.add(new Point(x, minY));
          points.add(new Point(x, maxY));
        }
        for (int y = minY; y <= maxY; ++y) {
          points.add(new Point(minX, y));
          points.add(new Point(maxX, y));
        }

        for (Point point : points) {
          if (point.x >= 0 && point.y >= 0) {
            POINT_TO_LEVEL.put(
                point, POINT_TO_LEVEL.getOrDefault(point, 0) + (rock.weight - delta));
          }
        }
      }

      for (int level : POINT_TO_LEVEL.values()) {
        result = Math.max(result, level);
      }

      ++time;
    }

    return result;
  }

  record Rock(int weight, int time, int x, int y) {
    int getMaxTime() {
      return time + weight - 1;
    }
  }

  record Point(int x, int y) {}
}

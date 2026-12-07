public class ElevatorMove {
  public int distance(int position, int destination, int request, int direction) {
    return (position == destination
            || (Integer.signum(destination - position) == direction
                && Integer.signum(request - position) == direction))
        ? Math.abs(request - position)
        : (Math.abs(destination - position) + Math.abs(request - destination));
  }
}

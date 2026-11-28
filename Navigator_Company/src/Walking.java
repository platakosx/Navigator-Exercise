public class Walking extends Transportation {

    @Override
    public void printRoute(String departure, String destination) {

        System.out.println("Route from " + departure +
                " to " + destination + " walking: .........");
    }
    @Override
    public double calculateTime(double distance) {
        return distance / 5;
    }
}
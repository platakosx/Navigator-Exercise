public class Bus extends Transportation{
    @Override
    public void printRoute(String departure, String destination) {

        System.out.println("Route from " + departure +
                " to " + destination + " by bus: #######");
    }

    @Override
    public double calculateTime(double distance) {
        return distance / 70;
    }
}
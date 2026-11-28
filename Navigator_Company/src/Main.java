
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Transportation transportation = null;

        System.out.print("Select type (1) Car, (2) Bus, (3) Walking: ");
        int choice = scanner.nextInt();

        switch (choice) {

            case 1:
                transportation = new Car();
                break;

            case 2:
                transportation = new Bus();
                break;

            case 3:
                transportation = new Walking();
                break;

            default:
                System.out.println("Invalid choice!");
                return;
        }

        System.out.print("Departure: ");
        String departure = scanner.next();

        System.out.print("Destination: ");
        String destination = scanner.next();

        System.out.print("Distance (km): ");
        double distance = scanner.nextDouble();

        transportation.printRoute(departure, destination);

        double time = transportation.calculateTime(distance);

        System.out.println("Estimated travel time: " + time + " hours");

        scanner.close();
    }
}

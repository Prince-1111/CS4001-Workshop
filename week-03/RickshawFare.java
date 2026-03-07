import java.util.Scanner;

public class RickshawFare {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double baseFare = 50.0;      
        double perKmRate = 20.0;     
        double perMinuteRate = 2.0;  

        System.out.print("Enter distance (in km): ");
        double distance = sc.nextDouble();

        System.out.print("Enter travel time (in minutes): ");
        int minutes = sc.nextInt();

        System.out.print("Is the customer a local? (true/false): ");
        boolean isLocal = sc.nextBoolean();

        System.out.print("Is the travel during night? (true/false): ");
        boolean isNight = sc.nextBoolean();

        double fare = baseFare + (distance * perKmRate) + (minutes * perMinuteRate);

        fare = (isLocal && distance > 10) ? fare * 0.90 : fare;

        fare = (isNight) ? fare * 1.20 : fare;

        System.out.println("\nFinal Fare: Rs. " + Math.round(fare));

        sc.close();
    }
}
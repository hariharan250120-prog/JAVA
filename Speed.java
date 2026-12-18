import java.util.Scanner;

public class Speed {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in km: ");
        double distance = sc.nextDouble();

        System.out.print("Enter time in hours: ");
        double time = sc.nextDouble();

        double speed = distance / time;

        System.out.println("Speed = " + speed + " km/hr");
    }
}

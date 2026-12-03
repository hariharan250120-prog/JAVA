import java.util.Scanner;

public class InchesToCm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter inches: ");
        double inches = sc.nextDouble();

        double cm = inches * 2.54;

        System.out.println("Centimeters = " + cm);
    }
}

import java.util.Scanner;

public class FuelCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter litres: ");
        double litres = sc.nextDouble();

        System.out.print("Enter price per litre: ");
        double price = sc.nextDouble();

        System.out.println("Total Cost = " + (litres * price));
    }
}

import java.util.Scanner;

public class RupeesToPaise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rupees: ");
        double rupees = sc.nextDouble();

        int paise = (int)(rupees * 100);

        System.out.println("Paise = " + paise);
    }
}

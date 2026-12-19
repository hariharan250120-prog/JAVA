import java.util.Scanner;

public class AgeInDays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age in years: ");
        int age = sc.nextInt();

        int days = age * 365;

        System.out.println("Age in Days = " + days);
    }
}

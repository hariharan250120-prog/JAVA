import java.util.Scanner;

public class MultipleOfTen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number % 10 == 0) {
            System.out.println("Multiple of 10");
        } else {
            System.out.println("Not a Multiple of 10");
        }

        sc.close();
    }
}

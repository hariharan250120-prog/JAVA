import java.util.Scanner;

public class FibonacciCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        int a = 0, b = 1;
        boolean found = false;

        while (a <= num) {
            if (a == num) {
                found = true;
                break;
            }
            int c = a + b;
            a = b;
            b = c;
        }

        if (found)
            System.out.println("Fibonacci Number");
        else
            System.out.println("Not a Fibonacci Number");
    }
}

import java.util.Scanner;

public class PerfectCube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();
        boolean found = false;

        for (int i = 0; i * i * i <= num; i++) {
            if (i * i * i == num) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Perfect Cube");
        else
            System.out.println("Not a Perfect Cube");
    }
}

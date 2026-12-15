import java.util.Scanner;

public class DataUsage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total data: ");
        int total = sc.nextInt();

        System.out.print("Enter used data: ");
        int used = sc.nextInt();

        System.out.println("Remaining Data = " + (total - used) + " GB");
    }
}

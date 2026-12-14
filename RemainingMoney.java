import java.util.Scanner;

public class RemainingMoney {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter money: ");
        int money = sc.nextInt();

        System.out.print("Enter spending: ");
        int spend = sc.nextInt();

        System.out.println("Remaining = " + (money - spend));
    }
}

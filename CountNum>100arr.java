public class CountNumbers {
    public static void main(String[] args) {
        int[] numbers = {50, 120, 150, 80, 200};
        int count = 0;

        for (int n : numbers) {
            if (n > 100) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}

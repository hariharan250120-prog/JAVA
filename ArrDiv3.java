public class DivisibleCount {
    public static void main(String[] args) {
        int[] numbers = {9, 12, 14, 18, 20};
        int count = 0;

        for (int n : numbers) {
            if (n % 3 == 0) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}

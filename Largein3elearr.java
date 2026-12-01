public class LargestArray {
    public static void main(String[] args) {
        int[] numbers = {25, 80, 45};

        int largest = numbers[0];

        for (int n : numbers) {
            if (n > largest) {
                largest = n;
            }
        }

        System.out.println("Largest = " + largest);
    }
}

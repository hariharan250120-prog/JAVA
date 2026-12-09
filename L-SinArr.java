public class ArrayDifference {
    public static void main(String[] args) {
        int[] numbers = {15, 40, 25, 10, 30};
        int largest = numbers[0];
        int smallest = numbers[0];

        for (int n : numbers) {
            if (n > largest)
                largest = n;
            if (n < smallest)
                smallest = n;
        }

        System.out.println("Difference = " + (largest - smallest));
    }
}

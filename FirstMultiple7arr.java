public class FirstMultiple {
    public static void main(String[] args) {
        int[] a = {10, 15, 21, 28, 35};

        for (int n : a) {
            if (n % 7 == 0) {
                System.out.println("First Multiple = " + n);
                break;
            }
        }
    }
}

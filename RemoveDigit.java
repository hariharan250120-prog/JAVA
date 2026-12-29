public class RemoveDigits {
    public static void main(String[] args) {
        String s = "Java123Code456";

        s = s.replaceAll("[0-9]", "");

        System.out.println(s);
    }
}

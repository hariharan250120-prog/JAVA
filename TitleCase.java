public class TitleCase {
    public static void main(String[] args) {
        String s = "java programming";
        String result = "";

        for (String word : s.split(" ")) {
            result += word.substring(0, 1).toUpperCase()
                    + word.substring(1) + " ";
        }

        System.out.println(result.trim());
    }
}

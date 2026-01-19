public class Ex8Pattern {
    public static void main(String[] args) {
        Object obj = "Bonjour Java";

        if (obj instanceof String s) {
            System.out.println(s.toUpperCase());
        }
    }

}

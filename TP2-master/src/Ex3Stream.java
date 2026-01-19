import java.util.List;

public class Ex3Stream {
    public static void main(String[] args) {
        List<String> noms = List.of("Amine", "Sofia", "Ali", "Nadia", "Anas");

        noms.stream()
                .filter(n -> n.startsWith("A"))
                .sorted()
                .forEach(System.out::println);
    }

}

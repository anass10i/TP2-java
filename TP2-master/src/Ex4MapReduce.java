import java.util.List;
import java.util.stream.Collectors;

public class Ex4MapReduce {
    public static void main(String[] args) {
        List<Integer> nombres = List.of(2, 4, 6, 8, 10);

        int somme = nombres.stream().reduce(0, Integer::sum);
        double moyenne = nombres.stream().mapToInt(i -> i).average().orElse(0);
        List<Integer> carres = nombres.stream().map(n -> n * n).collect(Collectors.toList());

        System.out.println("Somme = " + somme);
        System.out.println("Moyenne = " + moyenne);
        System.out.println("Carrés = " + carres);
    }

}

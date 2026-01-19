public class Ex9Switch {
    public static void main(String[] args) {
        Object o = 10;
        String result = switch (o) {
            case Integer i -> "C’est un entier : " + i;
            case String s -> "C’est une chaîne : " + s;
            default -> "Type inconnu";
        };
        System.out.println(result);
    }

}

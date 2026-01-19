import java.util.NavigableMap;
import java.util.TreeMap;

public class Ex1NavigableMap {
    public static void main(String[] args) {
        NavigableMap<String, String> dictionnaire = new TreeMap<>();
        dictionnaire.put("abeille", "insecte qui produit le miel");
        dictionnaire.put("chat", "animal domestique");
        dictionnaire.put("miel", "substance sucrée fabriquée par les abeilles");
        dictionnaire.put("lion", "roi des animaux");
        dictionnaire.put("zèbre", "animal rayé d’Afrique");

        System.out.println("Premier mot : " + dictionnaire.firstEntry());
        System.out.println("Avant 'miel' : " + dictionnaire.lowerEntry("miel"));
        System.out.println("Après 'miel' : " + dictionnaire.higherEntry("miel"));
        System.out.println("Plus grand <= 'miel' : " + dictionnaire.floorEntry("miel"));
    }

}

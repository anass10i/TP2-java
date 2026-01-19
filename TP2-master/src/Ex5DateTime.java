import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Ex5DateTime {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate future = today.plusDays(10);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Aujourd’hui : " + fmt.format(today));
        System.out.println("Dans 10 jours : " + fmt.format(future));
    }

}

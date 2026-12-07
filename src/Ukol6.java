import java.util.Comparator;
import java.util.List;

public class Ukol6 {

    public static void main(String[] args) {
        uloha6();
    }

    public static void uloha6() {
        System.out.println("=== ÚLOHA 6: Bonus - Řazení podle posledního písmene ===");
        List<String> names = List.of("Eva", "Adam", "Tereza", "Radim", "Jan", "Marek");

        List<String> sortedByLastChar = names.stream()
                .sorted(Comparator.comparing(name -> name.charAt(name.length() - 1)))
                .toList();

        System.out.println("Seřazená jména: " + sortedByLastChar);
    }
}

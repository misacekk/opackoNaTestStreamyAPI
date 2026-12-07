import java.util.List;
import java.util.Optional;

public class Ukol4 {
    public static void main(String[] args) {
        uloha4();
    }

    public static void uloha4() {
        System.out.println("=== ÚLOHA 4: Práce s Optional ===");
        List<Integer> numbers = List.of(7, 2, 9, 4, 10, 3);

        Optional<Integer> firstEvenGreaterThan5 = numbers.stream()
                .filter(n -> n % 2 == 0 && n > 5)
                .findFirst();

        String resultOutput = firstEvenGreaterThan5
                .map(n -> String.valueOf(n * 2))
                .orElse("nenalezeno");

        System.out.println("(a) Nalezený Optional: " + firstEvenGreaterThan5);
        System.out.println("(b) Výsledek: " + resultOutput + "\n");
    }
}

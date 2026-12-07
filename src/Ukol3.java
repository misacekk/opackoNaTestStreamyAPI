import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Ukol3 {
    public static void main(String[] args) {
        uloha3();
    }

    public static void uloha3() {
        System.out.println("=== ÚLOHA 3: Telefonní seznam ===");
        List<String> entries = List.of("Anna: 1234", "Petr:6789", "Karel:1357", "Anna: 4321");

        List<String> uniqueNames = entries.stream()
                .map(entry -> entry.split(":")[0].trim())
                .distinct()
                .toList();
        System.out.println("(a) Unikátní jména: " + uniqueNames);

        Map<String, List<String>> phoneBook = entries.stream()
                .map(entry -> entry.split(":"))
                .collect(Collectors.groupingBy(
                        parts -> parts[0].trim(),
                        Collectors.mapping(parts -> parts[1].trim(), Collectors.toList())
                ));
        System.out.println("(b) Telefonní seznam (mapa): " + phoneBook);

        long uniquePeopleCount = entries.stream()
                .map(entry -> entry.split(":")[0].trim())
                .distinct()
                .count();
        System.out.println("(c) Počet různých lidí: " + uniquePeopleCount + "\n");
    }
}

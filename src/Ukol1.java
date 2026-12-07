import java.util.*;
import java.util.stream.Collectors;

public class Ukol1 {

    public static void main(String[] args) {
        uloha1();
    }

    public static void uloha1() {
        System.out.println("=== ÚLOHA 1: Hodnocení testu ===");
        List<Integer> results = List.of(45, 78, 92, 60, 30, 89, 100, 55);

        System.out.print("(a) Výsledky 'výborně' (> 90): ");
        results.stream()
                .filter(score -> score > 90)
                .forEach(score -> System.out.print(score + " "));
        System.out.println();

        double average = results.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
        System.out.printf("(b) Průměrný počet bodů: %.2f%n", average);

        List<String> evaluations = results.stream()
                .map(score -> {
                    String grade;
                    if (score < 50) grade = "nedostatečně";
                    else if (score < 65) grade = "dostatečně";
                    else if (score < 80) grade = "dobře";
                    else if (score < 90) grade = "chvalitebně";
                    else grade = "výborně";
                    return grade + " - " + score;
                })
                .toList();
        System.out.println("(c) Slovní hodnocení: " + evaluations + "\n");
    }


}
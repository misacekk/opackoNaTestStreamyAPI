import java.util.Arrays;
import java.util.List;

public class Ukol2 {
    public static void main(String[] args) {
        uloha2();
    }

    public static void uloha2() {
        System.out.println("=== ÚLOHA 2: Textová transformace ===");
        String text = "Stream API v jazyce Java je mocný nástroj.";
        String[] words = text.replace(".", "").split("\\s+");

        System.out.print("(a) Slova s délkou >= 5 znaků: ");
        Arrays.stream(words)
                .filter(word -> word.length() >= 5)
                .forEach(word -> System.out.print(word + " "));
        System.out.println();

        List<Integer> wordLengths = Arrays.stream(words)
                .map(String::length)
                .toList();
        System.out.println("(b) Délky všech slov: " + wordLengths);

        List<String> upperLongWords = Arrays.stream(words)
                .filter(word -> word.length() >= 4)
                .map(String::toUpperCase)
                .toList();
        System.out.println("(c) Velká písmena (délka >= 4): " + upperLongWords + "\n");
    }
}

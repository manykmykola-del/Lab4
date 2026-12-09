package lab1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Task4Strings {

    private static final Pattern SEPARATORS = Pattern.compile("[\\s\\p{Punct}]+");

    public static void run(Scanner scanner) {
        System.out.println("--- Варіант 11, завдання 4: слова з літерами в алфавітному порядку ---");
        System.out.println("Введіть текст із малих латинських букв (слова розділені пробілами і розділовими знаками):");
        String text = scanner.nextLine();

        List<String> result = findAlphabeticalWords(text);

        System.out.println("\nСлова, букви в яких розміщені в алфавітному порядку:");
        if (result.isEmpty()) {
            System.out.println("Таких слів не знайдено.");
        } else {
            for (String word : result) {
                System.out.println(word);
            }
            System.out.println("\nКількість знайдених слів: " + result.size());
        }
    }

    public static List<String> findAlphabeticalWords(String text) {
        List<String> result = new ArrayList<>();
        if (text == null || text.isEmpty()) {
            return result;
        }
        String[] words = SEPARATORS.split(text);
        for (String word : words) {
            if (!word.isEmpty() && isAlphabetical(word)) {
                result.add(word);
            }
        }
        return result;
    }

    public static boolean isAlphabetical(String word) {
        if (word.isEmpty()) {
            return false;
        }
        for (int i = 0; i < word.length(); i++) {
            char current = word.charAt(i);
            if (current < 'a' || current > 'z') {
                return false;
            }
            if (i > 0 && current < word.charAt(i - 1)) {
                return false;
            }
        }
        return true;
    }
}

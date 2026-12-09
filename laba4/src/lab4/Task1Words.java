package lab4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Task1Words {

    public static void run(Scanner scanner) {
        System.out.println("--- Завдання 1 (Варіант 13): підрахунок входжень слів ---");

        File wordsFile = FileUtils.getReadableFile(scanner,
                "Введіть шлях до файлу зі словами для пошуку: ");
        File textFile = FileUtils.getReadableFile(scanner,
                "Введіть шлях до файлу з текстом для пошуку: ");

        List<String> queryWords;
        List<String> textWords;
        try {
            queryWords = new ArrayList<>(new LinkedHashSet<>(readWords(wordsFile)));
            textWords = readWords(textFile);
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
            return;
        }

        if (queryWords.isEmpty()) {
            System.out.println("Файл зі словами для пошуку порожній.");
            return;
        }

        Map<String, Integer> frequencies = new HashMap<>();
        for (String word : textWords) {
            frequencies.put(word, frequencies.getOrDefault(word, 0) + 1);
        }

        queryWords.sort((first, second) -> {
            int countCompare = Integer.compare(
                    frequencies.getOrDefault(second, 0),
                    frequencies.getOrDefault(first, 0));
            if (countCompare != 0) {
                return countCompare;
            }
            return first.compareTo(second);
        });

        System.out.println("\nРезультати пошуку (за спаданням кількості входжень):");
        for (String word : queryWords) {
            System.out.printf("%-20s %d%n", word, frequencies.getOrDefault(word, 0));
        }

        FileUtils.WriteConfig output = FileUtils.getWriteConfig(scanner,
                "\nВведіть шлях до вихідного файлу: ");

        Set<String> uniqueSorted = new TreeSet<>(textWords);
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(output.getFile(), output.isAppend()))) {
            for (String word : uniqueSorted) {
                writer.write(word);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Помилка запису файлу: " + e.getMessage());
            return;
        }

        System.out.println("Унікальних слів у тексті: " + uniqueSorted.size());
        System.out.println("Результат записано у файл \"" + output.getFile().getName() + "\".");
    }

    public static List<String> readWords(File file) throws IOException {
        List<String> words = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split("[^\\p{L}\\p{N}]+");
                for (String token : tokens) {
                    if (!token.isEmpty()) {
                        words.add(token.toLowerCase(Locale.ROOT));
                    }
                }
            }
        }
        return words;
    }
}

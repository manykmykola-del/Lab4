package lab4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task2WordsPerLine {

    public static void run(Scanner scanner) {
        System.out.println("--- Завдання 2 (Варіант 6): кожне слово з нового рядка ---");

        File inputFile = FileUtils.getReadableFile(scanner,
                "Введіть шлях до вхідного текстового файлу: ");
        FileUtils.WriteConfig output = FileUtils.getWriteConfig(scanner,
                "Введіть шлях до вихідного файлу: ");

        int wordCount = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(
                     new FileWriter(output.getFile(), output.isAppend()))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                String[] words = trimmed.split("\\s+");
                for (String word : words) {
                    if (!word.isEmpty()) {
                        writer.write(word);
                        writer.newLine();
                        wordCount++;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка обробки файлу: " + e.getMessage());
            return;
        }

        System.out.println("Кількість записаних слів: " + wordCount);
        System.out.println("Результат записано у файл \"" + output.getFile().getName() + "\".");
    }
}

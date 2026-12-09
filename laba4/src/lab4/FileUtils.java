package lab4;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileUtils {

    public static File getReadableFile(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String path = scanner.nextLine().trim();
            File file = new File(path);
            if (file.exists() && file.isFile()) {
                return file;
            }
            System.out.println("Помилка: файл \"" + path + "\" не знайдено або це не файл. Спробуйте ще раз.");
        }
    }

    public static WriteConfig getWriteConfig(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String path = scanner.nextLine().trim();
            File file = new File(path);
            boolean append = false;

            if (file.exists()) {
                System.out.println("Файл \"" + path + "\" вже існує.");
                System.out.print("1 - перезаписати, 2 - дописати в кінець: ");
                String mode = scanner.nextLine().trim();
                append = mode.equals("2");
            } else {
                System.out.print("Файл не існує. Створити його? (так/ні): ");
                String answer = scanner.nextLine().trim().toLowerCase();
                if (!answer.equals("так") && !answer.equals("т") && !answer.equals("y") && !answer.equals("yes")) {
                    System.out.println("Введіть іншу назву файлу.");
                    continue;
                }
                try {
                    if (!file.createNewFile()) {
                        System.out.println("Не вдалося створити файл. Спробуйте ще раз.");
                        continue;
                    }
                } catch (IOException e) {
                    System.out.println("Помилка створення файлу: " + e.getMessage());
                    continue;
                }
            }
            return new WriteConfig(file, append);
        }
    }

    public static class WriteConfig {
        private final File file;
        private final boolean append;

        public WriteConfig(File file, boolean append) {
            this.file = file;
            this.append = append;
        }

        public File getFile() {
            return file;
        }

        public boolean isAppend() {
            return append;
        }
    }
}

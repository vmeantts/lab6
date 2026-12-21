import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) throws Exception {

        // Задание 1. Рефлексия и аннотации
        System.out.println("=== ЗАДАНИЕ 1 ===");
        Invoker.invokeMethods();

        // Задание 2. Работа с файловой системой
        System.out.println("\n=== ЗАДАНИЕ 2 ===");

        Path dir = Paths.get("Ivanova");
        Path file = dir.resolve("Varya");

        // Создание основной директории
        Files.createDirectories(dir);

        // Создание файла Varya
        if (!Files.exists(file)) {
            Files.createFile(file);
        }

        // Создание вложенных директорий dir1/dir2/dir3
        Path dir1 = dir.resolve("dir1");
        Path dir2 = dir1.resolve("dir2");
        Path dir3 = dir2.resolve("dir3");
        Files.createDirectories(dir3);

        // Копирование файла Varya в dir3
        Path copy = dir3.resolve(file.getFileName());
        Files.copy(file, copy, StandardCopyOption.REPLACE_EXISTING);

        // Создание file1 в dir1
        Path file1 = dir1.resolve("file1");
        if (!Files.exists(file1)) {
            Files.createFile(file1);
        }

        // Создание file2 в dir2
        Path file2 = dir2.resolve("file2");
        if (!Files.exists(file2)) {
            Files.createFile(file2);
        }

        // Рекурсивный обход директории
        System.out.println("\nСодержимое директории:");
        try (Stream<Path> paths = Files.walk(dir)) {
            paths.forEach(path -> {
                if (Files.isDirectory(path)) {
                    System.out.println("D: " + path);
                } else {
                    System.out.println("F: " + path);
                }
            });
        }

        // Удаление dir1 со всем содержимым
        try (Stream<Path> paths = Files.walk(dir1)) {
            List<Path> allPaths = paths
                    .sorted(Comparator.reverseOrder())
                    .toList();

            for (Path path : allPaths) {
                Files.delete(path);
            }
        }

        System.out.println("\ndir1 успешно удалена!");
    }
}



// Лабораторная работа №6
package com.example.task02;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class Task02Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        // Ручное тестирование метода
        /*
        System.out.println(listFiles(Paths.get("task02/src/main/resources/")));
        */
    }

    public static List<Path> listFiles(Path rootDir) throws IOException, InterruptedException {
        List<Path> fileList = new ArrayList<>();
        traverseDirectory(rootDir, fileList);
        return fileList;
    }

    private static void traverseDirectory(Path directory, List<Path> fileList) throws IOException {
        // Используем DirectoryStream для обхода содержимого каталога
        // Это эффективнее чем File.listFiles() и работает с символическими ссылками
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(directory)) {
            for (Path entry : stream) {
                if (Files.isDirectory(entry)) {
                    // Рекурсивный вызов для подкаталогов
                    traverseDirectory(entry, fileList);
                } else if (Files.isRegularFile(entry)) {
                    // Добавляем только обычные файлы (не директории и не симлинки)
                    fileList.add(entry);
                }
                // Игнорируем символические ссылки и специальные файлы
            }
        } catch (AccessDeniedException e) {
            // Пропускаем директории без прав доступа
            System.err.println("Нет доступа к директории: " + directory);
        }
    }
}
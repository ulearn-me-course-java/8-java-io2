package com.example.task01;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Task01Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        // Ручное тестирование метода
        System.out.println(extractSoundName(new File("task01/src/main/resources/3727.mp3")));
    }

    public static String extractSoundName(File file) throws IOException, InterruptedException {
        // Проверка, что файл существует
        if (!file.exists()) {
            throw new IOException("File does not exist: " + file.getAbsolutePath());
        }

        // Определяем путь к ffprobe в зависимости от ОС
        String ffprobePath;
        String os = System.getProperty("os.name").toLowerCase();

        ffprobePath = "C:\\ffmpeg-2025-12-07-git-c4d22f2d2c-full_build\\bin\\ffprobe.exe";

        // Создаем команду для запуска ffprobe
        ProcessBuilder processBuilder = new ProcessBuilder(
                ffprobePath,
                "-v", "error",        // Только ошибки
                "-of", "flat",        // Формат вывода
                "-show_format",       // Показать информацию о формате
                file.getAbsolutePath() // Путь к mp3-файлу
        );

        // Запускаем процесс
        Process process = processBuilder.start();

        // Читаем вывод команды построчно
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Ищем строку с заголовком
                if (line.startsWith("format.tags.title=")) {
                    // Извлекаем значение
                    String title = line.substring("format.tags.title=".length());
                    // Убираем кавычки
                    title = title.replaceAll("^\"|\"$", "");
                    process.waitFor();
                    return title;
                }
            }
            process.waitFor();
        }
        return "Unknown";
    }

    private static String extractValueFromLine(String line) {
        // Находим позицию знака равенства
        int equalsIndex = line.indexOf('=');
        if (equalsIndex == -1) {
            return null;
        }

        // Берем часть строки после знака равенства
        String valuePart = line.substring(equalsIndex + 1).trim();

        // Убираем кавычки если они есть
        if (valuePart.startsWith("\"") && valuePart.endsWith("\"")) {
            valuePart = valuePart.substring(1, valuePart.length() - 1);
        }

        return valuePart;
    }
}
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
        // Создаем команду для выполнения в командной строке
        List<String> command = new ArrayList<>();
        command.add("ffprobe");
        command.add("-v");
        command.add("error");
        command.add("-of");
        command.add("flat");
        command.add("-show_format");
        command.add(file.getAbsolutePath());

        // Создаем ProcessBuilder для запуска внешнего процесса
        ProcessBuilder processBuilder = new ProcessBuilder(command);

        // Запускаем процесс и ждем его завершения
        Process process = processBuilder.start();

        // Читаем вывод процесса
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream()))) {

            String line;
            // Построчно читаем вывод пока не найдем нужную информацию
            while ((line = reader.readLine()) != null) {
                // Ищем строку с названием трека
                if (line.startsWith("format.tags.title")) {
                    // Извлекаем значение из строки
                    return extractValueFromLine(line);
                }
            }
        }

        // Дожидаемся завершения процесса
        int exitCode = process.waitFor();
        if (exitCode != 0) {
            throw new IOException("FFprobe завершился с ошибкой, код: " + exitCode);
        }

        return null; // Если название не найдено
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
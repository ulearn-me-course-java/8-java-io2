package com.example.task01;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.stream.Stream;

public class Task01Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:

        System.out.println(extractSoundName(new File("task01/src/main/resources/3727.mp3")));
    }

    public static String extractSoundName(File file) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder();
        System.out.println(file.getAbsolutePath());
        pb.command("C:\\Users\\savil\\OneDrive\\Рабочий стол\\ffmpeg-8.0.1-essentials_build\\bin\\ffprobe.exe",
                        "-v", "error",
                        "-of", "flat",
                        "-show_format"
                        , file.getAbsolutePath())
                .redirectOutput(ProcessBuilder.Redirect.PIPE);

        String res = "";
        Process process = pb.start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            String title = "format.tags.title=";
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(title)) {
                    res = line.substring(title.length()).replaceAll("\"", "");
                }
            }
        }
        return res;
    }
}

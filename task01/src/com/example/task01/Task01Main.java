package com.example.task01;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

public class Task01Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        System.out.println(extractSoundName(new File("task01/src/main/resources/3727.mp3")));
    }

    public static String extractSoundName(File file) throws IOException {
        ProcessBuilder processBuilder = new ProcessBuilder(
                "C:\\Users\\user\\Desktop\\ffmpeg\\ffmpeg-8.0.1-full_build\\bin\\ffprobe.exe",
                "-v", "error",
                "-of", "flat",
                "-show_format",
                file.getAbsolutePath()
        );

        try {
            Process process = processBuilder.start();
            StringBuilder output = new StringBuilder();

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    output.append(line).append("\n");
                    if (line.startsWith("format.tags.title=")) {
                        String title = line.substring(line.indexOf('"') + 1, line.lastIndexOf('"'));

                        process.waitFor();
                        return title;
                    }
                }
            }

            return null;

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

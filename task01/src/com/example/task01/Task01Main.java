package com.example.task01;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

public class Task01Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:


        System.out.println(extractSoundName(new File("task01/src/main/resources/3727.mp3")));

    }

    public static String extractSoundName(File file) throws IOException, InterruptedException {
        // your implementation here
        String ffmpeg = "D:\\8-java-io2\\ffmpeg-2025-11-10-git-133a0bcb13-essentials_build\\bin\\ffprobe.exe";
        ProcessBuilder processBuilder = new ProcessBuilder();
        processBuilder.command(ffmpeg, "-v", "error", "-of", "flat", "-show_format", file.getAbsolutePath())
                .redirectErrorStream(true);
        Process process = processBuilder.start();
        try (BufferedReader bufferedReader = new BufferedReader(
                new InputStreamReader((process.getInputStream())))) {
            String line = bufferedReader.readLine();
            while (line != null){
                if (line.contains("title")) {
                    return line.split("=")[1].replace("\"", "");
                }
                line = bufferedReader.readLine();
            }
        }
        return null;
    }
}

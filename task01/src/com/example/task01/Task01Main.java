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
        ProcessBuilder pb = new ProcessBuilder();
        pb.command("C:\\Users\\User\\Downloads\\ffmpeg-8.0.1-essentials_build\\bin\\ffprobe.exe",
                "-v", "error",
                "-of" ,"flat",
                "-show_format",
                file.getAbsolutePath());
        pb.directory(new File("E:\\kek\\8-java-io2"));
        Process process = pb.start();
        String soundName = null;
        try{ BufferedReader bfreader = new BufferedReader(
                new InputStreamReader(process.getInputStream()));

            String line;

            while ((line = bfreader.readLine()) != null){
                if (line.startsWith("format.tags.title=")) {
                    soundName = line.substring("format.tags.title=".length());
                    if(soundName.startsWith("\"") && soundName.endsWith("\"")){
                        soundName = soundName.substring(1, soundName.length()-1);
                    }
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        int exValue = process.waitFor();
        if(exValue != 0){
            throw new RuntimeException("ffprobe завершился с ошибкой: " + exValue);
        }
        return soundName != null ? soundName : "Unknown";
    }
}

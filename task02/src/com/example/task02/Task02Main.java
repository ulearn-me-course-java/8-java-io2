package com.example.task02;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

public class Task02Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:

        System.out.println(listFiles(Paths.get("task02/src/main/resources/")));

    }
    public static List<Path> listFiles(Path rootDir) {
        List<Path> result = new ArrayList<>();
        collectFiles(new File(rootDir.toString()), result);
        return result;
    }

    private static void collectFiles(File dir, List<Path> result) {
        if (dir.isDirectory()) {
            File[] files = dir.listFiles(); // может вернуть null
            if (files != null) {
                for (File file : files) {
                    if (file.isFile()) {
                        result.add(file.toPath());
                    } else if (file.isDirectory()) {
                        collectFiles(file, result);
                    }
                }
            }
        }
    }
}

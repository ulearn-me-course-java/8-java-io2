package com.example.task03;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;

public class Task03Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        // Ручное тестирование метода
        /*
        System.out.println(deserialize(new FileInputStream("task03/src/main/resources/example1.bin")));
        */
    }

    public static SampleData deserialize(InputStream inputStream) throws IOException, ClassNotFoundException {
        // Создаем ObjectInputStream для десериализации
        try (ObjectInputStream ois = new ObjectInputStream(inputStream)) {
            // Читаем и возвращаем объект SampleData
            return (SampleData) ois.readObject();
        }
        // try-with-resources автоматически закроет поток
    }
}
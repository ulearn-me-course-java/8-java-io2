package com.example.task03;

import java.io.*;
import java.nio.file.Files;

public class Task03Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:

        System.out.println(deserialize(new FileInputStream("task03/src/main/resources/example1.bin")));

        SampleData sd = deserialize(new FileInputStream("task03/src/main/resources/example2.bin"));
        System.out.println("Name: " + sd.name);
        System.out.println("Value: " + sd.value);
        System.out.println("Date: " + sd.date);
    }

    public static SampleData deserialize(InputStream inputStream) throws IOException, ClassNotFoundException {
        SampleData sd;
        try (ObjectInputStream ois = new ObjectInputStream(inputStream)) {
            sd = (SampleData) ois.readObject();
        }
        return sd;
    }
}

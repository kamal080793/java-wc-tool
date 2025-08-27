package com.example;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

public class WCTool {
    public static void main(String[] args) {

        List<String> operations = Arrays.asList("-c", "-l", "-w", "-m");

        if (args.length == 0) {
            System.out.println("Usage: ccwc [-c | -l | -w | -m] [file]");
            return;
        }

        for (String s : args) {
            System.out.println(s);
        }

        String option = null;
        String fileName = null;

        if (args.length >= 2) {
            option = operations.contains(args[1]) ? args[1] : null;
            fileName = (args.length == 2) ? args[1] : args[2];
        }

        try {
            if (fileName != null) {
                processFile(option, fileName);
            } else {
                processFile(option);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    private static void processFile(String option, String fileName) throws IOException {
        int byteCount = 0;
        int lineCount = 0;
        int wordCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                lineCount++;
                byteCount += line.getBytes(StandardCharsets.UTF_8).length;

                String[] words = line.trim().split("\\s+");
                if (words.length == 1 && words[0].isEmpty()) {
                    // Line contains only whitespace
                    continue;
                }
                wordCount += words.length;
            }

            switch (option) {
                case "-c":
                    System.out.printf("Bytes: %d in file: %s%n", byteCount, fileName);
                    break;
                case "-l":
                    System.out.printf("Lines: %d in file: %s%n", lineCount, fileName);
                    break;
                case "-w":
                    System.out.printf("Words: %d in file: %s%n", wordCount, fileName);
                    break;
                case "-m":
                    // For simplicity, we will treat characters as bytes in this implementation
                    System.out.printf("Characters: %d in file: %s%n", byteCount, fileName);
                    break;
                case null:
                default:
                    System.out.printf("Lines: %d%nWords: %d%nCharacters: %d%nfor file: %s%n", lineCount, wordCount, byteCount, fileName);
                    break;
            }
        }
    }

    private static void processFile(String option) throws IOException {
        int byteCount = 0;
        int lineCount = 0;
        int wordCount = 0;

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String line;

            while ((line = reader.readLine()) != null) {
                lineCount++;
                byteCount += line.getBytes(StandardCharsets.UTF_8).length;

                String[] words = line.trim().split("\\s+");
                if (words.length == 1 && words[0].isEmpty()) {
                    // Line contains only whitespace
                    continue;
                }
                wordCount += words.length;
            }

            switch (option) {
                case "-c":
                    System.out.printf("Bytes: %d%n", byteCount);
                    break;
                case "-l":
                    System.out.printf("Lines: %d%n", lineCount);
                    break;
                case "-w":
                    System.out.printf("Words: %d%n", wordCount);
                    break;
                case "-m":
                    // For simplicity, we will treat characters as bytes in this implementation
                    System.out.printf("Characters: %d%n", byteCount);
                    break;
                case null:
                default:
                    System.out.printf("Lines: %d%nWords: %d%nCharacters: %d%n", lineCount, wordCount, byteCount);
                    break;
            }
        }
    }
}

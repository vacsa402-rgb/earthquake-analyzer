package ru.netology.yadryshnikov.reader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/** Читает CSV-файл из classpath и возвращает его строки. */
public class EarthquakeReader {
    private final String resourcePath;

    /** Создаёт читатель для указанного файла в resources. */
    public EarthquakeReader(String resourcePath) {
        this.resourcePath = resourcePath;
    }

    /** Читает все непустые строки ресурса, включая заголовок. */
    public List<String> readFile() {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(resourcePath);
        if (inputStream == null) {
            throw new IllegalStateException("Ресурс не найден: " + resourcePath);
        }

        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    lines.add(line);
                }
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Ошибка чтения CSV: " + resourcePath, exception);
        }
        return lines;
    }
}

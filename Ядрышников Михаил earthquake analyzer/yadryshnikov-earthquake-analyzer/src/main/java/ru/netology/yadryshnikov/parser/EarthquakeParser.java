package ru.netology.yadryshnikov.parser;

import ru.netology.yadryshnikov.model.Earthquake;

/** Преобразует одну строку CSV в объект Earthquake. */
public class EarthquakeParser {
    /** Разбирает строку с пятью полями; некорректные данные приводят к исключению. */
    public Earthquake parseLine(String line) {
        String[] fields = line.split(",", -1);
        if (fields.length != 5) {
            throw new IllegalArgumentException("Ожидалось 5 полей, получено " + fields.length);
        }

        String id = fields[0].trim();
        String place = fields[1].trim();
        if (id.isEmpty() || place.isEmpty()) {
            throw new IllegalArgumentException("Пустой идентификатор или место события");
        }

        double magnitude = Double.parseDouble(fields[2].trim());
        double depth = Double.parseDouble(fields[3].trim());
        int year = Integer.parseInt(fields[4].trim());
        if (magnitude < 0 || depth < 0) {
            throw new IllegalArgumentException("Магнитуда и глубина не могут быть отрицательными");
        }
        return new Earthquake(id, place, magnitude, depth, year);
    }
}

package ru.netology.yadryshnikov.model;

/** Модель записи о землетрясении. */
public class Earthquake {
    public static final String UNKNOWN_PLACE = "Unknown";

    private String id;
    private String place;
    private Double magnitude;
    private Double depth;
    private Integer year;

    /** Создаёт пустую запись для последующего заполнения. */
    public Earthquake() {
    }

    /** Создаёт запись со всеми полями. */
    public Earthquake(String id, String place, Double magnitude, Double depth, Integer year) {
        this.id = id;
        this.place = place;
        this.magnitude = magnitude;
        this.depth = depth;
        this.year = year;
    }

    /** Возвращает уникальный идентификатор записи. */
    public String getId() { return id; }
    /** Устанавливает уникальный идентификатор записи. */
    public void setId(String id) { this.id = id; }
    /** Возвращает место события. */
    public String getPlace() { return place; }
    /** Устанавливает место события. */
    public void setPlace(String place) { this.place = place; }
    /** Возвращает магнитуду. */
    public Double getMagnitude() { return magnitude; }
    /** Устанавливает магнитуду. */
    public void setMagnitude(Double magnitude) { this.magnitude = magnitude; }
    /** Возвращает глубину очага в километрах. */
    public Double getDepth() { return depth; }
    /** Устанавливает глубину очага в километрах. */
    public void setDepth(Double depth) { this.depth = depth; }
    /** Возвращает год события. */
    public Integer getYear() { return year; }
    /** Устанавливает год события. */
    public void setYear(Integer year) { this.year = year; }

    /** Возвращает текстовое представление записи. */
    @Override
    public String toString() {
        return String.format("Earthquake{id='%s', place='%s', magnitude=%.2f, depth=%.2f, year=%d}",
                id, place, magnitude, depth, year);
    }
}

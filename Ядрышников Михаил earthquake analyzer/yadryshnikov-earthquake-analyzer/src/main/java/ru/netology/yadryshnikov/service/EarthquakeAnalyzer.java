package ru.netology.yadryshnikov.service;

import ru.netology.yadryshnikov.model.Earthquake;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Публичный контракт анализа данных о землетрясениях. */
public interface EarthquakeAnalyzer {
    /** Загружает переданные записи в хранилище. */
    void load(List<Earthquake> earthquakes);
    /** Возвращает все записи. */
    List<Earthquake> getAll();
    /** Возвращает записи указанного места. */
    List<Earthquake> getByPlace(String place);
    /** Возвращает уникальные места событий. */
    Set<String> getUniquePlaces();
    /** Возвращает количество записей по годам. */
    Map<Integer, Integer> countByYear();
    /** Возвращает среднюю магнитуду. */
    double averageMagnitude();
    /** Возвращает максимальную магнитуду. */
    double maxMagnitude();
    /** Возвращает среднюю глубину очага. */
    double averageDepth();
}

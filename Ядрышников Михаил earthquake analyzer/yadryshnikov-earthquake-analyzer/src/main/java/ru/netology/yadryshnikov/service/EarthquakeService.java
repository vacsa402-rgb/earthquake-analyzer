package ru.netology.yadryshnikov.service;

import ru.netology.yadryshnikov.calculation.AverageCalculation;
import ru.netology.yadryshnikov.calculation.Calculation;
import ru.netology.yadryshnikov.calculation.MaxCalculation;
import ru.netology.yadryshnikov.model.Earthquake;
import ru.netology.yadryshnikov.repository.EarthquakeRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/** Реализует сценарии анализа, делегируя формулы объектам Calculation. */
public class EarthquakeService implements EarthquakeAnalyzer {
    private final EarthquakeRepository repository;
    private final List<Calculation<Double>> magnitudeCalculations;

    /** Создаёт сервис, получающий хранилище через конструктор. */
    public EarthquakeService(EarthquakeRepository repository) {
        this.repository = repository;
        this.magnitudeCalculations = List.of(new MaxCalculation(), new AverageCalculation());
    }

    /** Загружает список записей в репозиторий. */
    @Override
    public void load(List<Earthquake> earthquakes) {
        for (Earthquake earthquake : earthquakes) repository.create(earthquake);
    }

    /** Возвращает все записи из репозитория. */
    @Override
    public List<Earthquake> getAll() {
        return repository.findAll();
    }

    /** Возвращает все записи, если фильтр не задан. */
    public List<Earthquake> getByPlace() {
        return getAll();
    }

    /** Возвращает записи, соответствующие указанному месту. */
    @Override
    public List<Earthquake> getByPlace(String place) {
        return getAll().stream()
                .filter(item -> item.getPlace() != null && item.getPlace().equalsIgnoreCase(place))
                .collect(Collectors.toList());
    }

    /** Возвращает уникальные названия мест. */
    @Override
    public Set<String> getUniquePlaces() {
        Set<String> places = new LinkedHashSet<>();
        for (Earthquake earthquake : getAll()) {
            if (earthquake.getPlace() != null) places.add(earthquake.getPlace());
        }
        return places;
    }

    /** Группирует записи по году, используя getOrDefault для накопления. */
    @Override
    public Map<Integer, Integer> countByYear() {
        Map<Integer, Integer> result = new LinkedHashMap<>();
        for (Earthquake earthquake : getAll()) {
            Integer year = earthquake.getYear();
            result.put(year, result.getOrDefault(year, 0) + 1);
        }
        return result;
    }

    /** Возвращает среднюю магнитуду через наследника Calculation. */
    @Override
    public double averageMagnitude() {
        return magnitudeCalculations.get(1).calculate(extractMagnitudes(getAll()));
    }

    /** Возвращает максимальную магнитуду через наследника Calculation. */
    @Override
    public double maxMagnitude() {
        return magnitudeCalculations.get(0).calculate(extractMagnitudes(getAll()));
    }

    /** Возвращает среднюю глубину очага. */
    @Override
    public double averageDepth() {
        List<Double> depths = new ArrayList<>();
        for (Earthquake earthquake : getAll()) depths.add(earthquake.getDepth());
        return new AverageCalculation().calculate(depths);
    }

    private List<Double> extractMagnitudes(List<Earthquake> earthquakes) {
        List<Double> magnitudes = new ArrayList<>();
        for (Earthquake earthquake : earthquakes) magnitudes.add(earthquake.getMagnitude());
        return magnitudes;
    }

    /** Возвращает список расчётов для демонстрации полиморфизма. */
    public List<Calculation<Double>> getMagnitudeCalculations() {
        return magnitudeCalculations;
    }
}

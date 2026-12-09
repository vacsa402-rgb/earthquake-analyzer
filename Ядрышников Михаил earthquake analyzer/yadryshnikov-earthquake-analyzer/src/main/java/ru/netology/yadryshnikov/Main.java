package ru.netology.yadryshnikov;

import ru.netology.yadryshnikov.model.Earthquake;
import ru.netology.yadryshnikov.parser.EarthquakeParser;
import ru.netology.yadryshnikov.reader.EarthquakeReader;
import ru.netology.yadryshnikov.repository.EarthquakeRepository;
import ru.netology.yadryshnikov.report.ReportWriter;
import ru.netology.yadryshnikov.service.EarthquakeService;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Точка входа: собирает компоненты приложения и запускает анализ. */
public class Main {
    /** Загружает CSV, демонстрирует CRUD, выполняет расчёты и формирует отчёт. */
    public static void main(String[] args) {
        EarthquakeRepository repository = new EarthquakeRepository();
        EarthquakeParser parser = new EarthquakeParser();
        EarthquakeReader reader = new EarthquakeReader("earthquakes.csv");
        EarthquakeService service = new EarthquakeService(repository);

        List<String> lines = reader.readFile();
        List<Earthquake> earthquakes = new ArrayList<>();
        for (int lineNumber = 1; lineNumber < lines.size(); lineNumber++) {
            String line = lines.get(lineNumber);
            try {
                earthquakes.add(parser.parseLine(line));
            } catch (IllegalArgumentException exception) {
                System.err.printf("Строка %d пропущена: %s. Причина: %s%n",
                        lineNumber + 1, line, exception.getMessage());
            }
        }

        service.load(earthquakes);
        demonstrateCrud(repository, service);

        System.out.println("\nПОЛИМОРФНЫЕ РАСЧЁТЫ");
        List<Double> magnitudes = new ArrayList<>();
        for (Earthquake earthquake : service.getAll()) magnitudes.add(earthquake.getMagnitude());
        service.getMagnitudeCalculations().forEach(calculation -> calculation.print(magnitudes));

        new ReportWriter().writeReport(service, Path.of("report.txt"));
    }

    private static void demonstrateCrud(EarthquakeRepository repository, EarthquakeService service) {
        List<Earthquake> all = service.getAll();
        if (!all.isEmpty()) {
            Earthquake first = repository.findById(all.get(0).getId());
            if (first != null) {
                repository.update(first);
            }
        }

        Earthquake demonstrationRecord =
                new Earthquake("DEMO_DELETE", "Demo", 1.0, 1.0, 2000);
        repository.create(demonstrationRecord);
        repository.delete(demonstrationRecord.getId());
        repository.findAll();
    }
}

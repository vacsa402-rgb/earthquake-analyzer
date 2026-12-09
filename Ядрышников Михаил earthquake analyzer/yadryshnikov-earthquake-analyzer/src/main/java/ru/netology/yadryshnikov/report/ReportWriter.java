package ru.netology.yadryshnikov.report;

import ru.netology.yadryshnikov.model.Earthquake;
import ru.netology.yadryshnikov.service.EarthquakeAnalyzer;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/** Формирует табличный отчёт, печатает его и сохраняет в файл. */
public class ReportWriter {
    /** Создаёт отчёт по данным сервиса, выводит его в консоль и записывает в UTF-8. */
    public void writeReport(EarthquakeAnalyzer analyzer, Path outputPath) {
        List<Earthquake> earthquakes = analyzer.getAll();
        StringBuilder report = new StringBuilder();
        report.append("ОТЧЁТ ПО ЗЕМЛЕТРЯСЕНИЯМ\n");
        report.append("--------------------------------------------------------------------------------\n");
        report.append(String.format("%-8s %-14s %10s %10s %8s%n",
                "ID", "Место", "Магнитуда", "Глубина", "Год"));
        report.append("--------------------------------------------------------------------------------\n");
        for (Earthquake earthquake : earthquakes) {
            report.append(String.format("%-8s %-14s %10.2f %10.2f %8d%n",
                    earthquake.getId(), earthquake.getPlace(), earthquake.getMagnitude(),
                    earthquake.getDepth(), earthquake.getYear()));
        }
        report.append("--------------------------------------------------------------------------------\n");
        report.append(String.format("Количество записей: %d%n", earthquakes.size()));
        report.append(String.format("Средняя магнитуда: %.2f%n", analyzer.averageMagnitude()));
        report.append(String.format("Максимальная магнитуда: %.2f%n", analyzer.maxMagnitude()));
        report.append(String.format("Средняя глубина: %.2f км%n", analyzer.averageDepth()));
        report.append("Уникальные места: ").append(analyzer.getUniquePlaces()).append('\n');
        report.append("Количество событий по годам:\n");
        for (Map.Entry<Integer, Integer> entry : analyzer.countByYear().entrySet()) {
            report.append(String.format("  %d: %d%n", entry.getKey(), entry.getValue()));
        }

        String result = report.toString();
        System.out.print(result);
        try (BufferedWriter writer = Files.newBufferedWriter(outputPath, StandardCharsets.UTF_8)) {
            writer.write(result);
        } catch (IOException exception) {
            throw new IllegalStateException("Не удалось сохранить отчёт: " + outputPath, exception);
        }
        System.out.println("Отчёт сохранён: " + outputPath.toAbsolutePath());
    }
}

package ru.netology.yadryshnikov.calculation;

import java.util.List;

/** Вычисляет среднее арифметическое числовых значений. */
public class AverageCalculation extends Calculation<Double> {
    /** Создаёт расчёт среднего значения. */
    public AverageCalculation() {
        super("Средняя магнитуда");
    }

    /** Возвращает среднее, пропуская null; для пустого набора возвращает 0.0. */
    @Override
    public double calculate(List<Double> data) {
        if (data == null || data.isEmpty()) return 0.0;
        double sum = 0.0;
        int count = 0;
        for (Double value : data) {
            if (value != null) {
                sum += value;
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }
}

package ru.netology.yadryshnikov.calculation;

import java.util.List;

/** Находит максимальное числовое значение. */
public class MaxCalculation extends Calculation<Double> {
    /** Создаёт расчёт максимума. */
    public MaxCalculation() {
        super("Максимальная магнитуда");
    }

    /** Возвращает максимум, пропуская null; для пустого списка возвращает 0.0. */
    @Override
    public double calculate(List<Double> data) {
        if (data == null || data.isEmpty()) return 0.0;
        double max = Double.NEGATIVE_INFINITY;
        boolean found = false;
        for (Double value : data) {
            if (value != null) {
                max = Math.max(max, value);
                found = true;
            }
        }
        return found ? max : 0.0;
    }
}

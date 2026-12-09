package ru.netology.yadryshnikov.calculation;

import java.util.List;

/** Базовый тип расчёта числовых показателей. */
public abstract class Calculation<T extends Number> {
    private final String name;

    /** Создаёт расчёт с отображаемым названием. */
    protected Calculation(String name) {
        this.name = name;
    }

    /** Возвращает название расчёта. */
    public String getName() {
        return name;
    }

    /** Вычисляет показатель для переданного списка. */
    public abstract double calculate(List<T> data);

    /** Выполняет расчёт и печатает результат. */
    public void print(List<T> data) {
        System.out.printf("%-24s %8.2f%n", name, calculate(data));
    }
}

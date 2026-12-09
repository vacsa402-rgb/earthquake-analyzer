package ru.netology.yadryshnikov.repository;

import ru.netology.yadryshnikov.model.Earthquake;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Хранит землетрясения в памяти и предоставляет CRUD-операции. */
public class EarthquakeRepository {
    private final Map<String, Earthquake> records = new LinkedHashMap<>();

    /** Добавляет запись; повторный идентификатор считается ошибкой. */
    public void create(Earthquake earthquake) {
        if (records.containsKey(earthquake.getId())) {
            throw new IllegalArgumentException("Запись с id " + earthquake.getId() + " уже существует");
        }
        records.put(earthquake.getId(), earthquake);
    }

    /** Находит запись по идентификатору или возвращает null. */
    public Earthquake findById(String id) {
        return records.get(id);
    }

    /** Заменяет существующую запись с тем же идентификатором. */
    public void update(Earthquake earthquake) {
        if (!records.containsKey(earthquake.getId())) {
            throw new IllegalArgumentException("Нельзя обновить отсутствующую запись: " + earthquake.getId());
        }
        records.put(earthquake.getId(), earthquake);
    }

    /** Удаляет запись по идентификатору и возвращает удалённый объект или null. */
    public Earthquake delete(String id) {
        return records.remove(id);
    }

    /** Возвращает копию списка всех хранящихся записей. */
    public List<Earthquake> findAll() {
        return new ArrayList<>(records.values());
    }
}

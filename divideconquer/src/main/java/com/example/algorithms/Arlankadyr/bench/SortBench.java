package com.example.algorithms.Arlankadyr.bench;

import com.example.algorithms.Arlankadyr.metrics.Metrics;
import com.example.algorithms.Arlankadyr.sort.MergeSort;
import com.example.algorithms.Arlankadyr.sort.QuickSort;

import java.util.Locale;
import java.util.Random;
import java.util.Map;

public class SortBench {

    private static final Map<String, SortAlgorithm> algorithms = Map.of(
            "mergesort", (a, m) -> MergeSort.sort(a, m),
            "quicksort", (a, m) -> QuickSort.sort(a, m)
    );

    public static void main(String[] args) {
        // Устанавливаем локаль для вывода чисел
        Locale.setDefault(Locale.US);

        // Получаем количество элементов из аргументов командной строки (по умолчанию 100_000)
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 100_000;
        Integer[] base = new Random(42).ints(n).boxed().toArray(Integer[]::new);

        // Получаем алгоритм сортировки из аргументов командной строки (по умолчанию quicksort)
        String algorithm = args.length > 1 ? args[1] : "quicksort";

        // Проверяем, существует ли такой алгоритм
        if (algorithms.containsKey(algorithm)) {
            bench(algorithm, base.clone(), algorithms.get(algorithm));
        } else {
            System.out.println("Неизвестный алгоритм сортировки. Доступные: mergesort, quicksort.");
        }
    }

    // Метод для проведения теста на сортировку
    private static void bench(String name, Integer[] a, SortAlgorithm algorithm) {
        Metrics m = new Metrics();
        long t0 = System.nanoTime();

        // Запуск алгоритма сортировки
        algorithm.sort(a, m);

        long t1 = System.nanoTime();

        // Вывод результатов
        System.out.printf("%s,%d,%.3f,%d,%d,%d%n",
                name, a.length, (t1 - t0) / 1e6, m.maxDepth, m.comparisons, m.moves);
    }

    // Интерфейс для алгоритма сортировки
    @FunctionalInterface
    interface SortAlgorithm {
        void sort(Integer[] a, Metrics m);
    }
}

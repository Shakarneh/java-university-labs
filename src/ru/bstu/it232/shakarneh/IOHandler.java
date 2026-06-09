package ru.bstu.it232.shakarneh;

/**
 * <p>Интерфейс для ввода и вывода данных.</p>
 *
 * <p>Определяет контракт для всех классов, реализующих ввод данных
 * с консоли или из файла. Позволяет использовать один объект
 * для работы с разными источниками ввода.</p>
 *
 * @author Shakarneh
 * @version 1.0
 */
public interface IOHandler {

    /**
     * Считывает целое число.
     *
     * @param message сообщение пользователю
     * @return введённое целое число
     */
    int readInt(String message);

    /**
     * Считывает вещественное число.
     *
     * @param message сообщение пользователю
     * @return введённое вещественное число
     */
    double readDouble(String message);

    /**
     * Считывает строку.
     *
     * @param message сообщение пользователю
     * @return введённая строка
     */
    String readString(String message);

    /**
     * Считывает массив целых чисел.
     *
     * @param size количество элементов
     * @return массив целых чисел
     */
    int[] readIntArray(int size);

    /**
     * Закрывает ресурсы.
     */
    void close();
}
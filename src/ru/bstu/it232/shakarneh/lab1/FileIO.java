package ru.bstu.it232.shakarneh.lab1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * <p>Утилитный класс для последовательного чтения данных из текстового файла.</p>
 *
 * <p>Предоставляет статические методы для открытия файла, считывания
 * данных различных типов и закрытия файла после завершения работы.</p>
 *
 * <p>Типичный порядок использования:</p>
 * <ol>
 *   <li>Вызвать {@link #openFile(String)} для открытия файла.</li>
 *   <li>Использовать методы чтения данных.</li>
 *   <li>Вызвать {@link #closeFile()} для закрытия файла.</li>
 * </ol>
 *
 * <p>Класс является утилитным — создание экземпляров не предусмотрено.</p>
 *
 * @author Shakarneh
 * @version 1.0
 * @see ConsoleIO
 */
public class FileIO {

    private static Scanner fileScanner;

    /**
     * Закрытый конструктор утилитного класса.
     * Предотвращает создание экземпляров данного класса извне.
     */
    private FileIO() {
    }

    /**
     * <p>Открывает текстовый файл для последовательного чтения данных.</p>
     *
     * <p>Если файл не найден по указанному пути, выводится сообщение
     * об ошибке и выбрасывается исключение.</p>
     *
     * @param fileName путь к файлу; не должен быть {@code null}
     * @throws RuntimeException если файл не найден
     */
    public static void openFile(String fileName) {
        try {
            fileScanner = new Scanner(new File(fileName));
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: файл не найден — " + fileName);
            throw new RuntimeException("Не удалось открыть файл: " + fileName, e);
        }
    }

    /**
     * <p>Считывает следующее целое число из открытого файла.</p>
     *
     * @return следующее целое число из файла
     * @throws IllegalStateException если файл не был открыт
     * @throws RuntimeException      если при чтении возникла ошибка
     */
    public static int readInt() {
        checkFileScanner();

        try {
            int value = fileScanner.nextInt();
            return value;
        } catch (Exception e) {
            throw new RuntimeException("Ошибка чтения целого числа из файла.", e);
        }
    }

    /**
     * <p>Считывает следующее вещественное число из открытого файла.</p>
     *
     * @return следующее вещественное число из файла
     * @throws IllegalStateException если файл не был открыт
     * @throws RuntimeException      если при чтении возникла ошибка
     */
    public static double readDouble() {
        checkFileScanner();

        try {
            double value = fileScanner.nextDouble();
            return value;
        } catch (Exception e) {
            throw new RuntimeException("Ошибка чтения числа из файла.", e);
        }
    }

    /**
     * <p>Считывает массив целых чисел из открытого файла.</p>
     *
     * @param size количество элементов для считывания; должно быть больше нуля
     * @return массив целых чисел размером {@code size}
     * @throws IllegalStateException если файл не был открыт
     * @throws RuntimeException      если при чтении возникла ошибка
     */
    public static int[] readIntArray(int size) {
        checkFileScanner();

        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = readInt();
        }

        return array;
    }

    /**
     * <p>Закрывает файловый {@link Scanner} и освобождает связанные ресурсы.</p>
     *
     * <p>Если файл уже закрыт или не был открыт, метод завершается без ошибок.</p>
     */
    public static void closeFile() {
        if (fileScanner != null) {
            fileScanner.close();
            fileScanner = null;
        }
    }

    /**
     * <p>Проверяет, открыт ли файловый {@link Scanner} перед операцией чтения.</p>
     *
     * @throws IllegalStateException если файл не был открыт
     */
    private static void checkFileScanner() {
        if (fileScanner == null) {
            throw new IllegalStateException("Файл не открыт.");
        }
    }
}

package ru.bstu.it232.shakarneh.lab2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * <p>Утилитный класс для последовательного чтения данных из текстового файла.</p>
 *
 * <p>Предоставляет статические методы для открытия файла, считывания
 * данных различных типов и закрытия файла после завершения работы.
 * Данные в файле должны быть записаны в том же порядке, в котором
 * они считываются методами данного класса.</p>
 *
 * <p>Типичный порядок использования:</p>
 * <ol>
 *   <li>Вызвать {@link #openFile(String)} для открытия файла.</li>
 *   <li>Использовать методы {@link #readInt()}, {@link #readDouble()},
 *       {@link #readIntArray(int)} для чтения данных.</li>
 *   <li>Вызвать {@link #closeFile()} для закрытия файла и освобождения ресурсов.</li>
 * </ol>
 *
 * <p>Класс является утилитным — создание экземпляров не предусмотрено.</p>
 *
 * @author Shakarneh
 * @version 1.0
 * @see ConsoleIO
 */
public class FileIO {

    private static final Logger LOGGER = LogManager.getLogger(FileIO.class);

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
     * <p>После успешного открытия файл доступен для чтения через методы
     * {@link #readInt()}, {@link #readDouble()} и {@link #readIntArray(int)}.
     * Если файл не найден по указанному пути, в журнал записывается
     * сообщение об ошибке и выбрасывается исключение.</p>
     *
     * @param fileName путь к файлу (абсолютный или относительный);
     *                 не должен быть {@code null}
     * @throws RuntimeException если файл не найден по указанному пути
     */
    public static void openFile(String fileName) {
        try {
            fileScanner = new Scanner(new File(fileName));
            LOGGER.info("File opened successfully: {}", fileName);
        } catch (FileNotFoundException e) {
            LOGGER.error("File not found: {}", fileName, e);
            System.out.println("Ошибка: файл не найден.");
            throw new RuntimeException("Не удалось открыть файл: " + fileName, e);
        }
    }

    /**
     * <p>Считывает следующее целое число из открытого файла.</p>
     *
     * <p>Файл должен быть предварительно открыт с помощью {@link #openFile(String)}.
     * Если файл не открыт или возникает ошибка при чтении,
     * выбрасывается исключение.</p>
     *
     * @return следующее целое число из файла
     * @throws IllegalStateException если файл не был открыт перед вызовом
     * @throws RuntimeException      если при чтении из файла возникла ошибка
     */
    public static int readInt() {
        checkFileScanner();

        try {
            int value = fileScanner.nextInt();
            LOGGER.debug("Integer value read from file: {}", value);
            return value;
        } catch (Exception e) {
            LOGGER.error("Error while reading integer from file.", e);
            throw new RuntimeException("Ошибка чтения целого числа из файла.", e);
        }
    }

    /**
     * <p>Считывает следующее вещественное число типа {@code double}
     * из открытого файла.</p>
     *
     * <p>Файл должен быть предварительно открыт с помощью {@link #openFile(String)}.
     * Если файл не открыт или возникает ошибка при чтении,
     * выбрасывается исключение.</p>
     *
     * @return следующее вещественное число из файла
     * @throws IllegalStateException если файл не был открыт перед вызовом
     * @throws RuntimeException      если при чтении из файла возникла ошибка
     */
    public static double readDouble() {
        checkFileScanner();

        try {
            double value = fileScanner.nextDouble();
            LOGGER.debug("Double value read from file: {}", value);
            return value;
        } catch (Exception e) {
            LOGGER.error("Error while reading double from file.", e);
            throw new RuntimeException("Ошибка чтения числа из файла.", e);
        }
    }

    /**
     * <p>Считывает массив целых чисел из открытого файла.</p>
     *
     * <p>Считывает ровно {@code size} целых чисел последовательно
     * с помощью {@link #readInt()}. Числа в файле могут быть разделены
     * пробелами или символами новой строки.</p>
     *
     * @param size количество элементов для считывания; должно быть больше нуля
     * @return массив целых чисел размером {@code size},
     *         считанных из файла в порядке их следования
     * @throws IllegalStateException если файл не был открыт перед вызовом
     * @throws RuntimeException      если при чтении возникла ошибка
     */
    public static int[] readIntArray(int size) {
        checkFileScanner();
        LOGGER.debug("Starting reading integer array from file. Size: {}", size);

        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = readInt();
        }

        LOGGER.debug("Integer array successfully read from file.");
        return array;
    }

    /**
     * <p>Закрывает файловый {@link Scanner} и освобождает связанные ресурсы.</p>
     *
     * <p>Если файл уже закрыт или не был открыт, метод завершается
     * без ошибок. Рекомендуется вызывать данный метод в блоке
     * {@code finally} для гарантированного освобождения ресурсов.</p>
     */
    public static void closeFile() {
        if (fileScanner != null) {
            fileScanner.close();
            fileScanner = null;
            LOGGER.info("File scanner closed successfully.");
        }
    }

    /**
     * <p>Проверяет, открыт ли файловый {@link Scanner} перед операцией чтения.</p>
     *
     * <p>Используется внутри класса перед каждой операцией чтения
     * для предотвращения исключений {@link NullPointerException}
     * при обращении к незаинициализированному сканеру.</p>
     *
     * @throws IllegalStateException если файл не был открыт вызовом {@link #openFile(String)}
     */
    private static void checkFileScanner() {
        if (fileScanner == null) {
            LOGGER.error("Attempt to read from file before opening it.");
            throw new IllegalStateException("Файл не открыт.");
        }
    }
}

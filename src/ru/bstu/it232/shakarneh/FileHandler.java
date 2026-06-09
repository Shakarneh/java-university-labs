package ru.bstu.it232.shakarneh;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * <p>Реализация {@link IOHandler} для чтения данных из файла.</p>
 *
 * <p>Читает данные последовательно из текстового файла.
 * Файл открывается при создании объекта и закрывается при вызове {@link #close()}.</p>
 *
 * @author Shakarneh
 * @version 1.0
 * @see IOHandler
 * @see ConsoleHandler
 */
public class FileHandler implements IOHandler {

    private static final Logger LOGGER = LogManager.getLogger(FileHandler.class);

    private Scanner fileScanner;

    /**
     * Конструктор открывает файл для чтения.
     *
     * @param fileName путь к файлу
     * @throws RuntimeException если файл не найден
     */
    public FileHandler(String fileName) {
        try {
            fileScanner = new Scanner(new File(fileName));
            LOGGER.info("FileHandler opened file: {}", fileName);
        } catch (FileNotFoundException e) {
            LOGGER.error("File not found: {}", fileName, e);
            throw new RuntimeException("Файл не найден: " + fileName, e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int readInt(String message) {
        try {
            int value = fileScanner.nextInt();
            LOGGER.debug("Integer read from file: {}", value);
            return value;
        } catch (Exception e) {
            LOGGER.error("Error reading integer from file.", e);
            throw new RuntimeException("Ошибка чтения числа из файла.", e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double readDouble(String message) {
        try {
            double value = fileScanner.nextDouble();
            LOGGER.debug("Double read from file: {}", value);
            return value;
        } catch (Exception e) {
            LOGGER.error("Error reading double from file.", e);
            throw new RuntimeException("Ошибка чтения числа из файла.", e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String readString(String message) {
        try {
            String value = fileScanner.nextLine().trim();
            LOGGER.debug("String read from file: '{}'", value);
            return value;
        } catch (Exception e) {
            LOGGER.error("Error reading string from file.", e);
            throw new RuntimeException("Ошибка чтения строки из файла.", e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int[] readIntArray(int size) {
        LOGGER.debug("Reading integer array from file. Size: {}", size);
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = readInt("");
        }
        return array;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void close() {
        if (fileScanner != null) {
            fileScanner.close();
            fileScanner = null;
            LOGGER.info("FileHandler scanner closed.");
        }
    }
}
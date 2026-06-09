package ru.bstu.it232.shakarneh;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.bstu.it232.shakarneh.lab3.util.NumberParser;

import java.util.Scanner;

/**
 * <p>Реализация {@link IOHandler} для ввода данных с консоли.</p>
 *
 * <p>Использует интеллектуальный парсинг ввода через {@link NumberParser}.
 * При некорректном вводе пользователь получает уведомление об исправлении
 * или сообщение об ошибке с предложением повторить ввод.</p>
 *
 * @author Shakarneh
 * @version 1.0
 * @see IOHandler
 * @see FileHandler
 */
public class ConsoleHandler implements IOHandler {

    private static final Logger LOGGER = LogManager.getLogger(ConsoleHandler.class);

    private final Scanner scanner;

    /**
     * Конструктор создаёт объект с новым {@link Scanner} для System.in.
     */
    public ConsoleHandler() {
        this.scanner = new Scanner(System.in);
        LOGGER.debug("ConsoleHandler initialized.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int readInt(String message) {
        return NumberParser.readInt(scanner, message);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double readDouble(String message) {
        return NumberParser.readDouble(scanner, message);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String readString(String message) {
        return NumberParser.readString(scanner, message);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int[] readIntArray(int size) {
        LOGGER.debug("Reading integer array. Size: {}", size);
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = readInt("Введите элемент " + (i + 1) + ": ");
        }
        return array;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void close() {
        LOGGER.info("Closing ConsoleHandler scanner.");
        scanner.close();
    }
}
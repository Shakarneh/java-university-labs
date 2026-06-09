package ru.bstu.it232.shakarneh.lab3.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 * <p>Утилитный класс для ввода и обработки данных с консоли.</p>
 *
 * <p>Поддерживает интеллектуальный парсинг ввода пользователя:</p>
 * <ul>
 *   <li>Если ввод не содержит цифр (например: {@code "ыва"}) — запрашивается повторный ввод.</li>
 *   <li>Если ввод содержит цифры среди букв (например: {@code "1авы"}) — извлекается число
 *       и пользователь уведомляется об исправлении.</li>
 * </ul>
 *
 * <p>При некорректном вводе пользователю даётся не более 3 попыток.</p>
 *
 * <p>Класс является утилитным — создание его экземпляров не предусмотрено.</p>
 *
 * @author Shakarneh
 * @version 3.0
 */
public class NumberParser {

    private static final Logger LOGGER = LogManager.getLogger(NumberParser.class);

    /** Максимальное количество попыток ввода. */
    private static final int MAX_ATTEMPTS = 3;

    /** Формат даты для ввода и вывода. */
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd.MM.yyyy");

    static {
        DATE_FORMAT.setLenient(false);
    }

    /**
     * Закрытый конструктор утилитного класса.
     */
    private NumberParser() {
    }

    /**
     * <p>Считывает целое число с консоли с интеллектуальным парсингом.</p>
     *
     * <p>Если пользователь вводит строку вида {@code "1авы"}, метод извлекает
     * число {@code 1} и уведомляет пользователя об исправлении.
     * Если строка не содержит цифр — запрашивается повторный ввод.</p>
     *
     * @param scanner объект {@link Scanner} для чтения
     * @param message сообщение пользователю перед вводом
     * @return введённое или извлечённое целое число
     * @throws RuntimeException если все попытки ввода исчерпаны
     */
    public static int readInt(Scanner scanner, String message) {
        LOGGER.debug("Reading integer. Message: '{}'", message);

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);
                LOGGER.debug("Integer read directly: {}", value);
                return value;
            } catch (NumberFormatException e) {
                int parsed = parseFirstInt(input);

                if (parsed != -1) {
                    System.out.println("Ввод исправлен: " + parsed);
                    LOGGER.debug("Integer extracted from input '{}': {}", input, parsed);
                    return parsed;
                }

                LOGGER.warn("No digits found in input: '{}'. Attempt {}/{}", input, attempt, MAX_ATTEMPTS);
                System.out.println("Ошибка: введите целое число. Попытка " + attempt + " из " + MAX_ATTEMPTS + ".");
            }
        }

        LOGGER.error("All {} attempts exhausted for integer input.", MAX_ATTEMPTS);
        throw new RuntimeException("Превышено количество попыток ввода целого числа.");
    }

    /**
     * <p>Считывает вещественное число с консоли с интеллектуальным парсингом.</p>
     *
     * @param scanner объект {@link Scanner} для чтения
     * @param message сообщение пользователю перед вводом
     * @return введённое или извлечённое вещественное число
     * @throws RuntimeException если все попытки ввода исчерпаны
     */
    public static double readDouble(Scanner scanner, String message) {
        LOGGER.debug("Reading double. Message: '{}'", message);

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                double value = Double.parseDouble(input);
                LOGGER.debug("Double read directly: {}", value);
                return value;
            } catch (NumberFormatException e) {
                int parsed = parseFirstInt(input);

                if (parsed != -1) {
                    System.out.println("Ввод исправлен: " + parsed);
                    LOGGER.debug("Double extracted from input '{}': {}", input, parsed);
                    return parsed;
                }

                LOGGER.warn("No digits found in input: '{}'. Attempt {}/{}", input, attempt, MAX_ATTEMPTS);
                System.out.println("Ошибка: введите число. Попытка " + attempt + " из " + MAX_ATTEMPTS + ".");
            }
        }

        LOGGER.error("All {} attempts exhausted for double input.", MAX_ATTEMPTS);
        throw new RuntimeException("Превышено количество попыток ввода числа.");
    }

    /**
     * <p>Считывает дату с консоли в формате {@code dd.MM.yyyy}.</p>
     *
     * @param scanner объект {@link Scanner} для чтения
     * @param message сообщение пользователю перед вводом
     * @return объект {@link Date}
     * @throws RuntimeException если все попытки ввода исчерпаны
     */
    public static Date readDate(Scanner scanner, String message) {
        LOGGER.debug("Reading date. Message: '{}'", message);

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print(message);
            try {
                Date date = DATE_FORMAT.parse(scanner.nextLine().trim());
                LOGGER.debug("Date read: {}", DATE_FORMAT.format(date));
                return date;
            } catch (ParseException e) {
                LOGGER.warn("Invalid date. Attempt {}/{}", attempt, MAX_ATTEMPTS);
                System.out.println("Ошибка: формат даты dd.MM.yyyy. Попытка " + attempt + " из " + MAX_ATTEMPTS + ".");
            }
        }

        LOGGER.error("All {} attempts exhausted for date input.", MAX_ATTEMPTS);
        throw new RuntimeException("Превышено количество попыток ввода даты.");
    }

    /**
     * <p>Считывает строку с консоли.</p>
     *
     * @param scanner объект {@link Scanner}
     * @param message сообщение пользователю
     * @return введённая строка
     */
    public static String readString(Scanner scanner, String message) {
        System.out.print(message);
        String value = scanner.nextLine().trim();
        LOGGER.debug("String read: '{}'", value);
        return value;
    }

    /**
     * <p>Извлекает первое целое число из произвольной строки.</p>
     *
     * <p>Примеры:</p>
     * <pre>
     *   parseFirstInt("вап4явап") → 4
     *   parseFirstInt("1авы")    → 1
     *   parseFirstInt("нет")     → -1
     * </pre>
     *
     * @param input входная строка
     * @return первое найденное число или {@code -1}
     */
    public static int parseFirstInt(String input) {
        LOGGER.debug("Parsing first integer from: '{}'", input);

        StringBuilder digits = new StringBuilder();
        boolean started = false;

        for (char ch : input.toCharArray()) {
            if (Character.isDigit(ch)) {
                digits.append(ch);
                started = true;
            } else if (started) {
                break;
            }
        }

        if (digits.length() == 0) {
            LOGGER.warn("No digits found in: '{}'", input);
            return -1;
        }

        int result = Integer.parseInt(digits.toString());
        LOGGER.debug("Parsed: {}", result);
        return result;
    }

    /**
     * Возвращает формат даты.
     *
     * @return объект {@link SimpleDateFormat}
     */
    public static SimpleDateFormat getDateFormat() {
        return DATE_FORMAT;
    }
}
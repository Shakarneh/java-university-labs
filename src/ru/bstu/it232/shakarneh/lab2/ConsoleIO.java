package ru.bstu.it232.shakarneh.lab2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Scanner;

/**
 * <p>Утилитный класс для ввода данных с консоли (стандартный поток ввода).</p>
 *
 * <p>Предоставляет статические методы для безопасного считывания данных
 * различных типов с клавиатуры. При некорректном вводе пользователю
 * выводится сообщение об ошибке и предлагается повторить ввод.
 * Все операции ввода фиксируются в журнале логирования.</p>
 *
 * <p>Класс является утилитным — создание его экземпляров не предусмотрено.
 * Использует единственный статический экземпляр {@link Scanner},
 * который необходимо закрыть по завершении работы программы
 * с помощью метода {@link #close()}.</p>
 *
 * @author Shakarneh
 * @version 1.0
 * @see FileIO
 */
public class ConsoleIO {

    private static final Logger LOGGER = LogManager.getLogger(ConsoleIO.class);
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * Закрытый конструктор утилитного класса.
     * Предотвращает создание экземпляров данного класса извне.
     */
    private ConsoleIO() {
    }

    /**
     * <p>Считывает целое число с консоли с предварительным выводом сообщения.</p>
     *
     * <p>Метод запрашивает ввод до тех пор, пока пользователь не введёт
     * корректное целое число. При вводе некорректного значения
     * выводится сообщение об ошибке, и ввод запрашивается повторно.
     * Считанное значение фиксируется в журнале логирования на уровне DEBUG.</p>
     *
     * @param message текстовое сообщение, выводимое пользователю перед вводом;
     *                не должно быть {@code null}
     * @return целое число, введённое пользователем с клавиатуры
     */
    public static int readInt(String message) {
        while (true) {
            System.out.println(message);

            try {
                int value = Integer.parseInt(SCANNER.nextLine().trim());
                LOGGER.debug("Integer value read from console: {}", value);
                return value;
            } catch (NumberFormatException e) {
                LOGGER.warn("Invalid integer input from console.");
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }

    /**
     * <p>Считывает вещественное число типа {@code double} с консоли
     * с предварительным выводом сообщения.</p>
     *
     * <p>Метод запрашивает ввод до тех пор, пока пользователь не введёт
     * корректное вещественное число. В качестве разделителя целой
     * и дробной части принимается точка или запятая в зависимости
     * от настроек локали JVM. При некорректном вводе выводится сообщение
     * об ошибке, и ввод запрашивается повторно.</p>
     *
     * @param message текстовое сообщение, выводимое пользователю перед вводом;
     *                не должно быть {@code null}
     * @return вещественное число типа {@code double},
     *         введённое пользователем с клавиатуры
     */
    public static double readDouble(String message) {
        while (true) {
            System.out.println(message);

            try {
                double value = Double.parseDouble(SCANNER.nextLine().trim());
                LOGGER.debug("Double value read from console: {}", value);
                return value;
            } catch (NumberFormatException e) {
                LOGGER.warn("Invalid double input from console.");
                System.out.println("Ошибка: введите число.");
            }
        }
    }

    /**
     * <p>Считывает массив целых чисел с консоли поэлементно.</p>
     *
     * <p>Для каждого элемента массива пользователю выводится
     * нумерованное приглашение к вводу. Каждый элемент считывается
     * с помощью метода {@link #readInt(String)}, который обеспечивает
     * защиту от некорректного ввода.</p>
     *
     * @param size количество элементов массива; должно быть больше нуля
     * @return массив целых чисел размером {@code size},
     *         заполненный значениями, введёнными с клавиатуры
     */
    public static int[] readIntArray(int size) {
        LOGGER.debug("Starting reading integer array from console. Size: {}", size);

        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = readInt("Введите элемент " + (i + 1) + ":");
        }

        LOGGER.debug("Integer array successfully read from console.");
        return array;
    }

    /**
     * <p>Закрывает внутренний {@link Scanner}, связанный со стандартным
     * потоком ввода {@link System#in}.</p>
     *
     * <p>Должен вызываться по завершении работы программы для корректного
     * освобождения системных ресурсов. После вызова данного метода
     * дальнейшее использование методов ввода данного класса невозможно.</p>
     */
    public static void close() {
        LOGGER.info("Closing console scanner.");
        SCANNER.close();
    }
}

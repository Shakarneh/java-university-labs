package ru.bstu.it232.shakarneh.lab2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * <p>Класс, реализующий решение задачи 1 — условные выражения (вариант 1).</p>
 *
 * <p><b>Условие задачи:</b> Даны действительные числа a, b, c.
 * Удвоить эти числа, если a &gt; b &gt; c, и заменить их
 * абсолютными значениями, если это условие не выполняется.</p>
 *
 * <p>Класс поддерживает два режима ввода исходных данных:</p>
 * <ul>
 *   <li>С консоли — через метод {@link #runConsole()}.</li>
 *   <li>Из файла — через метод {@link #runFile()}.</li>
 * </ul>
 *
 * <p>Класс является утилитным — создание его экземпляров не предусмотрено.</p>
 *
 * @author Shakarneh
 * @version 1.0
 * @see ConsoleIO
 * @see FileIO
 */
public class Task1 {

    private static final Logger LOGGER = LogManager.getLogger(Task1.class);

    /**
     * Закрытый конструктор утилитного класса.
     * Предотвращает создание экземпляров данного класса извне.
     */
    private Task1() {
    }

    /**
     * <p>Запускает выполнение задачи 1 с вводом данных с консоли.</p>
     *
     * <p>Последовательно запрашивает у пользователя три вещественных числа
     * a, b и c, передаёт их в метод {@link #solve(double, double, double)}
     * для обработки и выводит результат через {@link #printResult(double[])}.</p>
     */
    public static void runConsole() {
        LOGGER.info("Task 1 started with console input.");

        double a = ConsoleIO.readDouble("Введите a:");
        double b = ConsoleIO.readDouble("Введите b:");
        double c = ConsoleIO.readDouble("Введите c:");

        LOGGER.debug("Task 1 input values from console: a = {}, b = {}, c = {}", a, b, c);

        double[] result = solve(a, b, c);
        printResult(result);

        LOGGER.info("Task 1 finished successfully with console input.");
    }

    /**
     * <p>Запускает выполнение задачи 1 с вводом данных из файла.</p>
     *
     * <p>Последовательно считывает три вещественных числа a, b и c
     * из ранее открытого файла через {@link FileIO},
     * передаёт их в метод {@link #solve(double, double, double)}
     * для обработки и выводит результат через {@link #printResult(double[])}.</p>
     */
    public static void runFile() {
        LOGGER.info("Task 1 started with file input.");

        double a = FileIO.readDouble();
        double b = FileIO.readDouble();
        double c = FileIO.readDouble();

        LOGGER.debug("Task 1 input values from file: a = {}, b = {}, c = {}", a, b, c);

        double[] result = solve(a, b, c);
        printResult(result);

        LOGGER.info("Task 1 finished successfully with file input.");
    }

    /**
     * <p>Выполняет основную логику задачи 1 над тремя вещественными числами.</p>
     *
     * <p>Алгоритм работы:</p>
     * <ul>
     *   <li>Если выполняется условие {@code a > b > c}, все три числа удваиваются.</li>
     *   <li>Если условие не выполняется, каждое число заменяется
     *       своим абсолютным значением (модулем).</li>
     * </ul>
     *
     * <p>Исходные значения параметров не изменяются — возвращается
     * новый массив с результатами.</p>
     *
     * @param a первое вещественное число
     * @param b второе вещественное число
     * @param c третье вещественное число
     * @return массив из трёх элементов {@code [a, b, c]} после применения
     *         соответствующего условия задачи
     */
    public static double[] solve(double a, double b, double c) {
        LOGGER.debug("Solving Task 1 with values: a = {}, b = {}, c = {}", a, b, c);

        if (a > b && b > c) {
            LOGGER.debug("Condition a > b > c is true. Multiplying all values by 2.");
            a = a * 2;
            b = b * 2;
            c = c * 2;
        } else {
            LOGGER.debug("Condition a > b > c is false. Replacing values with absolute values.");
            a = Math.abs(a);
            b = Math.abs(b);
            c = Math.abs(c);
        }

        LOGGER.debug("Task 1 result values: a = {}, b = {}, c = {}", a, b, c);
        return new double[]{a, b, c};
    }

    /**
     * <p>Выводит на экран результат выполнения задачи 1.</p>
     *
     * <p>Ожидается массив из трёх элементов, представляющих
     * итоговые значения переменных a, b и c после обработки.</p>
     *
     * @param result массив из трёх вещественных чисел, где:
     *               {@code result[0]} — итоговое значение a,
     *               {@code result[1]} — итоговое значение b,
     *               {@code result[2]} — итоговое значение c
     */
    public static void printResult(double[] result) {
        LOGGER.debug("Printing Task 1 result.");

        System.out.println("Результат:");
        System.out.println("a = " + result[0]);
        System.out.println("b = " + result[1]);
        System.out.println("c = " + result[2]);
    }
}

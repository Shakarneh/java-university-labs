package ru.bstu.it232.shakarneh.lab2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * <p>Класс, реализующий решение задачи 4 — работа с массивами (вариант 1).</p>
 *
 * <p><b>Условие задачи:</b> В массив A[N] занесены натуральные числа.
 * Найти сумму тех элементов, которые кратны заданному числу K.</p>
 *
 * <p>Элемент массива считается кратным K, если остаток от деления
 * этого элемента на K равен нулю ({@code element % K == 0}).
 * Значение K равное нулю игнорируется во избежание деления на ноль.</p>
 *
 * <p>Класс поддерживает два режима ввода исходных данных:</p>
 * <ul>
 *   <li>С консоли — через метод {@link #runConsole()}:
 *       пользователь вводит размер массива, его элементы и значение K.</li>
 *   <li>Из файла — через метод {@link #runFile()}:
 *       данные считываются из ранее открытого файла в том же порядке.</li>
 * </ul>
 *
 * <p>Класс является утилитным — создание его экземпляров не предусмотрено.</p>
 *
 * @author Shakarneh
 * @version 1.0
 * @see ConsoleIO
 * @see FileIO
 */
public class Task4 {

    private static final Logger LOGGER = LogManager.getLogger(Task4.class);

    /**
     * Закрытый конструктор утилитного класса.
     * Предотвращает создание экземпляров данного класса извне.
     */
    private Task4() {
    }

    /**
     * <p>Запускает выполнение задачи 4 с вводом данных с консоли.</p>
     *
     * <p>Последовательно запрашивает у пользователя:</p>
     * <ol>
     *   <li>Размер массива N.</li>
     *   <li>N элементов массива поэлементно.</li>
     *   <li>Значение делителя K.</li>
     * </ol>
     * <p>После ввода данных вызывает {@link #solve(int[], int)}
     * и выводит результат через {@link #printResult(int, int)}.</p>
     */
    public static void runConsole() {
        LOGGER.info("Task 4 started with console input.");

        int n = ConsoleIO.readInt("Введите размер массива:");
        int[] arr = ConsoleIO.readIntArray(n);
        int k = ConsoleIO.readInt("Введите K:");

        LOGGER.debug("Task 4 input from console: n = {}, k = {}", n, k);

        int sum = solve(arr, k);
        printResult(sum, k);

        LOGGER.info("Task 4 finished with console input.");
    }

    /**
     * <p>Запускает выполнение задачи 4 с вводом данных из файла.</p>
     *
     * <p>Последовательно считывает из ранее открытого файла через {@link FileIO}:</p>
     * <ol>
     *   <li>Размер массива N.</li>
     *   <li>N элементов массива.</li>
     *   <li>Значение делителя K.</li>
     * </ol>
     * <p>После считывания данных вызывает {@link #solve(int[], int)}
     * и выводит результат через {@link #printResult(int, int)}.</p>
     */
    public static void runFile() {
        LOGGER.info("Task 4 started with file input.");

        int n = FileIO.readInt();
        int[] arr = FileIO.readIntArray(n);
        int k = FileIO.readInt();

        LOGGER.debug("Task 4 input from file: n = {}, k = {}", n, k);

        int sum = solve(arr, k);
        printResult(sum, k);

        LOGGER.info("Task 4 finished with file input.");
    }

    /**
     * <p>Вычисляет сумму элементов массива, кратных заданному числу K.</p>
     *
     * <p>Перебирает все элементы массива и прибавляет к сумме те,
     * которые делятся на K без остатка. Если K равно нулю,
     * ни один элемент не учитывается во избежание деления на ноль.</p>
     *
     * @param arr массив натуральных чисел; не должен быть {@code null}
     * @param k   делитель для проверки кратности; при значении {@code 0}
     *            метод возвращает {@code 0}
     * @return сумма всех элементов массива {@code arr},
     *         кратных числу {@code k}; если таких элементов нет — {@code 0}
     */
    public static int solve(int[] arr, int k) {
        LOGGER.debug("Solving Task 4. Array length: {}, k: {}", arr.length, k);

        int sum = 0;

        for (int value : arr) {
            if (k != 0 && value % k == 0) {
                sum += value;
                LOGGER.debug("Adding value {} to sum. Current sum: {}", value, sum);
            }
        }

        LOGGER.debug("Final sum in Task 4: {}", sum);
        return sum;
    }

    /**
     * <p>Выводит на экран результат выполнения задачи 4.</p>
     *
     * <p>Отображает итоговую сумму элементов массива, кратных числу K,
     * с пояснительным текстом. Вызов метода фиксируется в журнале
     * на уровне DEBUG.</p>
     *
     * @param sum итоговая сумма элементов, кратных {@code k}
     * @param k   делитель, использованный при вычислении суммы
     */
    public static void printResult(int sum, int k) {
        LOGGER.debug("Printing Task 4 result.");
        System.out.println("Сумма элементов кратных " + k + " = " + sum);
    }
}

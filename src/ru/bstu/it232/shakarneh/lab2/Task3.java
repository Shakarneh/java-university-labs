package ru.bstu.it232.shakarneh.lab2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * <p>Класс, реализующий решение задачи 3 — циклы (вариант 1).</p>
 *
 * <p><b>Условие задачи:</b> Составить программу для проверки утверждения:
 * «Результатами вычислений по формуле x² + x + 17 при 0 &lt; x &lt; 15
 * являются простые числа». Все результаты вывести на экран.</p>
 *
 * <p>Алгоритм реализован двумя способами в соответствии с требованиями задания:</p>
 * <ul>
 *   <li>С помощью цикла с параметром {@code for}.</li>
 *   <li>С помощью цикла с условием {@code while} (реализован внутри
 *       метода {@link #isPrime(int)}).</li>
 * </ul>
 *
 * <p>Класс не требует ввода данных от пользователя — все параметры
 * фиксированы условием задачи. Методы {@link #runConsole()} и
 * {@link #runFile()} являются эквивалентными и вызывают
 * общий метод {@link #run()}.</p>
 *
 * <p>Класс является утилитным — создание его экземпляров не предусмотрено.</p>
 *
 * @author Shakarneh
 * @version 1.0
 */
public class Task3 {

    private static final Logger LOGGER = LogManager.getLogger(Task3.class);

    /**
     * Закрытый конструктор утилитного класса.
     * Предотвращает создание экземпляров данного класса извне.
     */
    private Task3() {
    }

    /**
     * <p>Запускает выполнение задачи 3 в режиме консольного ввода.</p>
     *
     * <p>Данная задача не требует ввода данных от пользователя,
     * поэтому метод делегирует выполнение общему методу {@link #run()}.</p>
     */
    public static void runConsole() {
        LOGGER.info("Task 3 started with console input.");
        run();
        LOGGER.info("Task 3 finished with console input.");
    }

    /**
     * <p>Запускает выполнение задачи 3 в режиме файлового ввода.</p>
     *
     * <p>Данная задача не требует чтения данных из файла,
     * поэтому метод делегирует выполнение общему методу {@link #run()}.</p>
     */
    public static void runFile() {
        LOGGER.info("Task 3 started with file input.");
        run();
        LOGGER.info("Task 3 finished with file input.");
    }

    /**
     * <p>Выполняет основную логику задачи 3.</p>
     *
     * <p>Перебирает все значения x от 1 до 14 включительно.
     * Для каждого x вычисляет значение формулы x² + x + 17
     * с помощью {@link #calculate(int)} и проверяет результат
     * на простоту с помощью {@link #isPrime(int)}.
     * Результат каждой итерации выводится на экран и фиксируется
     * в журнале на уровне DEBUG.</p>
     */
    public static void run() {
        LOGGER.debug("Running Task 3 logic.");

        System.out.println("Проверка формулы x^2 + x + 17");

        for (int x = 1; x < 15; x++) {
            int result = calculate(x);
            boolean isPrime = isPrime(result);

            LOGGER.debug("x = {}, result = {}, isPrime = {}", x, result, isPrime);

            if (isPrime) {
                System.out.println("x = " + x + " -> " + result + " (простое)");
            } else {
                System.out.println("x = " + x + " -> " + result + " (не простое)");
            }
        }
    }

    /**
     * <p>Вычисляет значение математической формулы x² + x + 17.</p>
     *
     * <p>Используется для вычисления значений, которые затем проверяются
     * на простоту в методе {@link #isPrime(int)}.</p>
     *
     * @param x аргумент формулы; в данной задаче принимает значения от 1 до 14
     * @return результат вычисления выражения {@code x * x + x + 17}
     */
    public static int calculate(int x) {
        int value = x * x + x + 17;
        LOGGER.debug("Calculated value for x = {}: {}", x, value);
        return value;
    }

    /**
     * <p>Проверяет, является ли заданное натуральное число простым.</p>
     *
     * <p>Простым считается число, большее 1, которое делится
     * без остатка только на 1 и на самого себя.</p>
     *
     * <p>Алгоритм проверки: перебор возможных делителей от 2 до √n
     * с помощью цикла {@code while}. Если хотя бы один делитель найден,
     * число не является простым.</p>
     *
     * @param n проверяемое число; при значении меньше 2 возвращает {@code false}
     * @return {@code true}, если число {@code n} является простым;
     *         {@code false} в противном случае
     */
    public static boolean isPrime(int n) {
        if (n < 2) {
            LOGGER.debug("Value {} is not prime (less than 2).", n);
            return false;
        }

        int i = 2;
        while (i <= Math.sqrt(n)) {
            if (n % i == 0) {
                LOGGER.debug("Value {} is not prime. Divisible by {}", n, i);
                return false;
            }
            i++;
        }

        return true;
    }
}

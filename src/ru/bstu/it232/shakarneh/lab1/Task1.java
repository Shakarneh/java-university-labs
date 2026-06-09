package ru.bstu.it232.shakarneh.lab1;
/**
 * <p>Класс, реализующий решение задачи 1 — условные выражения (вариант 1).</p>
 *
 * <p><b>Условие задачи:</b> Даны действительные числа a, b, c.
 * Удвоить эти числа, если a &gt; b &gt; c, и заменить их абсолютными
 * значениями, если это условие не выполняется.</p>
 *
 * <p>Класс является утилитным — создание его экземпляров не предусмотрено.</p>
 *
 * @author Shakarneh
 * @version 1.0
 * @see ConsoleIO
 * @see FileIO
 */
public class Task1 {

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
     * a, b и c, затем вызывает {@link #solve(double, double, double)}
     * и выводит результат.</p>
     */
    public static void runConsole() {
        double a = ConsoleIO.readDouble("Введите a:");
        double b = ConsoleIO.readDouble("Введите b:");
        double c = ConsoleIO.readDouble("Введите c:");

        double[] result = solve(a, b, c);
        printResult(result);
    }

    /**
     * <p>Запускает выполнение задачи 1 с вводом данных из файла.</p>
     *
     * <p>Последовательно считывает три вещественных числа a, b и c
     * из открытого файла, затем вызывает {@link #solve(double, double, double)}
     * и выводит результат.</p>
     */
    public static void runFile() {
        double a = FileIO.readDouble();
        double b = FileIO.readDouble();
        double c = FileIO.readDouble();

        double[] result = solve(a, b, c);
        printResult(result);
    }

    /**
     * <p>Выполняет основную логику задачи 1.</p>
     *
     * <p>Алгоритм работы:</p>
     * <ul>
     *   <li>Если {@code a > b > c} — все три числа удваиваются.</li>
     *   <li>Иначе — каждое число заменяется своим абсолютным значением.</li>
     * </ul>
     *
     * @param a первое вещественное число
     * @param b второе вещественное число
     * @param c третье вещественное число
     * @return массив из трёх элементов с результатами
     */
    public static double[] solve(double a, double b, double c) {
        if (a > b && b > c) {
            a = a * 2;
            b = b * 2;
            c = c * 2;
        } else {
            a = Math.abs(a);
            b = Math.abs(b);
            c = Math.abs(c);
        }

        return new double[]{a, b, c};
    }

    /**
     * <p>Выводит на экран результат выполнения задачи 1.</p>
     *
     * @param result массив из трёх вещественных чисел:
     *               {@code result[0]} — a,
     *               {@code result[1]} — b,
     *               {@code result[2]} — c
     */
    public static void printResult(double[] result) {
        System.out.println("Результат:");
        System.out.println("a = " + result[0]);
        System.out.println("b = " + result[1]);
        System.out.println("c = " + result[2]);
    }
}

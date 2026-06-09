package ru.bstu.it232.shakarneh.lab2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * <p>Класс, реализующий решение задачи 2 — оператор выбора (вариант 1).</p>
 *
 * <p><b>Условие задачи:</b> Написать программу, которая по номеру дня недели
 * (целому числу от 1 до 7) выдаёт количество учебных пар в группе.</p>
 *
 * <p>Соответствие дней недели и количества пар:</p>
 * <ul>
 *   <li>1 (Понедельник) — 4 пары</li>
 *   <li>2 (Вторник) — 4 пары</li>
 *   <li>3 (Среда) — 2 пары</li>
 *   <li>4 (Четверг) — 0 пар</li>
 *   <li>5 (Пятница) — 4 пары</li>
 *   <li>6 (Суббота) — 2 пары</li>
 *   <li>7 (Воскресенье) — 0 пар</li>
 * </ul>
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
public class Task2 {

    private static final Logger LOGGER = LogManager.getLogger(Task2.class);

    /**
     * Закрытый конструктор утилитного класса.
     * Предотвращает создание экземпляров данного класса извне.
     */
    private Task2() {
    }

    /**
     * <p>Запускает выполнение задачи 2 с вводом данных с консоли.</p>
     *
     * <p>Запрашивает у пользователя номер дня недели (от 1 до 7),
     * передаёт его в метод {@link #solve(int)} и выводит результат.</p>
     */
    public static void runConsole() {
        LOGGER.info("Task 2 started with console input.");

        int day = ConsoleIO.readInt("Введите номер дня недели:");
        LOGGER.debug("Task 2 input value from console: day = {}", day);

        String result = solve(day);
        printResult(result);

        LOGGER.info("Task 2 finished with console input.");
    }

    /**
     * <p>Запускает выполнение задачи 2 с вводом данных из файла.</p>
     *
     * <p>Считывает номер дня недели из ранее открытого файла через {@link FileIO},
     * передаёт его в метод {@link #solve(int)} и выводит результат.</p>
     */
    public static void runFile() {
        LOGGER.info("Task 2 started with file input.");

        int day = FileIO.readInt();
        LOGGER.debug("Task 2 input value from file: day = {}", day);

        String result = solve(day);
        printResult(result);

        LOGGER.info("Task 2 finished with file input.");
    }

    /**
     * <p>Определяет количество учебных пар по номеру дня недели.</p>
     *
     * <p>Использует оператор {@code switch} для сопоставления
     * номера дня недели с соответствующим расписанием.
     * При вводе значения вне диапазона от 1 до 7 возвращает
     * строку с сообщением об ошибке и фиксирует предупреждение в журнале.</p>
     *
     * @param day номер дня недели от 1 (Понедельник) до 7 (Воскресенье);
     *            при значении вне данного диапазона возвращается сообщение об ошибке
     * @return строка с названием дня недели и количеством пар,
     *         либо сообщение об ошибке при недопустимом значении
     */
    public static String solve(int day) {
        LOGGER.debug("Solving Task 2 for day: {}", day);

        switch (day) {
            case 1:
                return "Понедельник: 4 пары";
            case 2:
                return "Вторник: 4 пары";
            case 3:
                return "Среда: 2 пары";
            case 4:
                return "Четверг: 0 пар";
            case 5:
                return "Пятница: 4 пары";
            case 6:
                return "Суббота: 2 пары";
            case 7:
                return "Воскресенье: 0 пар";
            default:
                LOGGER.warn("Invalid day value in Task 2: {}", day);
                return "Ошибка: номер дня недели должен быть от 1 до 7";
        }
    }

    /**
     * <p>Выводит на экран результат выполнения задачи 2.</p>
     *
     * <p>Выводит строку с результатом, возвращённую методом {@link #solve(int)}.
     * Вызов метода фиксируется в журнале на уровне DEBUG.</p>
     *
     * @param result строка с результатом — название дня и количество пар,
     *               либо сообщение об ошибке при недопустимом вводе
     */
    public static void printResult(String result) {
        LOGGER.debug("Printing Task 2 result.");
        System.out.println(result);
    }
}

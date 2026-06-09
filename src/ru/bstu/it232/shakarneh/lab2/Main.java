package ru.bstu.it232.shakarneh.lab2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * <p>Главный класс программы лабораторной работы №1.</p>
 *
 * <p>Содержит точку входа в приложение и управляет основным циклом работы:
 * отображением меню, выбором задачи, выбором источника ввода данных
 * (консоль или файл) и запуском соответствующей задачи.</p>
 *
 * <p>Программа поддерживает четыре задачи:</p>
 * <ul>
 *   <li>Задача 1 — условные выражения (вариант 1).</li>
 *   <li>Задача 2 — оператор выбора (вариант 1).</li>
 *   <li>Задача 3 — циклы и проверка простых чисел (вариант 1).</li>
 *   <li>Задача 4 — работа с массивами (вариант 1).</li>
 * </ul>
 *
 * <p>Для каждой задачи поддерживается два режима ввода:</p>
 * <ul>
 *   <li>Ввод с консоли — данные вводятся пользователем вручную.</li>
 *   <li>Ввод из файла — данные считываются из файла {@code input.txt}.</li>
 * </ul>
 *
 * @author Shakarneh
 * @version 1.0
 * @see Task1
 * @see Task2
 * @see Task3
 * @see Task4
 * @see ConsoleIO
 * @see FileIO
 */
public class Main {

    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    /**
     * <p>Точка входа в программу.</p>
     *
     * <p>Инициализирует и запускает основной цикл приложения.
     * В случае возникновения необработанного исключения фиксирует
     * ошибку в журнале и выводит сообщение пользователю.
     * Гарантирует закрытие консольного сканера в блоке {@code finally}.</p>
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        LOGGER.info("Application started.");

        try {
            runApplication();
        } catch (Exception e) {
            LOGGER.error("Unhandled error in main application loop.", e);
            System.out.println("Произошла ошибка при выполнении программы.");
        } finally {

            LOGGER.info("Application finished.");
        }
    }

    /**
     * <p>Запускает основной цикл приложения.</p>
     *
     * <p>В цикле выполняются следующие шаги:</p>
     * <ol>
     *   <li>Вывод главного меню.</li>
     *   <li>Считывание номера задачи от пользователя.</li>
     *   <li>При вводе 0 — завершение работы программы.</li>
     *   <li>Считывание типа ввода (консоль или файл).</li>
     *   <li>Открытие файла при необходимости.</li>
     *   <li>Выполнение выбранной задачи.</li>
     *   <li>Закрытие файла после выполнения задачи.</li>
     * </ol>
     *
     * <p>Все ошибки при выполнении задач перехватываются и фиксируются
     * в журнале без завершения основного цикла программы.</p>
     */
    private static void runApplication() {
        boolean isRunning = true;

        while (isRunning) {
            printMenu();

            int taskNumber = ConsoleIO.readInt("Введите номер задания:");
            LOGGER.info("User selected task number: {}", taskNumber);

            if (taskNumber == 0) {
                System.out.println("Выход из программы.");
                LOGGER.info("User exited the program.");
                isRunning = false;
                continue;
            }

            int inputType = ConsoleIO.readInt("Выберите тип ввода: 1 — консоль, 2 — файл:");
            LOGGER.info("User selected input type: {}", inputType);

            boolean isFileInput = inputType == 2;

            try {
                if (isFileInput) {
                    LOGGER.debug("Opening input file: input.txt");
                    FileIO.openFile("input.txt");
                }

                executeTask(taskNumber, inputType);
            } catch (Exception e) {
                LOGGER.error("Error while executing task {} with input type {}.", taskNumber, inputType, e);
                System.out.println("Ошибка при выполнении задания.");
            } finally {
                if (isFileInput) {
                    try {
                        FileIO.closeFile();
                        LOGGER.debug("Input file closed successfully.");
                    } catch (Exception e) {
                        LOGGER.error("Error while closing input file.", e);
                    }
                }
            }
        }
    }

    /**
     * <p>Выводит главное меню программы на экран.</p>
     *
     * <p>Отображает список доступных задач с их номерами,
     * а также пункт для выхода из программы (0).
     * Вызов метода фиксируется в журнале на уровне DEBUG.</p>
     */
    private static void printMenu() {
        LOGGER.debug("Displaying main menu.");

        System.out.println("\nВыберите задание:");
        System.out.println("1 — Задача 1");
        System.out.println("2 — Задача 2");
        System.out.println("3 — Задача 3");
        System.out.println("4 — Задача 4");
        System.out.println("0 — Выход");
    }

    /**
     * <p>Выполняет задачу, выбранную пользователем, с указанным типом ввода.</p>
     *
     * <p>На основании номера задачи вызывает метод {@code runConsole()}
     * или {@code runFile()} соответствующего класса задачи.
     * При некорректном номере задачи или типе ввода выводит
     * соответствующее предупреждение.</p>
     *
     * @param taskNumber номер задачи (от 1 до 4);
     *                   при недопустимом значении выводится предупреждение
     * @param inputType  тип ввода данных:
     *                   {@code 1} — ввод с консоли,
     *                   {@code 2} — ввод из файла
     */
    private static void executeTask(int taskNumber, int inputType) {
        switch (taskNumber) {
            case 1:
                LOGGER.info("Starting Task 1.");
                if (inputType == 1) {
                    Task1.runConsole();
                } else if (inputType == 2) {
                    Task1.runFile();
                } else {
                    printInvalidInputType();
                }
                break;

            case 2:
                LOGGER.info("Starting Task 2.");
                if (inputType == 1) {
                    Task2.runConsole();
                } else if (inputType == 2) {
                    Task2.runFile();
                } else {
                    printInvalidInputType();
                }
                break;

            case 3:
                LOGGER.info("Starting Task 3.");
                if (inputType == 1) {
                    Task3.runConsole();
                } else if (inputType == 2) {
                    Task3.runFile();
                } else {
                    printInvalidInputType();
                }
                break;

            case 4:
                LOGGER.info("Starting Task 4.");
                if (inputType == 1) {
                    Task4.runConsole();
                } else if (inputType == 2) {
                    Task4.runFile();
                } else {
                    printInvalidInputType();
                }
                break;

            default:
                LOGGER.warn("Invalid task number selected: {}", taskNumber);
                System.out.println("Неверный номер задания.");
                break;
        }
    }

    /**
     * <p>Выводит сообщение о недопустимом типе ввода.</p>
     *
     * <p>Вызывается при выборе пользователем значения типа ввода,
     * отличного от {@code 1} (консоль) и {@code 2} (файл).
     * Событие фиксируется в журнале на уровне WARN.</p>
     */
    private static void printInvalidInputType() {
        LOGGER.warn("Invalid input type selected.");
        System.out.println("Неверный тип ввода.");
    }
}

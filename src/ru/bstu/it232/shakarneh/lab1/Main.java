package ru.bstu.it232.shakarneh.lab1;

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

    /**
     * <p>Точка входа в программу.</p>
     *
     * <p>Запускает основной цикл приложения и гарантирует закрытие
     * консольного сканера по завершении работы.</p>
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        try {
            runApplication();
        } catch (Exception e) {
            System.out.println("Произошла ошибка: " + e.getMessage());
        } finally {

        }
    }

    /**
     * <p>Запускает основной цикл приложения.</p>
     *
     * <p>В цикле выполняются следующие шаги:</p>
     * <ol>
     *   <li>Вывод главного меню.</li>
     *   <li>Считывание номера задачи.</li>
     *   <li>При вводе 0 — завершение работы программы.</li>
     *   <li>Считывание типа ввода (консоль или файл).</li>
     *   <li>Выполнение выбранной задачи.</li>
     * </ol>
     */
    private static void runApplication() {
        boolean isRunning = true;

        while (isRunning) {
            printMenu();

            int taskNumber = ConsoleIO.readInt("Введите номер задания:");

            if (taskNumber == 0) {
                System.out.println("Выход из программы.");
                isRunning = false;
                continue;
            }

            int inputType = ConsoleIO.readInt("Выберите тип ввода: 1 — консоль, 2 — файл:");
            boolean isFileInput = inputType == 2;

            try {
                if (isFileInput) {
                    FileIO.openFile("input.txt");
                }

                executeTask(taskNumber, inputType);

            } catch (Exception e) {
                System.out.println("Ошибка при выполнении задания: " + e.getMessage());
            } finally {
                if (isFileInput) {
                    FileIO.closeFile();
                }
            }
        }
    }

    /**
     * <p>Выводит главное меню программы на экран.</p>
     */
    private static void printMenu() {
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
     * @param taskNumber номер задачи (от 1 до 4)
     * @param inputType  тип ввода: {@code 1} — консоль, {@code 2} — файл
     */
    private static void executeTask(int taskNumber, int inputType) {
        switch (taskNumber) {
            case 1:
                if (inputType == 1) {
                    Task1.runConsole();
                } else if (inputType == 2) {
                    Task1.runFile();
                } else {
                    System.out.println("Неверный тип ввода.");
                }
                break;

            case 2:
                if (inputType == 1) {
                    Task2.runConsole();
                } else if (inputType == 2) {
                    Task2.runFile();
                } else {
                    System.out.println("Неверный тип ввода.");
                }
                break;

            case 3:
                if (inputType == 1) {
                    Task3.runConsole();
                } else if (inputType == 2) {
                    Task3.runFile();
                } else {
                    System.out.println("Неверный тип ввода.");
                }
                break;

            case 4:
                if (inputType == 1) {
                    Task4.runConsole();
                } else if (inputType == 2) {
                    Task4.runFile();
                } else {
                    System.out.println("Неверный тип ввода.");
                }
                break;

            default:
                System.out.println("Неверный номер задания.");
                break;
        }
    }
}

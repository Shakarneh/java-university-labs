package ru.bstu.it232.shakarneh;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.bstu.it232.shakarneh.lab3.util.NumberParser;

import java.util.Scanner;

/**
 * <p>Главный класс запуска всех лабораторных работ.</p>
 *
 * <p>Находится на уровне выше пакетов lab1–lab5.
 * Отображает главное меню выбора лабораторной работы
 * и запускает соответствующую программу в цикле.</p>
 *
 * @author Shakarneh
 * @version 1.0
 */
public class AppLauncher {

    private static final Logger LOGGER = LogManager.getLogger(AppLauncher.class);
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * <p>Точка входа в приложение.</p>
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        LOGGER.info("AppLauncher started.");

        try {
            runLauncher();
        } catch (Exception e) {
            LOGGER.error("Unhandled error in AppLauncher.", e);
            System.out.println("Произошла ошибка: " + e.getMessage());
        } finally {
            SCANNER.close();
            LOGGER.info("AppLauncher finished.");
        }
    }

    /**
     * <p>Запускает основной цикл выбора лабораторных работ.</p>
     *
     * <p>Цикл продолжается до тех пор, пока пользователь
     * не введёт 0 для выхода. Поддерживается интеллектуальный
     * парсинг ввода: если пользователь вводит {@code "1авы"},
     * распознаётся число {@code 1} с уведомлением.</p>
     */
    private static void runLauncher() {
        int attempts = 0;
        int maxAttempts = 3;

        while (attempts < maxAttempts) {
            printMenu();
            String input = SCANNER.nextLine().trim();
            int choice = NumberParser.parseFirstInt(input);

            if (choice != -1 && !input.equals(String.valueOf(choice))) {
                System.out.println("Ввод исправлен: " + choice);
            }

            if (choice == 0) {
                System.out.println("Выход из программы.");
                LOGGER.info("User exited AppLauncher.");
                return;
            }

            boolean launched = launchLab(choice);

            if (launched) {
                attempts = 0;
            } else {
                attempts++;
                System.out.println("Неверный выбор. Попытка " + attempts + " из " + maxAttempts + ".");
            }
        }

        System.out.println("Превышено количество попыток. Завершение работы.");
    }

    /**
     * <p>Выводит главное меню выбора лабораторной работы.</p>
     */
    private static void printMenu() {
        System.out.println("\n=============================");
        System.out.println("  Выберите лабораторную работу");
        System.out.println("=============================");
        System.out.println("1 — Лабораторная работа №1");
        System.out.println("2 — Лабораторная работа №2");
        System.out.println("3 — Лабораторная работа №3");
        System.out.println("4 — Лабораторная работа №4");
        System.out.println("5 — Лабораторная работа №5");
        System.out.println("0 — Выход");
        System.out.print("Ваш выбор: ");
    }

    /**
     * <p>Запускает выбранную лабораторную работу.</p>
     *
     * @param labNumber номер лабораторной работы
     * @return {@code true} если лабораторная работа запущена успешно,
     *         {@code false} при неверном номере
     */
    private static boolean launchLab(int labNumber) {
        switch (labNumber) {
            case 1:
                LOGGER.info("Launching Lab1.");
                System.out.println("\n--- Лабораторная работа №1 ---");
                ru.bstu.it232.shakarneh.lab1.Main.main(new String[]{});
                return true;

            case 2:
                LOGGER.info("Launching Lab2.");
                System.out.println("\n--- Лабораторная работа №2 ---");
                ru.bstu.it232.shakarneh.lab2.Main.main(new String[]{});
                return true;

            case 3:
                LOGGER.info("Launching Lab3.");
                System.out.println("\n--- Лабораторная работа №3 ---");
                ru.bstu.it232.shakarneh.lab3.Main.main(new String[]{});
                return true;

            case 4:
                LOGGER.info("Launching Lab4.");
                System.out.println("\n--- Лабораторная работа №4 ---");
                ru.bstu.it232.shakarneh.lab4.Main.main(new String[]{});
                return true;

            case 5:
                LOGGER.info("Launching Lab5.");
                System.out.println("\n--- Лабораторная работа №5 ---");
                ru.bstu.it232.shakarneh.lab5.Main.runApplication();
                return true;

            default:
                LOGGER.warn("Invalid lab number: {}", labNumber);
                return false;
        }
    }
}
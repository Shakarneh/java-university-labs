package ru.bstu.it232.shakarneh.lab5;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.bstu.it232.shakarneh.ConsoleHandler;
import ru.bstu.it232.shakarneh.IOHandler;
import ru.bstu.it232.shakarneh.lab3.util.NumberParser;

import java.util.List;
import java.util.Scanner;

/**
 * <p>Главный класс лабораторной работы №5.</p>
 *
 * <p>Использует интерфейсы {@link DataHandler} и {@link IOHandler}
 * для работы с данными и вводом. Пользователь выбирает режим работы
 * (XML или БД), после чего используется один объект типа {@code DataHandler}.</p>
 *
 * @author Shakarneh
 * @version 2.0
 */
public class Main {

    private static final Logger LOGGER = LogManager.getLogger(Main.class);
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final IOHandler IO = new ConsoleHandler();

    /**
     * Точка входа в программу лабораторной работы №5.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        LOGGER.info("Lab5 started.");

        try {
            runApplication();
        } catch (Exception e) {
            LOGGER.error("Unhandled error.", e);
            System.out.println("Произошла ошибка: " + e.getMessage());
        } finally {

            LOGGER.info("Lab5 finished.");
        }
    }

    /**
     * <p>Запускает основной цикл приложения.</p>
     */
    public static void runApplication() {
        int attempts = 0;
        int maxAttempts = 3;

        while (attempts < maxAttempts) {
            printMainMenu();
            String input = SCANNER.nextLine().trim();
            int choice = NumberParser.parseFirstInt(input);

            if (choice != -1 && !input.equals(String.valueOf(choice))) {
                System.out.println("Ввод исправлен: " + choice);
            }

            if (choice == 0) {
                System.out.println("Выход из ЛР5.");
                return;
            }

            DataHandler handler = selectHandler(choice);

            if (handler != null) {
                attempts = 0;
                workWithHandler(handler);
            } else if (choice == 3) {
                convertXmlToDb();
                attempts = 0;
            } else if (choice == 4) {
                convertDbToXml();
                attempts = 0;
            } else {
                attempts++;
                System.out.println("Неверный выбор. Попытка " + attempts + " из " + maxAttempts + ".");
            }
        }
    }

    /**
     * Выводит главное меню программы.
     */
    private static void printMainMenu() {
        System.out.println("\n=== Лекарственные средства ===");
        System.out.println("1 — Работа с XML");
        System.out.println("2 — Работа с БД");
        System.out.println("3 — Конвертировать XML → БД");
        System.out.println("4 — Конвертировать БД → XML");
        System.out.println("0 — Выход");
        System.out.print("Ваш выбор: ");
    }

    /**
     * Возвращает обработчик данных по выбору пользователя.
     *
     * @param choice выбор пользователя
     * @return объект {@link DataHandler} или {@code null}
     */
    private static DataHandler selectHandler(int choice) {
        switch (choice) {
            case 1: return new XmlHandler();
            case 2: return new DatabaseHandler();
            default: return null;
        }
    }

    /**
     * <p>Запускает работу с выбранным хранилищем через {@link DataHandler}.</p>
     *
     * @param handler объект хранилища данных
     */
    private static void workWithHandler(DataHandler handler) {
        String modeName = (handler instanceof XmlHandler) ? "XML" : "БД";
        int attempts = 0;
        int maxAttempts = 3;

        while (attempts < maxAttempts) {
            System.out.println("\n--- " + modeName + " ---");
            System.out.println("1 — Показать все");
            System.out.println("2 — Добавить");
            System.out.println("3 — Удалить");
            System.out.println("4 — Редактировать");
            System.out.println("5 — Поиск");
            System.out.println("6 — Показать по ID");
            System.out.println("0 — Назад");
            System.out.print("Ваш выбор: ");

            String input = SCANNER.nextLine().trim();
            int choice = NumberParser.parseFirstInt(input);

            if (choice != -1 && !input.equals(String.valueOf(choice))) {
                System.out.println("Ввод исправлен: " + choice);
            }

            switch (choice) {
                case 1:
                    printList(handler.show());
                    attempts = 0;
                    break;
                case 2:
                    handler.create(readMedicine());
                    attempts = 0;
                    break;
                case 3:
                    System.out.print("Введите ID для удаления: ");
                    handler.delete(NumberParser.parseFirstInt(SCANNER.nextLine().trim()));
                    attempts = 0;
                    break;
                case 4:
                    System.out.print("Введите ID для редактирования: ");
                    int id = NumberParser.parseFirstInt(SCANNER.nextLine().trim());
                    Medicine m = readMedicine();
                    m.setId(id);
                    handler.edit(m);
                    attempts = 0;
                    break;
                case 5:
                    searchMenu(handler);
                    attempts = 0;
                    break;
                case 6:
                    System.out.print("Введите ID: ");
                    Medicine found = handler.show(NumberParser.parseFirstInt(SCANNER.nextLine().trim()));
                    if (found != null) {
                        printMedicine(found);
                    } else {
                        System.out.println("Не найдено.");
                    }
                    attempts = 0;
                    break;
                case 0:
                    return;
                default:
                    attempts++;
                    System.out.println("Неверный выбор. Попытка " + attempts + " из " + maxAttempts + ".");
            }
        }
    }

    /**
     * Конвертирует данные из XML в БД.
     */
    private static void convertXmlToDb() {
        XmlHandler xml = new XmlHandler();
        DatabaseHandler db = new DatabaseHandler();
        xml.convert(db);
    }

    /**
     * Конвертирует данные из БД в XML.
     */
    private static void convertDbToXml() {
        DatabaseHandler db = new DatabaseHandler();
        XmlHandler xml = new XmlHandler();
        db.convert(xml);
    }

    /**
     * Выполняет поиск лекарств.
     *
     * @param handler объект хранилища данных
     */
    private static void searchMenu(DataHandler handler) {
        System.out.print("Название (Enter — пропустить): ");
        String name = SCANNER.nextLine().trim();

        System.out.print("Тип (Enter — пропустить): ");
        String type = SCANNER.nextLine().trim();

        System.out.println("1 — Минимальная цена | 2 — Максимальная цена | 3 — Без ограничений");
        System.out.print("Выбор: ");
        int priceChoice = NumberParser.parseFirstInt(SCANNER.nextLine().trim());

        boolean findMin = priceChoice == 1;
        boolean findMax = priceChoice == 2;

        List<Medicine> result = handler.search(
                name.isEmpty() ? null : name,
                type.isEmpty() ? null : type,
                findMin, findMax
        );

        printList(result);
    }

    /**
     * Считывает данные нового лекарства.
     *
     * @return объект {@link Medicine}
     */
    private static Medicine readMedicine() {
        String name = IO.readString("Название: ");
        String type = IO.readString("Тип: ");
        double price = IO.readDouble("Цена: ");
        String composition = IO.readString("Состав: ");
        String contra = IO.readString("Противопоказания: ");

        return new Medicine(name, type, price, composition, contra);
    }

    /**
     * Выводит список лекарств.
     *
     * @param list список {@link Medicine}
     */
    private static void printList(List<Medicine> list) {
        if (list.isEmpty()) {
            System.out.println("Список пуст.");
            return;
        }

        System.out.println("\n--- Список лекарств ---");
        for (Medicine m : list) {
            printMedicine(m);
        }
    }

    /**
     * Выводит информацию об одном лекарстве.
     *
     * @param m объект {@link Medicine}
     */
    private static void printMedicine(Medicine m) {
        System.out.println("ID: " + m.getId());
        System.out.println("  Название: " + m.getName());
        System.out.println("  Тип: " + m.getType());
        System.out.println("  Цена: " + m.getPrice());
        System.out.println("  Состав: " + m.getComposition());
        System.out.println("  Противопоказания: " + m.getContraindications());
        System.out.println("  ---");
    }
}
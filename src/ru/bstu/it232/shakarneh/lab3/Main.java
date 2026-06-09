package ru.bstu.it232.shakarneh.lab3;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import ru.bstu.it232.shakarneh.lab3.model.Book;
import ru.bstu.it232.shakarneh.lab3.model.ElectronicPublication;
import ru.bstu.it232.shakarneh.lab3.model.Magazine;
import ru.bstu.it232.shakarneh.lab3.model.Publication;
import ru.bstu.it232.shakarneh.lab3.util.NumberParser;

import java.util.Scanner;

/**
 * <p>Главный класс программы лабораторной работы №3.</p>
 *
 * <p>Демонстрирует применение основных принципов объектно-ориентированного
 * программирования: наследование, полиморфизм, инкапсуляция.</p>
 *
 * <p>Программа выполняет следующие действия:</p>
 * <ol>
 *   <li>Запрашивает у пользователя количество изданий.
 *       Поддерживает распознавание числа из нестандартного ввода,
 *       например: {@code "вап4явап"} или {@code "аа4а555"}.</li>
 *   <li>В цикле запрашивает тип каждого издания и создаёт объект
 *       соответствующего класса через конструктор со сканером.</li>
 *   <li>Добавляет все считанные объекты в массив.</li>
 *   <li>Находит самое свежее издание и выводит его на экран.</li>
 * </ol>
 *
 * <p>Поддерживаемые типы изданий:</p>
 * <ul>
 *   <li>{@code 1} — Книга ({@link Book})</li>
 *   <li>{@code 2} — Журнал ({@link Magazine})</li>
 *   <li>{@code 3} — Электронное издание ({@link ElectronicPublication})</li>
 * </ul>
 *
 * @author Shakarneh
 * @version 2.0
 * @see Publication
 * @see Book
 * @see Magazine
 * @see ElectronicPublication
 * @see NumberParser
 */
public class Main {

    private static final Logger LOGGER = LogManager.getLogger(Main.class);
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * <p>Точка входа в программу.</p>
     *
     * <p>Запускает основную логику приложения и гарантирует
     * закрытие консольного сканера по завершении работы.</p>
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        LOGGER.info("Application started.");

        try {
            runApplication();
        } catch (Exception e) {
            LOGGER.error("Unhandled error in main application loop.", e);
            System.out.println("Произошла непредвиденная ошибка: " + e.getMessage());
        } finally {

            LOGGER.info("Application finished.");
        }
    }

    /**
     * <p>Запускает основную логику приложения.</p>
     *
     * <p>Последовательно выполняет:</p>
     * <ol>
     *   <li>Считывание количества изданий с распознаванием числа из строки.</li>
     *   <li>Создание массива изданий заданного размера.</li>
     *   <li>Заполнение массива объектами через цикл ввода.</li>
     *   <li>Поиск и вывод самого свежего издания.</li>
     * </ol>
     */
    private static void runApplication() {
        int count = readPublicationCount();

        if (count <= 0) {
            LOGGER.warn("Invalid publication count: {}. Exiting.", count);
            System.out.println("Количество изданий должно быть больше 0.");
            return;
        }

        Publication[] publications = new Publication[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Издание " + (i + 1) + " из " + count + " ---");
            publications[i] = createPublication();
        }

        LOGGER.info("All {} publications collected.", count);

        Publication newest = findNewest(publications);

        if (newest != null) {
            System.out.println("\n=== Самое свежее издание ===");
            System.out.println(newest);
            LOGGER.info("Newest publication found: {}", newest);
        }
    }

    /**
     * <p>Считывает количество изданий от пользователя.</p>
     *
     * <p>Поддерживает распознавание числа из нестандартного ввода
     * с помощью {@link NumberParser#parseFirstInt(String)}.
     * Повторяет запрос до тех пор, пока не будет введено корректное
     * положительное число.</p>
     *
     * @return количество изданий — целое положительное число
     */
    private static int readPublicationCount() {
        int count = -1;
        int attempts = 0;

        while (count <= 0 && attempts < 3) {
            System.out.print("Введите количество изданий: ");
            String input = SCANNER.nextLine().trim();
            LOGGER.debug("Raw input for publication count: '{}'", input);
            count = NumberParser.parseFirstInt(input);
            attempts++;

            if (count <= 0) {
                LOGGER.warn("Could not parse valid count from input: '{}'", input);
                System.out.println("Не удалось распознать число. Попытка " + attempts + " из 3.");
            }
        }

        LOGGER.info("Publication count set to: {}", count);
        return count;
    }

    /**
     * <p>Создаёт объект издания выбранного пользователем типа.</p>
     *
     * <p>Выводит меню выбора типа издания и создаёт соответствующий объект
     * через конструктор со сканером. Все поля объекта инициализируются
     * в конструкторе. При некорректном выборе даётся не более 3 попыток.</p>
     *
     * @return заполненный объект одного из типов:
     *         {@link Book}, {@link Magazine} или {@link ElectronicPublication}
     * @throws RuntimeException если все попытки выбора типа исчерпаны
     */
    private static Publication createPublication() {
        int attempts = 0;

        while (attempts < 3) {
            System.out.println("Выберите тип издания:");
            System.out.println("1 — Книга");
            System.out.println("2 — Журнал");
            System.out.println("3 — Электронное издание");
            System.out.print("Ваш выбор: ");

            String input = SCANNER.nextLine().trim();
            int choice = NumberParser.parseFirstInt(input);
            attempts++;

            LOGGER.debug("User selected publication type: {}", choice);

            switch (choice) {
                case 1:
                    return new Book(SCANNER);
                case 2:
                    return new Magazine(SCANNER);
                case 3:
                    return new ElectronicPublication(SCANNER);
                default:
                    LOGGER.warn("Invalid publication type: {}. Attempt {}/3", choice, attempts);
                    System.out.println("Неверный выбор. Попытка " + attempts + " из 3.");
            }
        }

        LOGGER.error("All attempts exhausted for publication type selection.");
        throw new RuntimeException("Превышено количество попыток выбора типа издания.");
    }

    /**
     * <p>Находит самое свежее издание в массиве.</p>
     *
     * <p>Сравнивает даты публикации всех изданий и возвращает
     * объект с наибольшей (самой поздней) датой публикации.</p>
     *
     * @param publications массив изданий для поиска;
     *                     не должен быть {@code null}
     * @return объект {@link Publication} с наибольшей датой публикации;
     *         {@code null}, если массив пуст или все даты равны {@code null}
     */
    private static Publication findNewest(Publication[] publications) {
        LOGGER.debug("Searching for newest publication among {} items.", publications.length);

        Publication newest = null;

        for (Publication publication : publications) {
            if (publication == null || publication.getDatePublication() == null) {
                continue;
            }

            if (newest == null
                    || publication.getDatePublication().after(newest.getDatePublication())) {
                newest = publication;
            }
        }

        if (newest == null) {
            LOGGER.warn("No valid publication found.");
        } else {
            LOGGER.debug("Newest publication: {}", newest);
        }

        return newest;
    }
}

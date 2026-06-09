package ru.bstu.it232.shakarneh.lab3.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.bstu.it232.shakarneh.lab3.util.NumberParser;

import java.util.Scanner;

/**
 * <p>Класс, представляющий книгу как вид издания.</p>
 *
 * <p>Наследует от класса {@link Publication} и добавляет
 * специфические для книги поля: автор и количество страниц.</p>
 *
 * <p>Общие поля (название и дата публикации) считываются
 * в конструкторе родительского класса через вызов {@code super(scanner)}.</p>
 *
 * @author Shakarneh
 * @version 2.0
 * @see Publication
 */
public class Book extends Publication {

    private static final Logger LOGGER = LogManager.getLogger(Book.class);

    /** Автор книги. */
    private String author;

    /** Количество страниц в книге. */
    private int pages;

    /**
     * <p>Конструктор по умолчанию.</p>
     *
     * <p>Создаёт объект книги без инициализации полей.
     * Поля могут быть установлены позднее через сеттеры.</p>
     */
    public Book() {
        super();
    }

    /**
     * <p>Конструктор со сканером для считывания всех полей книги с консоли.</p>
     *
     * <p>Сначала через {@code super(scanner)} считываются общие поля:
     * название и дата публикации. Затем считываются специфические поля:
     * автор и количество страниц.</p>
     *
     * <p>Количество попыток ввода числовых данных ограничено — не более 3 раз.</p>
     *
     * @param scanner объект {@link Scanner} для чтения данных;
     *                не должен быть {@code null}
     * @throws RuntimeException если все попытки ввода исчерпаны
     */
    public Book(Scanner scanner) {
        super(scanner);
        LOGGER.debug("Initializing Book specific fields.");

        author = NumberParser.readString(scanner, "Введите автора книги: ");

        pages = NumberParser.readInt(scanner, "Введите количество страниц: ");
        while (pages <= 0) {
            LOGGER.warn("Invalid pages value: {}. Must be greater than 0.", pages);
            System.out.println("Количество страниц должно быть больше 0.");
            pages = NumberParser.readInt(scanner, "Введите количество страниц: ");
        }

        LOGGER.info("Book initialized: name='{}', author='{}', pages={}",
                getName(), author, pages);
    }

    /**
     * Возвращает автора книги.
     *
     * @return имя автора книги
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Возвращает количество страниц книги.
     *
     * @return количество страниц
     */
    public int getPages() {
        return pages;
    }

    /**
     * <p>Возвращает строковое представление книги.</p>
     *
     * <p>Включает тип издания, название, автора,
     * количество страниц и дату публикации.</p>
     *
     * @return строка с полным описанием книги
     */
    @Override
    public String toString() {
        return "[Книга] "
                + super.toString()
                + ", Автор: " + author
                + ", Страниц: " + pages;
    }
}

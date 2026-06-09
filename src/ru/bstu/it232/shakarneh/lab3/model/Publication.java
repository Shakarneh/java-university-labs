package ru.bstu.it232.shakarneh.lab3.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.bstu.it232.shakarneh.lab3.util.NumberParser;

import java.util.Date;
import java.util.Scanner;

/**
 * <p>Базовый класс, представляющий издание.</p>
 *
 * <p>Является родительским классом для всех типов изданий в системе.
 * Содержит общие поля: название издания и дату публикации,
 * а также конструкторы для их инициализации.</p>
 *
 * <p>Иерархия классов:</p>
 * <ul>
 *   <li>{@link Book} — книга</li>
 *   <li>{@link Magazine} — журнал</li>
 *   <li>{@link ElectronicPublication} — электронное издание</li>
 * </ul>
 *
 * @author Shakarneh
 * @version 2.0
 * @see Book
 * @see Magazine
 * @see ElectronicPublication
 */
public class Publication {

    private static final Logger LOGGER = LogManager.getLogger(Publication.class);

    /** Название издания. */
    private String name;

    /** Дата публикации издания. */
    private Date datePublication;

    /**
     * <p>Конструктор без параметров.</p>
     *
     * <p>Создаёт объект издания без инициализации полей.
     * Используется когда поля будут установлены позднее
     * через сеттеры.</p>
     */
    public Publication() {
        LOGGER.debug("Publication created with default constructor.");
    }

    /**
     * <p>Конструктор с параметрами для прямой инициализации полей.</p>
     *
     * <p>Используется дочерними классами для передачи общих полей
     * через вызов {@code super(name, datePublication)}.</p>
     *
     * @param name            название издания; не должно быть {@code null}
     * @param datePublication дата публикации; не должна быть {@code null}
     */
    public Publication(String name, Date datePublication) {
        this.name = name;
        this.datePublication = datePublication;
        LOGGER.debug("Publication created: name='{}', date='{}'", name,
                NumberParser.getDateFormat().format(datePublication));
    }

    /**
     * <p>Конструктор со сканером для считывания общих полей с консоли.</p>
     *
     * <p>Считывает название издания и дату публикации от пользователя.
     * Используется дочерними классами через вызов {@code super(scanner)}.
     * Количество попыток ввода ограничено — не более 3 раз.</p>
     *
     * @param scanner объект {@link Scanner} для чтения данных;
     *                не должен быть {@code null}
     * @throws RuntimeException если все попытки ввода даты исчерпаны
     */
    public Publication(Scanner scanner) {
        this.name = NumberParser.readString(scanner, "Введите название издания: ");
        this.datePublication = NumberParser.readDate(scanner, "Введите дату публикации (dd.MM.yyyy): ");
        LOGGER.debug("Publication created via scanner: name='{}', date='{}'", name,
                NumberParser.getDateFormat().format(datePublication));
    }

    /**
     * <p>Возвращает строковое представление объекта издания.</p>
     *
     * <p>Переопределяется в каждом дочернем классе
     * с учётом его специфических полей.</p>
     *
     * @return строка с описанием издания
     */
    @Override
    public String toString() {
        return "[Издание] Название: " + name
                + ", Дата публикации: "
                + NumberParser.getDateFormat().format(datePublication);
    }

    /**
     * Возвращает название издания.
     *
     * @return название издания в виде строки
     */
    public String getName() {
        return name;
    }

    /**
     * Устанавливает название издания.
     *
     * @param name название издания; не должно быть {@code null}
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Возвращает дату публикации издания.
     *
     * @return объект {@link Date}, представляющий дату публикации
     */
    public Date getDatePublication() {
        return datePublication;
    }

    /**
     * Устанавливает дату публикации издания.
     *
     * @param datePublication дата публикации; не должна быть {@code null}
     */
    public void setDatePublication(Date datePublication) {
        this.datePublication = datePublication;
    }
}

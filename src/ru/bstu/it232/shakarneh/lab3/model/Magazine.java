package ru.bstu.it232.shakarneh.lab3.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.bstu.it232.shakarneh.lab3.util.NumberParser;

import java.util.Scanner;

/**
 * <p>Класс, представляющий журнал как вид издания.</p>
 *
 * <p>Наследует от класса {@link Publication} и добавляет
 * специфические для журнала поля: номер выпуска и тематика.</p>
 *
 * <p>Общие поля (название и дата публикации) считываются
 * в конструкторе родительского класса через вызов {@code super(scanner)}.</p>
 *
 * @author Shakarneh
 * @version 2.0
 * @see Publication
 */
public class Magazine extends Publication {

    private static final Logger LOGGER = LogManager.getLogger(Magazine.class);

    /** Номер выпуска журнала. */
    private int issueNumber;

    /** Тематика журнала. */
    private String topic;

    /**
     * <p>Конструктор по умолчанию.</p>
     *
     * <p>Создаёт объект журнала без инициализации полей.
     * Поля могут быть установлены позднее через сеттеры.</p>
     */
    public Magazine() {
        super();
    }

    /**
     * <p>Конструктор со сканером для считывания всех полей журнала с консоли.</p>
     *
     * <p>Сначала через {@code super(scanner)} считываются общие поля:
     * название и дата публикации. Затем считываются специфические поля:
     * номер выпуска и тематика.</p>
     *
     * <p>Количество попыток ввода числовых данных ограничено — не более 3 раз.</p>
     *
     * @param scanner объект {@link Scanner} для чтения данных;
     *                не должен быть {@code null}
     * @throws RuntimeException если все попытки ввода исчерпаны
     */
    public Magazine(Scanner scanner) {
        super(scanner);
        LOGGER.debug("Initializing Magazine specific fields.");

        issueNumber = NumberParser.readInt(scanner, "Введите номер выпуска: ");
        while (issueNumber <= 0) {
            LOGGER.warn("Invalid issue number: {}. Must be greater than 0.", issueNumber);
            System.out.println("Номер выпуска должен быть больше 0.");
            issueNumber = NumberParser.readInt(scanner, "Введите номер выпуска: ");
        }

        topic = NumberParser.readString(scanner, "Введите тематику журнала: ");

        LOGGER.info("Magazine initialized: name='{}', issue={}, topic='{}'",
                getName(), issueNumber, topic);
    }

    /**
     * Возвращает номер выпуска журнала.
     *
     * @return номер выпуска
     */
    public int getIssueNumber() {
        return issueNumber;
    }

    /**
     * Возвращает тематику журнала.
     *
     * @return строка с тематикой журнала
     */
    public String getTopic() {
        return topic;
    }

    /**
     * <p>Возвращает строковое представление журнала.</p>
     *
     * <p>Включает тип издания, название, номер выпуска,
     * тематику и дату публикации.</p>
     *
     * @return строка с полным описанием журнала
     */
    @Override
    public String toString() {
        return "[Журнал] "
                + "Название: " + getName()
                + ", Выпуск №" + issueNumber
                + ", Тематика: " + topic
                + ", Дата публикации: "
                + NumberParser.getDateFormat().format(getDatePublication());
    }
}

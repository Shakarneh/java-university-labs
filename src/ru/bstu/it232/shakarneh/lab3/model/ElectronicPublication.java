package ru.bstu.it232.shakarneh.lab3.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.bstu.it232.shakarneh.lab3.util.NumberParser;

import java.util.Scanner;

/**
 * <p>Класс, представляющий электронное издание как вид издания.</p>
 *
 * <p>Наследует от класса {@link Publication} и добавляет
 * специфические поля: формат файла и размер файла в МБ.</p>
 *
 * <p>Общие поля (название и дата публикации) считываются
 * в конструкторе родительского класса через вызов {@code super(scanner)}.</p>
 *
 * @author Shakarneh
 * @version 2.0
 * @see Publication
 */
public class ElectronicPublication extends Publication {

    private static final Logger LOGGER = LogManager.getLogger(ElectronicPublication.class);

    /** Формат файла электронного издания (например: PDF, EPUB, DJVU). */
    private String fileFormat;

    /** Размер файла в мегабайтах. */
    private double fileSizeMb;

    /**
     * <p>Конструктор по умолчанию.</p>
     *
     * <p>Создаёт объект электронного издания без инициализации полей.
     * Поля могут быть установлены позднее через сеттеры.</p>
     */
    public ElectronicPublication() {
        super();
    }

    /**
     * <p>Конструктор со сканером для считывания всех полей
     * электронного издания с консоли.</p>
     *
     * <p>Сначала через {@code super(scanner)} считываются общие поля:
     * название и дата публикации. Затем считываются специфические поля:
     * формат файла и размер файла в МБ.</p>
     *
     * <p>Количество попыток ввода числовых данных ограничено — не более 3 раз.</p>
     *
     * @param scanner объект {@link Scanner} для чтения данных;
     *                не должен быть {@code null}
     * @throws RuntimeException если все попытки ввода исчерпаны
     */
    public ElectronicPublication(Scanner scanner) {
        super(scanner);
        LOGGER.debug("Initializing ElectronicPublication specific fields.");

        fileFormat = NumberParser.readString(
                scanner, "Введите формат файла (например: PDF, EPUB, DJVU): ").toUpperCase();

        fileSizeMb = NumberParser.readDouble(scanner, "Введите размер файла (МБ): ");
        while (fileSizeMb <= 0) {
            LOGGER.warn("Invalid file size: {}. Must be greater than 0.", fileSizeMb);
            System.out.println("Размер файла должен быть больше 0.");
            fileSizeMb = NumberParser.readDouble(scanner, "Введите размер файла (МБ): ");
        }

        LOGGER.info("ElectronicPublication initialized: name='{}', format='{}', size={} MB",
                getName(), fileFormat, fileSizeMb);
    }

    /**
     * Возвращает формат файла электронного издания.
     *
     * @return строка с форматом файла (например: PDF, EPUB, DJVU)
     */
    public String getFileFormat() {
        return fileFormat;
    }

    /**
     * Возвращает размер файла электронного издания в мегабайтах.
     *
     * @return размер файла в МБ
     */
    public double getFileSizeMb() {
        return fileSizeMb;
    }

    /**
     * <p>Возвращает строковое представление электронного издания.</p>
     *
     * <p>Включает тип издания, название, формат файла,
     * размер файла и дату публикации.</p>
     *
     * @return строка с полным описанием электронного издания
     */
    @Override
    public String toString() {
        return "[Электронное издание] "
                + "Название: " + getName()
                + ", Формат: " + fileFormat
                + ", Размер: " + fileSizeMb + " МБ"
                + ", Дата публикации: "
                + NumberParser.getDateFormat().format(getDatePublication());
    }
}

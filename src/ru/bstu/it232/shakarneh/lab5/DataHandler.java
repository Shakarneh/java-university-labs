package ru.bstu.it232.shakarneh.lab5;

import java.util.List;

/**
 * <p>Интерфейс для работы с хранилищем данных лекарственных средств.</p>
 *
 * <p>Определяет контракт для классов, реализующих работу с XML-файлом
 * или базой данных. Позволяет использовать один объект типа
 * {@code DataHandler} для работы с любым из форматов хранения.</p>
 *
 * @author Shakarneh
 * @version 1.0
 * @see DatabaseHandler
 * @see XmlHandler
 */
public interface DataHandler {

    /**
     * Добавляет новое лекарство в хранилище.
     *
     * @param medicine объект лекарства для добавления
     */
    void create(Medicine medicine);

    /**
     * Удаляет лекарство из хранилища по идентификатору.
     *
     * @param id идентификатор лекарства
     */
    void delete(int id);

    /**
     * Обновляет данные лекарства в хранилище.
     *
     * @param medicine объект лекарства с обновлёнными данными
     */
    void edit(Medicine medicine);

    /**
     * Возвращает список всех лекарств из хранилища.
     *
     * @return список всех лекарств
     */
    List<Medicine> show();

    /**
     * Возвращает лекарство по идентификатору.
     *
     * @param id идентификатор лекарства
     * @return объект лекарства или {@code null} если не найдено
     */
    Medicine show(int id);

    /**
     * Выполняет поиск лекарств по параметрам.
     *
     * @param name    название для поиска (или {@code null})
     * @param type    тип для поиска (или {@code null})
     * @param findMin если {@code true} — найти с минимальной ценой
     * @param findMax если {@code true} — найти с максимальной ценой
     * @return список найденных лекарств
     */
    List<Medicine> search(String name, String type, boolean findMin, boolean findMax);

    /**
     * Конвертирует данные в другое хранилище.
     *
     * @param target целевое хранилище для конвертации
     */
    void convert(DataHandler target);
}
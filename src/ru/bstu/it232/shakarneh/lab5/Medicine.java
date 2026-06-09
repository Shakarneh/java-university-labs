package ru.bstu.it232.shakarneh.lab5;

/**
 * <p>Класс-модель, представляющий лекарственное средство.</p>
 *
 * <p>Содержит основные характеристики лекарства:
 * название, тип, стоимость, состав и противопоказания.</p>
 *
 * @author Shakarneh
 * @version 1.0
 */
public class Medicine {

    /** Уникальный идентификатор. */
    private int id;

    /** Название лекарственного средства. */
    private String name;

    /** Тип лекарственного средства (например: антибиотик, витамин). */
    private String type;

    /** Стоимость лекарственного средства в рублях. */
    private double price;

    /** Состав лекарственного средства. */
    private String composition;

    /** Противопоказания к применению. */
    private String contraindications;

    /**
     * Конструктор по умолчанию.
     */
    public Medicine() {
    }

    /**
     * <p>Конструктор с параметрами без id.</p>
     * <p>Используется при создании нового лекарства перед добавлением в БД или XML.</p>
     *
     * @param name             название лекарства
     * @param type             тип лекарства
     * @param price            стоимость
     * @param composition      состав
     * @param contraindications противопоказания
     */
    public Medicine(String name, String type, double price,
                    String composition, String contraindications) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.composition = composition;
        this.contraindications = contraindications;
    }

    /**
     * <p>Конструктор с полными параметрами включая id.</p>
     * <p>Используется при чтении данных из БД или XML.</p>
     *
     * @param id               уникальный идентификатор
     * @param name             название лекарства
     * @param type             тип лекарства
     * @param price            стоимость
     * @param composition      состав
     * @param contraindications противопоказания
     */
    public Medicine(int id, String name, String type, double price,
                    String composition, String contraindications) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.composition = composition;
        this.contraindications = contraindications;
    }

    /**
     * Возвращает идентификатор лекарства.
     * @return идентификатор
     */
    public int getId() { return id; }

    /**
     * Устанавливает идентификатор лекарства.
     * @param id идентификатор
     */
    public void setId(int id) { this.id = id; }

    /**
     * Возвращает название лекарства.
     * @return название
     */
    public String getName() { return name; }

    /**
     * Устанавливает название лекарства.
     * @param name название
     */
    public void setName(String name) { this.name = name; }

    /**
     * Возвращает тип лекарства.
     * @return тип
     */
    public String getType() { return type; }

    /**
     * Устанавливает тип лекарства.
     * @param type тип
     */
    public void setType(String type) { this.type = type; }

    /**
     * Возвращает стоимость лекарства.
     * @return стоимость
     */
    public double getPrice() { return price; }

    /**
     * Устанавливает стоимость лекарства.
     * @param price стоимость
     */
    public void setPrice(double price) { this.price = price; }

    /**
     * Возвращает состав лекарства.
     * @return состав
     */
    public String getComposition() { return composition; }

    /**
     * Устанавливает состав лекарства.
     * @param composition состав
     */
    public void setComposition(String composition) { this.composition = composition; }

    /**
     * Возвращает противопоказания лекарства.
     * @return противопоказания
     */
    public String getContraindications() { return contraindications; }

    /**
     * Устанавливает противопоказания лекарства.
     * @param contraindications противопоказания
     */
    public void setContraindications(String contraindications) {
        this.contraindications = contraindications;
    }

    /**
     * Возвращает строковое представление лекарства.
     * @return строка с описанием лекарства
     */
    @Override
    public String toString() {
        return "Medicine{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", price=" + price +
                ", composition='" + composition + '\'' +
                ", contraindications='" + contraindications + '\'' +
                '}';
    }
}

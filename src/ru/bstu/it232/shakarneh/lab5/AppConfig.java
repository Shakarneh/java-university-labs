package ru.bstu.it232.shakarneh.lab5;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * <p>Класс для загрузки конфигурации приложения из файла properties.</p>
 *
 * <p>Загружает настройки подключения к БД, рабочий каталог,
 * ограничения и тексты сообщений из файла
 * {@code config.properties}.</p>
 *
 * @author Shakarneh
 * @version 1.0
 */
public class AppConfig {

    private static final Properties PROPERTIES = new Properties();

    static {
        try {
            PROPERTIES.load(new FileInputStream("config.properties"));
        } catch (IOException e) {
            System.out.println("Ошибка загрузки конфигурации: " + e.getMessage());
        }
    }

    /**
     * Закрытый конструктор утилитного класса.
     */
    private AppConfig() {
    }

    /**
     * <p>Возвращает URL подключения к базе данных.</p>
     *
     * @return строка URL для JDBC подключения
     */
    public static String getDbUrl() {
        return PROPERTIES.getProperty("db.url", "jdbc:mysql://localhost:3306/lab5db");
    }

    /**
     * <p>Возвращает имя пользователя для подключения к БД.</p>
     *
     * @return имя пользователя
     */
    public static String getDbUser() {
        return PROPERTIES.getProperty("db.user", "root");
    }

    /**
     * <p>Возвращает пароль для подключения к БД.</p>
     *
     * @return пароль
     */
    public static String getDbPassword() {
        return PROPERTIES.getProperty("db.password", "root");
    }

    /**
     * <p>Возвращает путь к XML-файлу данных.</p>
     *
     * @return путь к XML-файлу
     */
    public static String getXmlPath() {
        return PROPERTIES.getProperty("xml.path", "medicines.xml");
    }

    /**
     * <p>Возвращает минимальную допустимую стоимость лекарства.</p>
     *
     * @return минимальная стоимость
     */
    public static double getMinPrice() {
        return Double.parseDouble(PROPERTIES.getProperty("medicine.min.price", "0.01"));
    }

    /**
     * <p>Возвращает максимальную допустимую стоимость лекарства.</p>
     *
     * @return максимальная стоимость
     */
    public static double getMaxPrice() {
        return Double.parseDouble(PROPERTIES.getProperty("medicine.max.price", "100000.0"));
    }

    /**
     * <p>Возвращает текст сообщения об ошибке подключения к БД.</p>
     *
     * @return текст сообщения
     */
    public static String getMsgDbError() {
        return PROPERTIES.getProperty("msg.db.error", "Ошибка подключения к базе данных.");
    }

    /**
     * <p>Возвращает текст сообщения об ошибке чтения XML.</p>
     *
     * @return текст сообщения
     */
    public static String getMsgXmlError() {
        return PROPERTIES.getProperty("msg.xml.error", "Ошибка работы с XML файлом.");
    }
}

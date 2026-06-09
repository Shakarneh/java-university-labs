package ru.bstu.it232.shakarneh.lab4;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <p>Утилитный класс для извлечения IP-адресов из текстовых строк.</p>
 *
 * <p>Поддерживает два формата IP-адресов:</p>
 * <ul>
 *   <li><b>IPv4</b> — четыре группы цифр от 0 до 255, разделённые точками.
 *       Пример: {@code 192.168.1.1}</li>
 *   <li><b>IPv6</b> — восемь групп шестнадцатеричных символов,
 *       разделённых двоеточиями.
 *       Пример: {@code fe80:0:0:0:200:f8ff:fe21:67cf}</li>
 * </ul>
 *
 * <p>Класс является утилитным — создание его экземпляров не предусмотрено.</p>
 *
 * @author Shakarneh
 * @version 1.0
 */
public class IpExtractor {

    private static final Logger LOGGER = LogManager.getLogger(IpExtractor.class);

    /**
     * Регулярное выражение для поиска IPv4-адресов.
     * Соответствует четырём группам цифр от 0 до 255, разделённым точками.
     */
    private static final String IPV4_PATTERN =
            "\\b(25[0-5]|2[0-4]\\d|1\\d{2}|[1-9]\\d|\\d)" +
                    "\\.(25[0-5]|2[0-4]\\d|1\\d{2}|[1-9]\\d|\\d)" +
                    "\\.(25[0-5]|2[0-4]\\d|1\\d{2}|[1-9]\\d|\\d)" +
                    "\\.(25[0-5]|2[0-4]\\d|1\\d{2}|[1-9]\\d|\\d)\\b";

    /**
     * Регулярное выражение для поиска IPv6-адресов.
     * Соответствует восьми группам шестнадцатеричных символов,
     * разделённым двоеточиями.
     */
    private static final String IPV6_PATTERN =
            "\\b([0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}\\b";

    private static final Pattern IPV4 = Pattern.compile(IPV4_PATTERN);
    private static final Pattern IPV6 = Pattern.compile(IPV6_PATTERN);

    /**
     * Закрытый конструктор утилитного класса.
     * Предотвращает создание экземпляров данного класса извне.
     */
    private IpExtractor() {
    }

    /**
     * <p>Извлекает все IPv4-адреса из заданной строки.</p>
     *
     * <p>Метод использует регулярное выражение для поиска всех вхождений
     * IPv4-адресов в строке. Каждый найденный адрес добавляется в список.</p>
     *
     * @param text строка, в которой выполняется поиск;
     *             не должна быть {@code null}
     * @return список найденных IPv4-адресов; пустой список, если адреса не найдены
     */
    public static List<String> extractIPv4(String text) {
        LOGGER.debug("Extracting IPv4 addresses from text.");
        List<String> result = new ArrayList<>();
        Matcher matcher = IPV4.matcher(text);

        while (matcher.find()) {
            result.add(matcher.group());
            LOGGER.debug("Found IPv4: {}", matcher.group());
        }

        LOGGER.info("Total IPv4 addresses found: {}", result.size());
        return result;
    }

    /**
     * <p>Извлекает все IPv6-адреса из заданной строки.</p>
     *
     * <p>Метод использует регулярное выражение для поиска всех вхождений
     * IPv6-адресов в строке. Каждый найденный адрес добавляется в список.</p>
     *
     * @param text строка, в которой выполняется поиск;
     *             не должна быть {@code null}
     * @return список найденных IPv6-адресов; пустой список, если адреса не найдены
     */
    public static List<String> extractIPv6(String text) {
        LOGGER.debug("Extracting IPv6 addresses from text.");
        List<String> result = new ArrayList<>();
        Matcher matcher = IPV6.matcher(text);

        while (matcher.find()) {
            result.add(matcher.group());
            LOGGER.debug("Found IPv6: {}", matcher.group());
        }

        LOGGER.info("Total IPv6 addresses found: {}", result.size());
        return result;
    }
}

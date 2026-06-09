package ru.bstu.it232.shakarneh.lab4;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Scanner;

/**
 * <p>Главный класс программы лабораторной работы №4.</p>
 *
 * <p>Программа считывает путь к файлу от пользователя,
 * читает содержимое файла и извлекает из него все
 * IP-адреса с помощью регулярных выражений.</p>
 *
 * <p>Поддерживаемые форматы:</p>
 * <ul>
 *   <li>IPv4 — например: {@code 192.168.1.1}</li>
 *   <li>IPv6 — например: {@code fe80:0:0:0:200:f8ff:fe21:67cf}</li>
 * </ul>
 *
 * @author Shakarneh
 * @version 1.0
 * @see IpExtractor
 * @see FileProcessor
 */
public class Main {

    private static final Logger LOGGER = LogManager.getLogger(Main.class);
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * <p>Точка входа в программу.</p>
     *
     * <p>Запускает основную логику и гарантирует закрытие
     * консольного сканера по завершении работы.</p>
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        LOGGER.info("Application started.");

        try {
            runApplication();
        } catch (Exception e) {
            LOGGER.error("Unhandled error in main application loop.", e);
            System.out.println("Произошла ошибка: " + e.getMessage());
        } finally {

            LOGGER.info("Application finished.");
        }
    }

    /**
     * <p>Запускает основную логику приложения.</p>
     *
     * <p>Последовательно выполняет:</p>
     * <ol>
     *   <li>Запрашивает путь к файлу от пользователя.</li>
     *   <li>Читает содержимое файла через {@link FileProcessor}.</li>
     *   <li>Извлекает IPv4-адреса через {@link IpExtractor#extractIPv4(String)}.</li>
     *   <li>Извлекает IPv6-адреса через {@link IpExtractor#extractIPv6(String)}.</li>
     *   <li>Выводит все найденные адреса на экран.</li>
     * </ol>
     */
    private static void runApplication() {
        System.out.print("Введите путь к файлу: ");
        String fileName = SCANNER.nextLine().trim();
        LOGGER.info("User entered file path: {}", fileName);

        String content = FileProcessor.readFile(fileName);
        LOGGER.debug("File content length: {} characters", content.length());

        List<String> ipv4List = IpExtractor.extractIPv4(content);
        List<String> ipv6List = IpExtractor.extractIPv6(content);

        printResults(ipv4List, ipv6List);
    }

    /**
     * <p>Выводит на экран результаты поиска IP-адресов.</p>
     *
     * <p>Отдельно выводит списки найденных IPv4 и IPv6 адресов.
     * Если адреса определённого типа не найдены, выводится
     * соответствующее сообщение.</p>
     *
     * @param ipv4List список найденных IPv4-адресов
     * @param ipv6List список найденных IPv6-адресов
     */
    private static void printResults(List<String> ipv4List, List<String> ipv6List) {
        System.out.println("\n=== Результаты поиска ===");

        System.out.println("\nIPv4-адреса (" + ipv4List.size() + "):");
        if (ipv4List.isEmpty()) {
            System.out.println("  IPv4-адреса не найдены.");
        } else {
            for (String ip : ipv4List) {
                System.out.println("  " + ip);
            }
        }

        System.out.println("\nIPv6-адреса (" + ipv6List.size() + "):");
        if (ipv6List.isEmpty()) {
            System.out.println("  IPv6-адреса не найдены.");
        } else {
            for (String ip : ipv6List) {
                System.out.println("  " + ip);
            }
        }

        LOGGER.info("Results printed. IPv4: {}, IPv6: {}", ipv4List.size(), ipv6List.size());
    }
}

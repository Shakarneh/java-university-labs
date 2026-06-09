package ru.bstu.it232.shakarneh.lab4;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 * <p>Утилитный класс для чтения содержимого текстового файла.</p>
 *
 * <p>Читает файл построчно и возвращает всё содержимое в виде единой строки.
 * Все операции чтения фиксируются в журнале логирования.</p>
 *
 * <p>Класс является утилитным — создание его экземпляров не предусмотрено.</p>
 *
 * @author Shakarneh
 * @version 1.0
 */
public class FileProcessor {

    private static final Logger LOGGER = LogManager.getLogger(FileProcessor.class);

    /**
     * Закрытый конструктор утилитного класса.
     * Предотвращает создание экземпляров данного класса извне.
     */
    private FileProcessor() {
    }

    /**
     * <p>Читает содержимое текстового файла и возвращает его в виде строки.</p>
     *
     * <p>Файл читается построчно с помощью {@link BufferedReader}.
     * Строки объединяются через символ пробела для сохранения возможности
     * поиска IP-адресов, разбитых переносами строк.</p>
     *
     * @param fileName путь к файлу (абсолютный или относительный);
     *                 не должен быть {@code null}
     * @return содержимое файла в виде единой строки
     * @throws RuntimeException если файл не найден или возникла ошибка при чтении
     */
    public static String readFile(String fileName) {
        LOGGER.info("Reading file: {}", fileName);

        File file = new File(fileName);

        if (!file.exists()) {
            LOGGER.error("File not found: {}", fileName);
            throw new RuntimeException("Файл не найден: " + fileName);
        }

        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append(" ");
            }
            LOGGER.info("File read successfully: {}", fileName);
        } catch (IOException e) {
            LOGGER.error("Error reading file: {}", fileName, e);
            throw new RuntimeException("Ошибка при чтении файла: " + fileName, e);
        }

        return content.toString();
    }
}

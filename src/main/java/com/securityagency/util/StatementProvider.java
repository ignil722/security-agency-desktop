// Размещает класс в пакете com.securityagency.util
package com.securityagency.util;

// Подключает Logger для использования в StatementProvider
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает IOException для использования в StatementProvider
import java.io.IOException;
// Подключает InputStream для использования в StatementProvider
import java.io.InputStream;
// Подключает Properties для использования в StatementProvider
import java.util.Properties;

/**
 * Загружает SQL-запросы из statements.properties и возвращает их по ключу.
 */
// Объявляет StatementProvider. Связи: statements.properties и DAO
public final class StatementProvider {

    // Связывает операцию StatementProvider с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(StatementProvider.class);
    // Заполняет STATEMENTS на шаге StatementProvider
    private static final Properties STATEMENTS = loadStatements();

    /**
     * Закрытый конструктор оставляет загрузку SQL-запросов статической утилитой.
     */
    // Закрывает создание служебного класса извне
    private StatementProvider() {
    }

    /**
     * Возвращает SQL-запрос по ключу.
     *
     * @param key ключ запроса в properties-файле
     * @return строка SQL
     */
    // Передаёт управление getSql в этом классе
    public static String getSql(String key) {
        // Заполняет sql на шаге getSql
        String sql = STATEMENTS.getProperty(key);
        // Проверяет условие sql == null || sql.isBlank()
        if (sql == null || sql.isBlank()) {
            // Передаёт ошибку операции getSql вызывающему коду
            throw new IllegalArgumentException("SQL-запрос не найден по ключу: " + key);
        }
        // Возвращает sql из getSql
        return sql;
    }

    /**
     * Загружает SQL-запросы из файла ресурсов.
     *
     * @return свойства с SQL-запросами
     */
    // Загружает каталог SQL для DAO
    private static Properties loadStatements() {
        // Заполняет properties на шаге loadStatements
        Properties properties = new Properties();
        // Открывает ресурс операции loadStatements с автоматическим закрытием
        try (InputStream inputStream = StatementProvider.class.getResourceAsStream("/statements.properties")) {
            // Проверяет условие inputStream == null
            if (inputStream == null) {
                // Передаёт ошибку операции loadStatements вызывающему коду
                throw new IllegalStateException("Файл statements.properties не найден");
            }
            // Вызывает load у properties в операции loadStatements
            properties.load(inputStream);
            // Связывает операцию loadStatements с выводом SLF4J по настройкам logback.xml
            logger.info("SQL-запросы загружены из statements.properties");
            // Возвращает properties из loadStatements
            return properties;
        // Перехватывает ошибку loadStatements для обработки и записи в журнал
        } catch (IOException exception) {
            // Связывает операцию loadStatements с выводом SLF4J по настройкам logback.xml
            logger.error("Не удалось загрузить statements.properties", exception);
            // Передаёт ошибку операции loadStatements вызывающему коду
            throw new IllegalStateException("Ошибка загрузки SQL-запросов", exception);
        }
    }
}

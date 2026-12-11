// Размещает класс в пакете com.securityagency.util
package com.securityagency.util;

// Подключает Logger для использования в DBHelper
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает IOException для использования в DBHelper
import java.io.IOException;
// Подключает InputStream для использования в DBHelper
import java.io.InputStream;
// Подключает Connection для использования в DBHelper
import java.sql.Connection;
// Подключает DriverManager для использования в DBHelper
import java.sql.DriverManager;
// Подключает SQLException для использования в DBHelper
import java.sql.SQLException;
// Подключает Properties для использования в DBHelper
import java.util.Properties;

/**
 * Читает настройки базы данных и открывает JDBC-соединения с H2.
 */
// Объявляет DBHelper. Связи: config.properties и JDBC
public final class DBHelper {

    // Связывает операцию DBHelper с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(DBHelper.class);
    // Заполняет PROPERTIES на шаге DBHelper
    private static final Properties PROPERTIES = loadProperties("/config.properties");

    /**
     * Закрытый конструктор оставляет получение соединения и настроек статическими операциями.
     */
    // Закрывает создание служебного класса извне
    private DBHelper() {
    }

    /**
     * Возвращает JDBC-соединение к базе данных.
     *
     * @return активное JDBC-соединение
     * @throws SQLException если при подключении возникла ошибка
     */
    // Открывает JDBC-соединение по параметрам config.properties
    public static Connection getConnection() throws SQLException {
        // Собираем JDBC URL из конфигурации и открываем соединение с H2.
        // Заполняет dbUrl на шаге getConnection
        String dbUrl = PROPERTIES.getProperty("db.url");
        // Заполняет dbName на шаге getConnection
        String dbName = PROPERTIES.getProperty("db.name");
        // Заполняет user на шаге getConnection
        String user = PROPERTIES.getProperty("db.user");
        // Заполняет password на шаге getConnection
        String password = PROPERTIES.getProperty("db.password");
        // Заполняет connectionUrl на шаге getConnection
        String connectionUrl = dbUrl + dbName;
        // Связывает операцию getConnection с выводом SLF4J по настройкам logback.xml
        logger.debug("Создание JDBC-соединения по адресу {}", connectionUrl);
        // Возвращает DriverManager.getConnection(connectionUrl, user, password) из getConnection
        return DriverManager.getConnection(connectionUrl, user, password);
    }

    /**
     * Возвращает свойства приложения из файла конфигурации.
     *
     * @return свойства приложения
     */
    // Читает properties для config.properties и JDBC
    public static Properties getProperties() {
        // Возвращает PROPERTIES из getProperties
        return PROPERTIES;
    }

    /**
     * Загружает свойства приложения из указанного ресурса.
     *
     * @param resourcePath путь к properties-файлу в ресурсах
     * @return объект со считанными свойствами
     */
    // Получает строки через DAO и обновляет таблицу (loadProperties)
    private static Properties loadProperties(String resourcePath) {
        // Заполняет properties на шаге loadProperties
        Properties properties = new Properties();
        // Открывает ресурс операции loadProperties с автоматическим закрытием
        try (InputStream inputStream = DBHelper.class.getResourceAsStream(resourcePath)) {
            // Проверяет условие inputStream == null
            if (inputStream == null) {
                // Передаёт ошибку операции loadProperties вызывающему коду
                throw new IllegalStateException("Ресурс не найден: " + resourcePath);
            }
            // Вызывает load у properties в операции loadProperties
            properties.load(inputStream);
            // Связывает операцию loadProperties с выводом SLF4J по настройкам logback.xml
            logger.info("Загружен файл конфигурации {}", resourcePath);
            // Возвращает properties из loadProperties
            return properties;
        // Перехватывает ошибку loadProperties для обработки и записи в журнал
        } catch (IOException exception) {
            // Связывает операцию loadProperties с выводом SLF4J по настройкам logback.xml
            logger.error("Не удалось загрузить файл конфигурации {}", resourcePath, exception);
            // Передаёт ошибку операции loadProperties вызывающему коду
            throw new IllegalStateException("Ошибка загрузки " + resourcePath, exception);
        }
    }
}

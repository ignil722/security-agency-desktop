// Размещает класс в пакете com.securityagency.util
package com.securityagency.util;

// Подключает Logger для использования в DatabaseInitializer
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает BufferedReader для использования в DatabaseInitializer
import java.io.BufferedReader;
// Подключает IOException для использования в DatabaseInitializer
import java.io.IOException;
// Подключает InputStream для использования в DatabaseInitializer
import java.io.InputStream;
// Подключает InputStreamReader для использования в DatabaseInitializer
import java.io.InputStreamReader;
// Подключает StandardCharsets для использования в DatabaseInitializer
import java.nio.charset.StandardCharsets;
// Подключает Connection для использования в DatabaseInitializer
import java.sql.Connection;
// Подключает DatabaseMetaData для использования в DatabaseInitializer
import java.sql.DatabaseMetaData;
// Подключает SQLException для использования в DatabaseInitializer
import java.sql.SQLException;
// Подключает Statement для использования в DatabaseInitializer
import java.sql.Statement;
// Подключает Properties для использования в DatabaseInitializer
import java.util.Properties;
// Подключает Collectors для использования в DatabaseInitializer
import java.util.stream.Collectors;

/**
 * Создаёт структуру базы из SQL-скриптов и подготавливает начальные справочные данные.
 */
// Объявляет DatabaseInitializer. Связи: schema.sql, data.sql и DBHelper
public final class DatabaseInitializer {

    // Связывает операцию DatabaseInitializer с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(DatabaseInitializer.class);

    /**
     * Закрытый конструктор запрещает создавать экземпляры утилиты инициализации БД.
     */
    // Закрывает создание служебного класса извне
    private DatabaseInitializer() {
    }

    /**
     * Проверяет наличие таблиц и при необходимости создает структуру БД и тестовые данные.
     */
    // Проверяет схему и при необходимости выполняет SQL начальной загрузки
    public static void initializeDatabase() {
        // Если схема ещё не создана, выполняем SQL-скрипты структуры и начальных данных.
        // Заполняет properties на шаге initializeDatabase
        Properties properties = DBHelper.getProperties();
        // Заполняет schemaScript на шаге initializeDatabase
        String schemaScript = properties.getProperty("db.schema.script");
        // Заполняет dataScript на шаге initializeDatabase
        String dataScript = properties.getProperty("db.data.script");

        // Берёт JDBC-соединение из DBHelper для операции initializeDatabase
        try (Connection connection = DBHelper.getConnection()) {
            // Проверяет условие tableExists(connection, "CLIENT")
            if (tableExists(connection, "CLIENT")) {
                // Нормализует старые значения до кодов, используемых ReferenceData
                migrateReferenceData(connection);
                // Связывает операцию initializeDatabase с выводом SLF4J по настройкам logback.xml
                logger.info("База данных уже инициализирована");
                // Завершает метод без дальнейших действий
                return;
            }

            // Читает ресурс SQL и выполняет его команды через JDBC
            executeSqlScript(connection, schemaScript);
            // Читает ресурс SQL и выполняет его команды через JDBC
            executeSqlScript(connection, dataScript);
            // Нормализует старые значения до кодов, используемых ReferenceData
            migrateReferenceData(connection);
            // Связывает операцию initializeDatabase с выводом SLF4J по настройкам logback.xml
            logger.info("База данных успешно инициализирована тестовыми данными");
        // Перехватывает ошибку initializeDatabase для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию initializeDatabase с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка инициализации базы данных", exception);
            // Передаёт ошибку операции initializeDatabase вызывающему коду
            throw new IllegalStateException("Не удалось инициализировать БД", exception);
        }
    }

    /**
     * Проверяет существование таблицы в подключенной базе данных.
     *
     * @param connection активное соединение с БД
     * @param tableName имя таблицы
     * @return {@code true}, если таблица существует
     * @throws SQLException если не удалось получить метаданные
     */
    // Проверяет таблицу по имени через метаданные JDBC
    private static boolean tableExists(Connection connection, String tableName) throws SQLException {
        // Заполняет metaData на шаге tableExists
        DatabaseMetaData metaData = connection.getMetaData();
        // Открывает ресурс операции tableExists с автоматическим закрытием
        try (var resultSet = metaData.getTables(null, null, tableName, null)) {
            // Перемещает курсор JDBC к следующей строке
            return resultSet.next();
        }
    }

    /**
     * Выполняет SQL-скрипт из ресурсов приложения.
     *
     * @param connection активное соединение с БД
     * @param resourcePath путь к SQL-скрипту
     */
    // Читает ресурс SQL и выполняет его команды через JDBC
    private static void executeSqlScript(Connection connection, String resourcePath) {
        // Открывает ресурс операции executeSqlScript с автоматическим закрытием
        try (InputStream inputStream = DatabaseInitializer.class.getResourceAsStream(resourcePath)) {
            // Проверяет условие inputStream == null
            if (inputStream == null) {
                // Передаёт ошибку операции executeSqlScript вызывающему коду
                throw new IllegalStateException("SQL-скрипт не найден: " + resourcePath);
            }

            // Заполняет script на шаге executeSqlScript
            String script = readScript(inputStream);
            // Повторяет шаг операции executeSqlScript для элементов String sqlStatement : script.split(";")
            for (String sqlStatement : script.split(";")) {
                // Заполняет trimmedStatement на шаге executeSqlScript
                String trimmedStatement = sqlStatement.trim();
                // Проверяет условие trimmedStatement.isEmpty()
                if (trimmedStatement.isEmpty()) {
                    // Пропускает текущий элемент и переходит к следующему
                    continue;
                }
                // Открывает ресурс операции executeSqlScript с автоматическим закрытием
                try (Statement statement = connection.createStatement()) {
                    // Вызывает execute у statement в операции executeSqlScript
                    statement.execute(trimmedStatement);
                }
            }
            // Связывает операцию executeSqlScript с выводом SLF4J по настройкам logback.xml
            logger.info("Выполнен SQL-скрипт {}", resourcePath);
        // Перехватывает ошибку executeSqlScript для обработки и записи в журнал
        } catch (IOException | SQLException exception) {
            // Связывает операцию executeSqlScript с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка выполнения SQL-скрипта {}", resourcePath, exception);
            // Передаёт ошибку операции executeSqlScript вызывающему коду
            throw new IllegalStateException("Не удалось выполнить SQL-скрипт " + resourcePath, exception);
        }
    }

    /**
     * Переводит устаревшие текстовые справочные значения к кодам приложения.
     *
     * @param connection активное соединение с БД
     */
    // Заменяет старые русские значения на постоянные коды ReferenceData
    private static void migrateReferenceData(Connection connection) {
        // Заполняет updateStatements на шаге migrateReferenceData
        String[] updateStatements = {
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE contract SET status='ACTIVE' WHERE status='Активен'",
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE contract SET status='PREPARATION' WHERE status='Подготовка'",
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE contract SET status='SUSPENDED' WHERE status='Приостановлен'",
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE contract SET status='COMPLETED' WHERE status='Завершен'",
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE security_guard SET qualification_rank='SENIOR_SHIFT' WHERE qualification_rank='Старший смены'",
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE security_guard SET qualification_rank='PERSONAL_GUARD' WHERE qualification_rank='Личный охранник'",
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE security_guard SET qualification_rank='POST_GUARD' WHERE qualification_rank='Постовая охрана'",
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE security_guard SET qualification_rank='MOBILE_PATROL' WHERE qualification_rank='Мобильный патруль'",
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE facility SET security_level='BASIC' WHERE security_level='Базовый'",
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE facility SET security_level='MEDIUM' WHERE security_level='Средний'",
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE facility SET security_level='HIGH' WHERE security_level='Высокий'",
                // Передаёт строковое значение в migrateReferenceData
                "UPDATE facility SET security_level='STRATEGIC' WHERE security_level='Стратегический'"
        };

        // Повторяет шаг операции migrateReferenceData для элементов String sql : updateStatements
        for (String sql : updateStatements) {
            // Открывает ресурс операции migrateReferenceData с автоматическим закрытием
            try (Statement statement = connection.createStatement()) {
                // Вызывает executeUpdate у statement в операции migrateReferenceData
                statement.executeUpdate(sql);
            // Перехватывает ошибку migrateReferenceData для обработки и записи в журнал
            } catch (SQLException exception) {
                // Связывает операцию migrateReferenceData с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка миграции справочных данных", exception);
                // Передаёт ошибку операции migrateReferenceData вызывающему коду
                throw new IllegalStateException("Не удалось выполнить миграцию справочных данных", exception);
            }
        }
        // Связывает операцию migrateReferenceData с выводом SLF4J по настройкам logback.xml
        logger.info("Проверка миграции справочных данных завершена");
    }

    /**
     * Считывает содержимое SQL-скрипта и удаляет строковые комментарии.
     *
     * @param inputStream поток чтения ресурса
     * @return текст SQL-скрипта
     * @throws IOException если не удалось прочитать ресурс
     */
    // Читает SQL в UTF-8 и пропускает строки комментариев
    private static String readScript(InputStream inputStream) throws IOException {
        // Открывает ресурс операции readScript с автоматическим закрытием
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            // Возвращает reader.lines() из readScript
            return reader.lines()
                    // Продолжает преобразование filter в readScript
                    .filter(line -> !line.trim().startsWith("--"))
                    // Продолжает преобразование collect в readScript
                    .collect(Collectors.joining(System.lineSeparator()));
        }
    }
}

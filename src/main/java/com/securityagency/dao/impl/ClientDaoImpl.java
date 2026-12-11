// Размещает класс в пакете com.securityagency.dao.impl
package com.securityagency.dao.impl;

// Подключает ClientDao для использования в ClientDaoImpl
import com.securityagency.dao.ClientDao;
// Подключает Client для использования в ClientDaoImpl
import com.securityagency.model.Client;
// Подключает DBHelper для связи с config.properties и JDBC
import com.securityagency.util.DBHelper;
// Подключает StatementProvider для связи с statements.properties и DAO
import com.securityagency.util.StatementProvider;
// Подключает Logger для использования в ClientDaoImpl
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает Connection для использования в ClientDaoImpl
import java.sql.Connection;
// Подключает PreparedStatement для использования в ClientDaoImpl
import java.sql.PreparedStatement;
// Подключает ResultSet для использования в ClientDaoImpl
import java.sql.ResultSet;
// Подключает SQLException для использования в ClientDaoImpl
import java.sql.SQLException;
// Подключает ArrayList для использования в ClientDaoImpl
import java.util.ArrayList;
// Подключает Collection для использования в ClientDaoImpl
import java.util.Collection;
// Подключает List для использования в ClientDaoImpl
import java.util.List;

/**
 * Выполняет SQL-запросы к таблице клиентов и преобразует строки базы в объекты Client.
 */
// Объявляет ClientDaoImpl. Связи: JDBC, StatementProvider и таблица client
public class ClientDaoImpl implements ClientDao {

    // Связывает операцию ClientDaoImpl с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(ClientDaoImpl.class);

    /**
     * Ищет клиента по идентификатору и возвращает его, если запись есть в базе.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Читает запись по ключу из JDBC или возвращает null
    public Client findById(Long id) {
        // Берёт запрос client.findById из statements.properties
        String sql = StatementProvider.getSql("client.findById");
        // Берёт JDBC-соединение из DBHelper для операции findById
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql)) {
            // Передаёт Long в позицию 1 запроса findById из id
            statement.setLong(1, id);
            // Выполняет SELECT и читает строки через ResultSet
            try (ResultSet resultSet = statement.executeQuery()) {
                // Перемещает курсор JDBC к следующей строке
                if (resultSet.next()) {
                    // Связывает операцию findById с выводом SLF4J по настройкам logback.xml
                    logger.info("Клиент с id={} найден", id);
                    // Передаёт управление mapRow в этом классе
                    return mapRow(resultSet);
                }
            }
        // Перехватывает ошибку findById для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию findById с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка поиска клиента по id={}", id, exception);
            // Передаёт ошибку операции findById вызывающему коду
            throw new IllegalStateException("Ошибка поиска клиента по идентификатору", exception);
        }
        // Возвращает отсутствие результата вызывающему коду
        return null;
    }

    /**
     * Загружает все записи типа «клиента» из базы данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Читает записи через SELECT из statements.properties
    public Collection<Client> findAll() {
        // Берёт запрос client.findAll из statements.properties
        String sql = StatementProvider.getSql("client.findAll");
        // Заполняет clients на шаге findAll
        List<Client> clients = new ArrayList<>();
        // Берёт JDBC-соединение из DBHelper для операции findAll
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql);
             // Выполняет SELECT и читает строки через ResultSet
             ResultSet resultSet = statement.executeQuery()) {
            // Перемещает курсор JDBC к следующей строке
            while (resultSet.next()) {
                // Вызывает add у clients в операции findAll
                clients.add(mapRow(resultSet));
            }
            // Связывает операцию findAll с выводом SLF4J по настройкам logback.xml
            logger.info("Получено {} клиентов", clients.size());
        // Перехватывает ошибку findAll для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию findAll с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка получения списка клиентов", exception);
            // Передаёт ошибку операции findAll вызывающему коду
            throw new IllegalStateException("Ошибка получения списка клиентов", exception);
        }
        // Возвращает clients из findAll
        return clients;
    }

    /**
     * Добавляет нового клиента в базу и возвращает запись с присвоенным идентификатором.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Добавляет запись через INSERT и считывает новый ключ
    public Client save(Client entity) {
        // Берёт запрос client.insert из statements.properties
        String sql = StatementProvider.getSql("client.insert");
        // Берёт JDBC-соединение из DBHelper для операции save
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC с возвратом сгенерированного id
             PreparedStatement statement = connection.prepareStatement(sql, new String[]{"id"})) {
            // Передаёт String в позицию 1 запроса save из entity.getFirstName(
            statement.setString(1, entity.getFirstName());
            // Передаёт String в позицию 2 запроса save из entity.getLastName(
            statement.setString(2, entity.getLastName());
            // Передаёт String в позицию 3 запроса save из entity.getPhone(
            statement.setString(3, entity.getPhone());
            // Передаёт String в позицию 4 запроса save из entity.getEmail(
            statement.setString(4, entity.getEmail());
            // Передаёт JDBC изменение INSERT, UPDATE или DELETE
            statement.executeUpdate();
            // Читает ключ, который H2 присвоила новой записи
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                // Перемещает курсор JDBC к следующей строке
                if (generatedKeys.next()) {
                    // Вызывает setId у entity в операции save
                    entity.setId(generatedKeys.getLong(1));
                }
            }
            // Связывает операцию save с выводом SLF4J по настройкам logback.xml
            logger.info("Клиент сохранен, id={}", entity.getId());
            // Возвращает entity из save
            return entity;
        // Перехватывает ошибку save для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию save с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка сохранения клиента", exception);
            // Передаёт ошибку операции save вызывающему коду
            throw new IllegalStateException("Ошибка сохранения клиента", exception);
        }
    }

    /**
     * Сохраняет изменения существующего клиента в базе данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт изменения существующей строки в UPDATE
    public Client update(Client entity) {
        // Берёт запрос client.update из statements.properties
        String sql = StatementProvider.getSql("client.update");
        // Берёт JDBC-соединение из DBHelper для операции update
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql)) {
            // Передаёт String в позицию 1 запроса update из entity.getFirstName(
            statement.setString(1, entity.getFirstName());
            // Передаёт String в позицию 2 запроса update из entity.getLastName(
            statement.setString(2, entity.getLastName());
            // Передаёт String в позицию 3 запроса update из entity.getPhone(
            statement.setString(3, entity.getPhone());
            // Передаёт String в позицию 4 запроса update из entity.getEmail(
            statement.setString(4, entity.getEmail());
            // Передаёт Long в позицию 5 запроса update из entity.getId(
            statement.setLong(5, entity.getId());
            // Передаёт JDBC изменение INSERT, UPDATE или DELETE
            statement.executeUpdate();
            // Связывает операцию update с выводом SLF4J по настройкам logback.xml
            logger.info("Клиент обновлен, id={}", entity.getId());
            // Возвращает entity из update
            return entity;
        // Перехватывает ошибку update для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию update с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка обновления клиента с id={}", entity.getId(), exception);
            // Передаёт ошибку операции update вызывающему коду
            throw new IllegalStateException("Ошибка обновления клиента", exception);
        }
    }

    /**
     * Удаляет переданную запись «клиента» из базы данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт удаление сущности операции по идентификатору
    public void delete(Client entity) {
        // Проверяет условие entity != null && entity.getId() != null
        if (entity != null && entity.getId() != null) {
            // Передаёт управление deleteById в этом классе
            deleteById(entity.getId());
        }
    }

    /**
     * Удаляет запись «клиента» по идентификатору.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Удаляет строку по ключу через DELETE
    public void deleteById(Long id) {
        // Берёт запрос client.delete из statements.properties
        String sql = StatementProvider.getSql("client.delete");
        // Берёт JDBC-соединение из DBHelper для операции deleteById
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql)) {
            // Передаёт Long в позицию 1 запроса deleteById из id
            statement.setLong(1, id);
            // Передаёт JDBC изменение INSERT, UPDATE или DELETE
            statement.executeUpdate();
            // Связывает операцию deleteById с выводом SLF4J по настройкам logback.xml
            logger.info("Клиент удален, id={}", id);
        // Перехватывает ошибку deleteById для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию deleteById с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка удаления клиента с id={}", id, exception);
            // Передаёт ошибку операции deleteById вызывающему коду
            throw new IllegalStateException("Ошибка удаления клиента", exception);
        }
    }

    /**
     * Преобразует строку результата запроса в объект клиента.
     *
     * @param resultSet результирующий набор JDBC
     * @return объект клиента
     * @throws SQLException если произошла ошибка чтения полей
     */
    // Преобразует результат JDBC в модель (mapRow)
    private Client mapRow(ResultSet resultSet) throws SQLException {
        // Передаёт управление Client в этом классе
        return new Client(
                // Извлекает id из строки JDBC для модели
                resultSet.getLong("id"),
                // Извлекает first_name из строки JDBC для модели
                resultSet.getString("first_name"),
                // Извлекает last_name из строки JDBC для модели
                resultSet.getString("last_name"),
                // Извлекает phone из строки JDBC для модели
                resultSet.getString("phone"),
                // Извлекает email из строки JDBC для модели
                resultSet.getString("email")
        );
    }
}

// Размещает класс в пакете com.securityagency.dao.impl
package com.securityagency.dao.impl;

// Подключает FacilityDao для использования в FacilityDaoImpl
import com.securityagency.dao.FacilityDao;
// Подключает Facility для использования в FacilityDaoImpl
import com.securityagency.model.Facility;
// Подключает DBHelper для связи с config.properties и JDBC
import com.securityagency.util.DBHelper;
// Подключает StatementProvider для связи с statements.properties и DAO
import com.securityagency.util.StatementProvider;
// Подключает Logger для использования в FacilityDaoImpl
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает Connection для использования в FacilityDaoImpl
import java.sql.Connection;
// Подключает PreparedStatement для использования в FacilityDaoImpl
import java.sql.PreparedStatement;
// Подключает ResultSet для использования в FacilityDaoImpl
import java.sql.ResultSet;
// Подключает SQLException для использования в FacilityDaoImpl
import java.sql.SQLException;
// Подключает ArrayList для использования в FacilityDaoImpl
import java.util.ArrayList;
// Подключает Collection для использования в FacilityDaoImpl
import java.util.Collection;
// Подключает List для использования в FacilityDaoImpl
import java.util.List;

/**
 * Выполняет SQL-запросы к объектам охраны и преобразует строки базы в объекты Facility.
 */
// Объявляет FacilityDaoImpl. Связи: JDBC, StatementProvider и таблица facility
public class FacilityDaoImpl implements FacilityDao {

    // Связывает операцию FacilityDaoImpl с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(FacilityDaoImpl.class);

    /**
     * Ищет объект охраны по идентификатору и возвращает его, если запись есть в базе.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Читает запись по ключу из JDBC или возвращает null
    public Facility findById(Long id) {
        // Берёт запрос facility.findById из statements.properties
        String sql = StatementProvider.getSql("facility.findById");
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
                    logger.info("Объект охраны с id={} найден", id);
                    // Передаёт управление mapRow в этом классе
                    return mapRow(resultSet);
                }
            }
        // Перехватывает ошибку findById для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию findById с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка поиска объекта по id={}", id, exception);
            // Передаёт ошибку операции findById вызывающему коду
            throw new IllegalStateException("Ошибка поиска объекта по идентификатору", exception);
        }
        // Возвращает отсутствие результата вызывающему коду
        return null;
    }

    /**
     * Загружает все записи типа «объект охраны» из базы данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Читает записи через SELECT из statements.properties
    public Collection<Facility> findAll() {
        // Берёт запрос facility.findAll из statements.properties
        String sql = StatementProvider.getSql("facility.findAll");
        // Заполняет facilities на шаге findAll
        List<Facility> facilities = new ArrayList<>();
        // Берёт JDBC-соединение из DBHelper для операции findAll
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql);
             // Выполняет SELECT и читает строки через ResultSet
             ResultSet resultSet = statement.executeQuery()) {
            // Перемещает курсор JDBC к следующей строке
            while (resultSet.next()) {
                // Вызывает add у facilities в операции findAll
                facilities.add(mapRow(resultSet));
            }
            // Связывает операцию findAll с выводом SLF4J по настройкам logback.xml
            logger.info("Получено {} объектов охраны", facilities.size());
        // Перехватывает ошибку findAll для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию findAll с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка получения списка объектов", exception);
            // Передаёт ошибку операции findAll вызывающему коду
            throw new IllegalStateException("Ошибка получения списка объектов", exception);
        }
        // Возвращает facilities из findAll
        return facilities;
    }

    /**
     * Добавляет нового объект охраны в базу и возвращает запись с присвоенным идентификатором.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Добавляет запись через INSERT и считывает новый ключ
    public Facility save(Facility entity) {
        // Берёт запрос facility.insert из statements.properties
        String sql = StatementProvider.getSql("facility.insert");
        // Берёт JDBC-соединение из DBHelper для операции save
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC с возвратом сгенерированного id
             PreparedStatement statement = connection.prepareStatement(sql, new String[]{"id"})) {
            // Передаёт String в позицию 1 запроса save из entity.getTitle(
            statement.setString(1, entity.getTitle());
            // Передаёт String в позицию 2 запроса save из entity.getAddress(
            statement.setString(2, entity.getAddress());
            // Передаёт String в позицию 3 запроса save из entity.getSecurityLevel(
            statement.setString(3, entity.getSecurityLevel());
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
            logger.info("Объект охраны сохранен, id={}", entity.getId());
            // Возвращает entity из save
            return entity;
        // Перехватывает ошибку save для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию save с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка сохранения объекта охраны", exception);
            // Передаёт ошибку операции save вызывающему коду
            throw new IllegalStateException("Ошибка сохранения объекта охраны", exception);
        }
    }

    /**
     * Сохраняет изменения существующего объект охраны в базе данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт изменения существующей строки в UPDATE
    public Facility update(Facility entity) {
        // Берёт запрос facility.update из statements.properties
        String sql = StatementProvider.getSql("facility.update");
        // Берёт JDBC-соединение из DBHelper для операции update
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql)) {
            // Передаёт String в позицию 1 запроса update из entity.getTitle(
            statement.setString(1, entity.getTitle());
            // Передаёт String в позицию 2 запроса update из entity.getAddress(
            statement.setString(2, entity.getAddress());
            // Передаёт String в позицию 3 запроса update из entity.getSecurityLevel(
            statement.setString(3, entity.getSecurityLevel());
            // Передаёт Long в позицию 4 запроса update из entity.getId(
            statement.setLong(4, entity.getId());
            // Передаёт JDBC изменение INSERT, UPDATE или DELETE
            statement.executeUpdate();
            // Связывает операцию update с выводом SLF4J по настройкам logback.xml
            logger.info("Объект охраны обновлен, id={}", entity.getId());
            // Возвращает entity из update
            return entity;
        // Перехватывает ошибку update для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию update с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка обновления объекта с id={}", entity.getId(), exception);
            // Передаёт ошибку операции update вызывающему коду
            throw new IllegalStateException("Ошибка обновления объекта охраны", exception);
        }
    }

    /**
     * Удаляет переданную запись «объект охраны» из базы данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт удаление сущности операции по идентификатору
    public void delete(Facility entity) {
        // Проверяет условие entity != null && entity.getId() != null
        if (entity != null && entity.getId() != null) {
            // Передаёт управление deleteById в этом классе
            deleteById(entity.getId());
        }
    }

    /**
     * Удаляет запись «объект охраны» по идентификатору.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Удаляет строку по ключу через DELETE
    public void deleteById(Long id) {
        // Берёт запрос facility.delete из statements.properties
        String sql = StatementProvider.getSql("facility.delete");
        // Берёт JDBC-соединение из DBHelper для операции deleteById
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql)) {
            // Передаёт Long в позицию 1 запроса deleteById из id
            statement.setLong(1, id);
            // Передаёт JDBC изменение INSERT, UPDATE или DELETE
            statement.executeUpdate();
            // Связывает операцию deleteById с выводом SLF4J по настройкам logback.xml
            logger.info("Объект охраны удален, id={}", id);
        // Перехватывает ошибку deleteById для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию deleteById с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка удаления объекта с id={}", id, exception);
            // Передаёт ошибку операции deleteById вызывающему коду
            throw new IllegalStateException("Ошибка удаления объекта охраны", exception);
        }
    }

    /**
     * Преобразует строку результата запроса в объект охраны.
     *
     * @param resultSet результирующий набор JDBC
     * @return объект охраны
     * @throws SQLException если произошла ошибка чтения полей
     */
    // Преобразует результат JDBC в модель (mapRow)
    private Facility mapRow(ResultSet resultSet) throws SQLException {
        // Передаёт управление Facility в этом классе
        return new Facility(
                // Извлекает id из строки JDBC для модели
                resultSet.getLong("id"),
                // Извлекает title из строки JDBC для модели
                resultSet.getString("title"),
                // Извлекает address из строки JDBC для модели
                resultSet.getString("address"),
                // Извлекает security_level из строки JDBC для модели
                resultSet.getString("security_level")
        );
    }
}

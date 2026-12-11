// Размещает класс в пакете com.securityagency.dao.impl
package com.securityagency.dao.impl;

// Подключает GuardDao для использования в GuardDaoImpl
import com.securityagency.dao.GuardDao;
// Подключает Guard для использования в GuardDaoImpl
import com.securityagency.model.Guard;
// Подключает DBHelper для связи с config.properties и JDBC
import com.securityagency.util.DBHelper;
// Подключает StatementProvider для связи с statements.properties и DAO
import com.securityagency.util.StatementProvider;
// Подключает Logger для использования в GuardDaoImpl
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает Connection для использования в GuardDaoImpl
import java.sql.Connection;
// Подключает PreparedStatement для использования в GuardDaoImpl
import java.sql.PreparedStatement;
// Подключает ResultSet для использования в GuardDaoImpl
import java.sql.ResultSet;
// Подключает SQLException для использования в GuardDaoImpl
import java.sql.SQLException;
// Подключает ArrayList для использования в GuardDaoImpl
import java.util.ArrayList;
// Подключает Collection для использования в GuardDaoImpl
import java.util.Collection;
// Подключает List для использования в GuardDaoImpl
import java.util.List;

/**
 * Выполняет SQL-запросы к сотрудникам охраны и преобразует строки базы в объекты Guard.
 */
// Объявляет GuardDaoImpl. Связи: JDBC, StatementProvider и таблица security_guard
public class GuardDaoImpl implements GuardDao {

    // Связывает операцию GuardDaoImpl с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(GuardDaoImpl.class);

    /**
     * Ищет сотрудника охраны по идентификатору и возвращает его, если запись есть в базе.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Читает запись по ключу из JDBC или возвращает null
    public Guard findById(Long id) {
        // Берёт запрос guard.findById из statements.properties
        String sql = StatementProvider.getSql("guard.findById");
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
                    logger.info("Охранник с id={} найден", id);
                    // Передаёт управление mapRow в этом классе
                    return mapRow(resultSet);
                }
            }
        // Перехватывает ошибку findById для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию findById с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка поиска охранника по id={}", id, exception);
            // Передаёт ошибку операции findById вызывающему коду
            throw new IllegalStateException("Ошибка поиска охранника по идентификатору", exception);
        }
        // Возвращает отсутствие результата вызывающему коду
        return null;
    }

    /**
     * Загружает все записи типа «сотрудника охраны» из базы данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Читает записи через SELECT из statements.properties
    public Collection<Guard> findAll() {
        // Берёт запрос guard.findAll из statements.properties
        String sql = StatementProvider.getSql("guard.findAll");
        // Заполняет guards на шаге findAll
        List<Guard> guards = new ArrayList<>();
        // Берёт JDBC-соединение из DBHelper для операции findAll
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql);
             // Выполняет SELECT и читает строки через ResultSet
             ResultSet resultSet = statement.executeQuery()) {
            // Перемещает курсор JDBC к следующей строке
            while (resultSet.next()) {
                // Вызывает add у guards в операции findAll
                guards.add(mapRow(resultSet));
            }
            // Связывает операцию findAll с выводом SLF4J по настройкам logback.xml
            logger.info("Получено {} охранников", guards.size());
        // Перехватывает ошибку findAll для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию findAll с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка получения списка охранников", exception);
            // Передаёт ошибку операции findAll вызывающему коду
            throw new IllegalStateException("Ошибка получения списка охранников", exception);
        }
        // Возвращает guards из findAll
        return guards;
    }

    /**
     * Добавляет нового сотрудника охраны в базу и возвращает запись с присвоенным идентификатором.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Добавляет запись через INSERT и считывает новый ключ
    public Guard save(Guard entity) {
        // Берёт запрос guard.insert из statements.properties
        String sql = StatementProvider.getSql("guard.insert");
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
            // Передаёт String в позицию 4 запроса save из entity.getQualificationRank(
            statement.setString(4, entity.getQualificationRank());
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
            logger.info("Охранник сохранен, id={}", entity.getId());
            // Возвращает entity из save
            return entity;
        // Перехватывает ошибку save для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию save с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка сохранения охранника", exception);
            // Передаёт ошибку операции save вызывающему коду
            throw new IllegalStateException("Ошибка сохранения охранника", exception);
        }
    }

    /**
     * Сохраняет изменения существующего сотрудника охраны в базе данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт изменения существующей строки в UPDATE
    public Guard update(Guard entity) {
        // Берёт запрос guard.update из statements.properties
        String sql = StatementProvider.getSql("guard.update");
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
            // Передаёт String в позицию 4 запроса update из entity.getQualificationRank(
            statement.setString(4, entity.getQualificationRank());
            // Передаёт Long в позицию 5 запроса update из entity.getId(
            statement.setLong(5, entity.getId());
            // Передаёт JDBC изменение INSERT, UPDATE или DELETE
            statement.executeUpdate();
            // Связывает операцию update с выводом SLF4J по настройкам logback.xml
            logger.info("Охранник обновлен, id={}", entity.getId());
            // Возвращает entity из update
            return entity;
        // Перехватывает ошибку update для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию update с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка обновления охранника с id={}", entity.getId(), exception);
            // Передаёт ошибку операции update вызывающему коду
            throw new IllegalStateException("Ошибка обновления охранника", exception);
        }
    }

    /**
     * Удаляет переданную запись «сотрудника охраны» из базы данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт удаление сущности операции по идентификатору
    public void delete(Guard entity) {
        // Проверяет условие entity != null && entity.getId() != null
        if (entity != null && entity.getId() != null) {
            // Передаёт управление deleteById в этом классе
            deleteById(entity.getId());
        }
    }

    /**
     * Удаляет запись «сотрудника охраны» по идентификатору.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Удаляет строку по ключу через DELETE
    public void deleteById(Long id) {
        // Берёт запрос guard.delete из statements.properties
        String sql = StatementProvider.getSql("guard.delete");
        // Берёт JDBC-соединение из DBHelper для операции deleteById
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql)) {
            // Передаёт Long в позицию 1 запроса deleteById из id
            statement.setLong(1, id);
            // Передаёт JDBC изменение INSERT, UPDATE или DELETE
            statement.executeUpdate();
            // Связывает операцию deleteById с выводом SLF4J по настройкам logback.xml
            logger.info("Охранник удален, id={}", id);
        // Перехватывает ошибку deleteById для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию deleteById с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка удаления охранника с id={}", id, exception);
            // Передаёт ошибку операции deleteById вызывающему коду
            throw new IllegalStateException("Ошибка удаления охранника", exception);
        }
    }

    /**
     * Преобразует строку результата запроса в объект охранника.
     *
     * @param resultSet результирующий набор JDBC
     * @return объект охранника
     * @throws SQLException если произошла ошибка чтения полей
     */
    // Преобразует результат JDBC в модель (mapRow)
    private Guard mapRow(ResultSet resultSet) throws SQLException {
        // Передаёт управление Guard в этом классе
        return new Guard(
                // Извлекает id из строки JDBC для модели
                resultSet.getLong("id"),
                // Извлекает first_name из строки JDBC для модели
                resultSet.getString("first_name"),
                // Извлекает last_name из строки JDBC для модели
                resultSet.getString("last_name"),
                // Извлекает phone из строки JDBC для модели
                resultSet.getString("phone"),
                // Извлекает qualification_rank из строки JDBC для модели
                resultSet.getString("qualification_rank")
        );
    }
}

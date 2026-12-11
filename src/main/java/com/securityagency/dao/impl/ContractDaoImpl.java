// Размещает класс в пакете com.securityagency.dao.impl
package com.securityagency.dao.impl;

// Подключает ContractDao для использования в ContractDaoImpl
import com.securityagency.dao.ContractDao;
// Подключает ContractDetails для связи с ContractDaoImpl и таблица договоров
import com.securityagency.dto.ContractDetails;
// Подключает Contract для использования в ContractDaoImpl
import com.securityagency.model.Contract;
// Подключает DBHelper для связи с config.properties и JDBC
import com.securityagency.util.DBHelper;
// Подключает StatementProvider для связи с statements.properties и DAO
import com.securityagency.util.StatementProvider;
// Подключает Logger для использования в ContractDaoImpl
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает Connection для использования в ContractDaoImpl
import java.sql.Connection;
// Подключает Date для использования в ContractDaoImpl
import java.sql.Date;
// Подключает PreparedStatement для использования в ContractDaoImpl
import java.sql.PreparedStatement;
// Подключает ResultSet для использования в ContractDaoImpl
import java.sql.ResultSet;
// Подключает SQLException для использования в ContractDaoImpl
import java.sql.SQLException;
// Подключает ArrayList для использования в ContractDaoImpl
import java.util.ArrayList;
// Подключает Collection для использования в ContractDaoImpl
import java.util.Collection;
// Подключает List для использования в ContractDaoImpl
import java.util.List;

/**
 * Выполняет SQL-запросы к договорам и собирает для таблицы данные связанных клиентов, сотрудников и объектов.
 */
// Объявляет ContractDaoImpl. Связи: JDBC, StatementProvider и таблица contract
public class ContractDaoImpl implements ContractDao {

    // Связывает операцию ContractDaoImpl с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(ContractDaoImpl.class);

    /**
     * Ищет договор по идентификатору и возвращает его, если запись есть в базе.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Читает запись по ключу из JDBC или возвращает null
    public Contract findById(Long id) {
        // Берёт запрос contract.findById из statements.properties
        String sql = StatementProvider.getSql("contract.findById");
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
                    logger.info("Договор с id={} найден", id);
                    // Передаёт управление mapContract в этом классе
                    return mapContract(resultSet);
                }
            }
        // Перехватывает ошибку findById для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию findById с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка поиска договора по id={}", id, exception);
            // Передаёт ошибку операции findById вызывающему коду
            throw new IllegalStateException("Ошибка поиска договора по идентификатору", exception);
        }
        // Возвращает отсутствие результата вызывающему коду
        return null;
    }

    /**
     * Загружает все записи типа «договор» из базы данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Читает записи через SELECT из statements.properties
    public Collection<Contract> findAll() {
        // Берёт запрос contract.findAll из statements.properties
        String sql = StatementProvider.getSql("contract.findAll");
        // Заполняет contracts на шаге findAll
        List<Contract> contracts = new ArrayList<>();
        // Берёт JDBC-соединение из DBHelper для операции findAll
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql);
             // Выполняет SELECT и читает строки через ResultSet
             ResultSet resultSet = statement.executeQuery()) {
            // Перемещает курсор JDBC к следующей строке
            while (resultSet.next()) {
                // Вызывает add у contracts в операции findAll
                contracts.add(mapContract(resultSet));
            }
            // Связывает операцию findAll с выводом SLF4J по настройкам logback.xml
            logger.info("Получено {} договоров", contracts.size());
        // Перехватывает ошибку findAll для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию findAll с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка получения списка договоров", exception);
            // Передаёт ошибку операции findAll вызывающему коду
            throw new IllegalStateException("Ошибка получения списка договоров", exception);
        }
        // Возвращает contracts из findAll
        return contracts;
    }

    /**
     * Добавляет нового договор в базу и возвращает запись с присвоенным идентификатором.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Добавляет запись через INSERT и считывает новый ключ
    public Contract save(Contract entity) {
        // Берёт запрос contract.insert из statements.properties
        String sql = StatementProvider.getSql("contract.insert");
        // Берёт JDBC-соединение из DBHelper для операции save
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC с возвратом сгенерированного id
             PreparedStatement statement = connection.prepareStatement(sql, new String[]{"id"})) {
            // Передаёт управление fillContractStatement в этом классе
            fillContractStatement(entity, statement);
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
            logger.info("Договор сохранен, id={}", entity.getId());
            // Возвращает entity из save
            return entity;
        // Перехватывает ошибку save для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию save с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка сохранения договора", exception);
            // Передаёт ошибку операции save вызывающему коду
            throw new IllegalStateException("Ошибка сохранения договора", exception);
        }
    }

    /**
     * Сохраняет изменения существующего договор в базе данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт изменения существующей строки в UPDATE
    public Contract update(Contract entity) {
        // Берёт запрос contract.update из statements.properties
        String sql = StatementProvider.getSql("contract.update");
        // Берёт JDBC-соединение из DBHelper для операции update
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql)) {
            // Передаёт управление fillContractStatement в этом классе
            fillContractStatement(entity, statement);
            // Передаёт Long в позицию 8 запроса update из entity.getId(
            statement.setLong(8, entity.getId());
            // Передаёт JDBC изменение INSERT, UPDATE или DELETE
            statement.executeUpdate();
            // Связывает операцию update с выводом SLF4J по настройкам logback.xml
            logger.info("Договор обновлен, id={}", entity.getId());
            // Возвращает entity из update
            return entity;
        // Перехватывает ошибку update для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию update с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка обновления договора с id={}", entity.getId(), exception);
            // Передаёт ошибку операции update вызывающему коду
            throw new IllegalStateException("Ошибка обновления договора", exception);
        }
    }

    /**
     * Удаляет переданную запись «договор» из базы данных.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт удаление сущности операции по идентификатору
    public void delete(Contract entity) {
        // Проверяет условие entity != null && entity.getId() != null
        if (entity != null && entity.getId() != null) {
            // Передаёт управление deleteById в этом классе
            deleteById(entity.getId());
        }
    }

    /**
     * Удаляет запись «договор» по идентификатору.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Удаляет строку по ключу через DELETE
    public void deleteById(Long id) {
        // Берёт запрос contract.delete из statements.properties
        String sql = StatementProvider.getSql("contract.delete");
        // Берёт JDBC-соединение из DBHelper для операции deleteById
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql)) {
            // Передаёт Long в позицию 1 запроса deleteById из id
            statement.setLong(1, id);
            // Передаёт JDBC изменение INSERT, UPDATE или DELETE
            statement.executeUpdate();
            // Связывает операцию deleteById с выводом SLF4J по настройкам logback.xml
            logger.info("Договор удален, id={}", id);
        // Перехватывает ошибку deleteById для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию deleteById с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка удаления договора с id={}", id, exception);
            // Передаёт ошибку операции deleteById вызывающему коду
            throw new IllegalStateException("Ошибка удаления договора", exception);
        }
    }

    /**
     * Возвращает договоры вместе с именами клиента и сотрудника и названием объекта.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Собирает строки ContractDetails через соединение таблиц
    public Collection<ContractDetails> findDetailedContracts() {
        // Берёт запрос contract.findDetailed из statements.properties
        String sql = StatementProvider.getSql("contract.findDetailed");
        // Заполняет contracts на шаге findDetailedContracts
        List<ContractDetails> contracts = new ArrayList<>();
        // Берёт JDBC-соединение из DBHelper для операции findDetailedContracts
        try (Connection connection = DBHelper.getConnection();
             // Готовит SQL в JDBC для привязки значений
             PreparedStatement statement = connection.prepareStatement(sql);
             // Выполняет SELECT и читает строки через ResultSet
             ResultSet resultSet = statement.executeQuery()) {
            // Перемещает курсор JDBC к следующей строке
            while (resultSet.next()) {
                // Вызывает add у contracts в операции findDetailedContracts
                contracts.add(new ContractDetails(
                        // Извлекает id из строки JDBC для модели
                        resultSet.getLong("id"),
                        // Извлекает client_last_name из строки JDBC для модели
                        resultSet.getString("client_last_name") + " " + resultSet.getString("client_first_name"),
                        // Извлекает guard_last_name из строки JDBC для модели
                        resultSet.getString("guard_last_name") + " " + resultSet.getString("guard_first_name"),
                        // Извлекает facility_title из строки JDBC для модели
                        resultSet.getString("facility_title"),
                        // Извлекает start_date из строки JDBC для модели
                        toLocalDate(resultSet.getDate("start_date")),
                        // Извлекает end_date из строки JDBC для модели
                        toLocalDate(resultSet.getDate("end_date")),
                        // Извлекает monthly_fee из строки JDBC для модели
                        resultSet.getBigDecimal("monthly_fee"),
                        // Извлекает status из строки JDBC для модели
                        resultSet.getString("status")
                ));
            }
            // Связывает операцию findDetailedContracts с выводом SLF4J по настройкам logback.xml
            logger.info("Получено {} расширенных записей договоров", contracts.size());
        // Перехватывает ошибку findDetailedContracts для обработки и записи в журнал
        } catch (SQLException exception) {
            // Связывает операцию findDetailedContracts с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка выполнения INNER JOIN для договоров", exception);
            // Передаёт ошибку операции findDetailedContracts вызывающему коду
            throw new IllegalStateException("Ошибка получения расширенного списка договоров", exception);
        }
        // Возвращает contracts из findDetailedContracts
        return contracts;
    }

    /**
     * Преобразует строку результата запроса в модель договора.
     *
     * @param resultSet результирующий набор JDBC
     * @return объект договора
     * @throws SQLException если произошла ошибка чтения полей
     */
    // Преобразует результат JDBC в модель (mapContract)
    private Contract mapContract(ResultSet resultSet) throws SQLException {
        // Передаёт управление Contract в этом классе
        return new Contract(
                // Извлекает id из строки JDBC для модели
                resultSet.getLong("id"),
                // Извлекает client_id из строки JDBC для модели
                resultSet.getLong("client_id"),
                // Извлекает guard_id из строки JDBC для модели
                resultSet.getLong("guard_id"),
                // Извлекает facility_id из строки JDBC для модели
                resultSet.getLong("facility_id"),
                // Извлекает start_date из строки JDBC для модели
                toLocalDate(resultSet.getDate("start_date")),
                // Извлекает end_date из строки JDBC для модели
                toLocalDate(resultSet.getDate("end_date")),
                // Извлекает monthly_fee из строки JDBC для модели
                resultSet.getBigDecimal("monthly_fee"),
                // Извлекает status из строки JDBC для модели
                resultSet.getString("status")
        );
    }

    /**
     * Заполняет параметры PreparedStatement данными договора.
     *
     * @param entity объект договора
     * @param statement подготовленный SQL-запрос
     * @throws SQLException если произошла ошибка установки параметров
     */
    // Заполняет параметры SQL из модели (fillContractStatement)
    private void fillContractStatement(Contract entity, PreparedStatement statement) throws SQLException {
        // Передаёт Long в позицию 1 запроса fillContractStatement из entity.getClientId(
        statement.setLong(1, entity.getClientId());
        // Передаёт Long в позицию 2 запроса fillContractStatement из entity.getGuardId(
        statement.setLong(2, entity.getGuardId());
        // Передаёт Long в позицию 3 запроса fillContractStatement из entity.getFacilityId(
        statement.setLong(3, entity.getFacilityId());
        // Передаёт Date в позицию 4 запроса fillContractStatement из Date.valueOf(entity.getStartDate(
        statement.setDate(4, Date.valueOf(entity.getStartDate()));
        // Проверяет условие entity.getEndDate() != null
        if (entity.getEndDate() != null) {
            // Передаёт Date в позицию 5 запроса fillContractStatement из Date.valueOf(entity.getEndDate(
            statement.setDate(5, Date.valueOf(entity.getEndDate()));
        // Выполняет альтернативную ветвь при ложном условии
        } else {
            // Передаёт Null в позицию 5 запроса fillContractStatement из java.sql.Types.DATE
            statement.setNull(5, java.sql.Types.DATE);
        }
        // Передаёт BigDecimal в позицию 6 запроса fillContractStatement из entity.getMonthlyFee(
        statement.setBigDecimal(6, entity.getMonthlyFee());
        // Передаёт String в позицию 7 запроса fillContractStatement из entity.getStatus(
        statement.setString(7, entity.getStatus());
    }

    /**
     * Преобразует SQL-дату в LocalDate.
     *
     * @param date SQL-дата
     * @return дата в формате LocalDate или {@code null}
     */
    // Преобразует nullable DATE из JDBC в LocalDate модели
    private java.time.LocalDate toLocalDate(Date date) {
        // Возвращает date != null ? date.toLocalDate() : null из toLocalDate
        return date != null ? date.toLocalDate() : null;
    }
}

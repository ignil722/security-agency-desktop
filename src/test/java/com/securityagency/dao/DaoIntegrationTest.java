// Размещает класс в пакете com.securityagency.dao
package com.securityagency.dao;

// Подключает ClientDaoImpl для использования в DaoIntegrationTest
import com.securityagency.dao.impl.ClientDaoImpl;
// Подключает ContractDaoImpl для использования в DaoIntegrationTest
import com.securityagency.dao.impl.ContractDaoImpl;
// Подключает FacilityDaoImpl для использования в DaoIntegrationTest
import com.securityagency.dao.impl.FacilityDaoImpl;
// Подключает ContractDetails для связи с ContractDaoImpl и таблица договоров
import com.securityagency.dto.ContractDetails;
// Подключает Client для использования в DaoIntegrationTest
import com.securityagency.model.Client;
// Подключает Contract для использования в DaoIntegrationTest
import com.securityagency.model.Contract;
// Подключает Facility для использования в DaoIntegrationTest
import com.securityagency.model.Facility;
// Подключает DBHelper для связи с config.properties и JDBC
import com.securityagency.util.DBHelper;
// Подключает DatabaseInitializer для связи с schema.sql, data.sql и DBHelper
import com.securityagency.util.DatabaseInitializer;
// Подключает BeforeEach для использования в DaoIntegrationTest
import org.junit.jupiter.api.BeforeEach;
// Подключает Test для использования в DaoIntegrationTest
import org.junit.jupiter.api.Test;

// Подключает BigDecimal для использования в DaoIntegrationTest
import java.math.BigDecimal;
// Подключает Connection для использования в DaoIntegrationTest
import java.sql.Connection;
// Подключает SQLException для использования в DaoIntegrationTest
import java.sql.SQLException;
// Подключает Statement для использования в DaoIntegrationTest
import java.sql.Statement;
// Подключает LocalDate для использования в DaoIntegrationTest
import java.time.LocalDate;
// Подключает Collection для использования в DaoIntegrationTest
import java.util.Collection;

// Подключает assertEquals для использования в DaoIntegrationTest
import static org.junit.jupiter.api.Assertions.assertEquals;
// Подключает assertFalse для использования в DaoIntegrationTest
import static org.junit.jupiter.api.Assertions.assertFalse;
// Подключает assertNotNull для использования в DaoIntegrationTest
import static org.junit.jupiter.api.Assertions.assertNotNull;
// Подключает assertNull для использования в DaoIntegrationTest
import static org.junit.jupiter.api.Assertions.assertNull;
// Подключает assertTrue для использования в DaoIntegrationTest
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Интеграционные тесты DAO-слоя на in-memory базе H2.
 */
// Объявляет DaoIntegrationTest. Связи: JavaFX и смежные классы этого пакета
class DaoIntegrationTest {

    // Заполняет clientDao на шаге DaoIntegrationTest
    private final ClientDao clientDao = new ClientDaoImpl();
    // Заполняет contractDao на шаге DaoIntegrationTest
    private final ContractDao contractDao = new ContractDaoImpl();
    // Заполняет facilityDao на шаге DaoIntegrationTest
    private final FacilityDao facilityDao = new FacilityDaoImpl();

    /**
     * Подготавливает чистую тестовую базу перед каждым тестом.
     *
     * @throws SQLException если не удалось очистить БД
     */
    // Запускает подготовку базы перед каждым тестом JUnit
    @BeforeEach
    // Передаёт управление setUpDatabase в этом классе
    void setUpDatabase() throws SQLException {
        // Берёт JDBC-соединение из DBHelper для операции DaoIntegrationTest
        try (Connection connection = DBHelper.getConnection();
             // Заполняет statement на шаге DaoIntegrationTest
             Statement statement = connection.createStatement()) {
            // Вызывает execute у statement в операции DaoIntegrationTest
            statement.execute("DROP ALL OBJECTS");
        }
        // Вызывает initializeDatabase у DatabaseInitializer в операции DaoIntegrationTest
        DatabaseInitializer.initializeDatabase();
    }

    /**
     * Проверяет загрузку тестовых данных и работу INNER JOIN.
     */
    // Помечает следующий метод как тест JUnit
    @Test
    // Передаёт управление shouldLoadDetailedContracts в этом классе
    void shouldLoadDetailedContracts() {
        // Заполняет contracts на шаге DaoIntegrationTest
        Collection<ContractDetails> contracts = contractDao.findDetailedContracts();

        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertEquals(4, contracts.size());
        // Проверяет, есть ли подходящее значение хотя бы в одном столбце
        assertTrue(contracts.stream().anyMatch(contract -> "Бизнес-центр Север".equals(contract.getFacilityTitle())));
    }

    /**
     * Проверяет сохранение клиента с получением сгенерированного идентификатора.
     */
    // Помечает следующий метод как тест JUnit
    @Test
    // Передаёт управление shouldSaveClientAndPopulateGeneratedId в этом классе
    void shouldSaveClientAndPopulateGeneratedId() {
        // Заполняет client на шаге DaoIntegrationTest
        Client client = new Client("Алексей", "Мельников", "+7-900-000-00-99", "alex.melnikov@example.com");
        // Заполняет saved на шаге DaoIntegrationTest
        Client saved = clientDao.save(client);

        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertNotNull(saved);
        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertNotNull(saved.getId());
        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertEquals("Алексей", saved.getFirstName());
    }

    /**
     * Проверяет обновление объекта охраны.
     */
    // Помечает следующий метод как тест JUnit
    @Test
    // Передаёт управление shouldUpdateFacility в этом классе
    void shouldUpdateFacility() {
        // Заполняет facility на шаге DaoIntegrationTest
        Facility facility = facilityDao.findById(1L);
        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertNotNull(facility);

        // Вызывает setAddress у facility в операции DaoIntegrationTest
        facility.setAddress("г. Москва, ул. Новая, д. 18");
        // Заполняет updated на шаге DaoIntegrationTest
        Facility updated = facilityDao.update(facility);

        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertNotNull(updated);
        // Заполняет reloaded на шаге DaoIntegrationTest
        Facility reloaded = facilityDao.findById(1L);
        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertNotNull(reloaded);
        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertEquals("г. Москва, ул. Новая, д. 18", reloaded.getAddress());
    }

    /**
     * Проверяет полный цикл сохранения и удаления договора.
     */
    // Помечает следующий метод как тест JUnit
    @Test
    // Передаёт управление shouldSaveAndDeleteContract в этом классе
    void shouldSaveAndDeleteContract() {
        // Заполняет contract на шаге DaoIntegrationTest
        Contract contract = new Contract(
                // Передаёт 1L как следующий аргумент вызова DaoIntegrationTest
                1L,
                // Передаёт 1L как следующий аргумент вызова DaoIntegrationTest
                1L,
                // Передаёт 1L как следующий аргумент вызова DaoIntegrationTest
                1L,
                // Вызывает of у LocalDate в операции DaoIntegrationTest
                LocalDate.of(2026, 6, 1),
                // Вызывает of у LocalDate в операции DaoIntegrationTest
                LocalDate.of(2026, 12, 1),
                // Передаёт управление BigDecimal в этом классе
                new BigDecimal("155000.00"),
                // Передаёт строковое значение в DaoIntegrationTest
                "ACTIVE"
        );

        // Заполняет saved на шаге DaoIntegrationTest
        Contract saved = contractDao.save(contract);
        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertNotNull(saved);
        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertNotNull(saved.getId());

        // Вызывает deleteById у contractDao в операции DaoIntegrationTest
        contractDao.deleteById(saved.getId());
        // Заполняет deleted на шаге DaoIntegrationTest
        Contract deleted = contractDao.findById(saved.getId());
        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertNull(deleted);
        // Сверяет фактический результат DAO с ожидаемым в DaoIntegrationTest
        assertFalse(contractDao.findDetailedContracts().stream()
                // Проверяет, есть ли подходящее значение хотя бы в одном столбце
                .anyMatch(item -> saved.getId().equals(item.getContractId())));
    }
}

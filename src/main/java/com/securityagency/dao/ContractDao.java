// Размещает класс в пакете com.securityagency.dao
package com.securityagency.dao;

// Подключает ContractDetails для связи с ContractDaoImpl и таблица договоров
import com.securityagency.dto.ContractDetails;
// Подключает Contract для использования в ContractDao
import com.securityagency.model.Contract;

// Подключает Collection для использования в ContractDao
import java.util.Collection;

/**
 * Объявляет операции работы с договорами и получения договоров вместе со связанными данными.
 */
// Объявляет ContractDao. Связи: ContractDaoImpl и ContractController
public interface ContractDao extends Dao<Contract, Long> {

    /**
     * Возвращает список договоров с данными связанных сущностей.
     * Реализация использует INNER JOIN.
     *
     * @return коллекция расширенных данных по договорам
     */
    // Передаёт управление findDetailedContracts в этом классе
    Collection<ContractDetails> findDetailedContracts();
}

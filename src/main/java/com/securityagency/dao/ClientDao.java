// Размещает класс в пакете com.securityagency.dao
package com.securityagency.dao;

// Подключает Client для использования в ClientDao
import com.securityagency.model.Client;

/**
 * Объявляет операции чтения и изменения записей клиентов в базе данных.
 */
// Объявляет ClientDao. Связи: ClientDaoImpl и ClientController
public interface ClientDao extends Dao<Client, Long> {
}

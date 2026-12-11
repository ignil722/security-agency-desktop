// Размещает класс в пакете com.securityagency.dao
package com.securityagency.dao;

// Подключает Guard для использования в GuardDao
import com.securityagency.model.Guard;

/**
 * Объявляет операции чтения и изменения записей сотрудников охраны.
 */
// Объявляет GuardDao. Связи: GuardDaoImpl и GuardController
public interface GuardDao extends Dao<Guard, Long> {
}

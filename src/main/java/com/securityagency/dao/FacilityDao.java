// Размещает класс в пакете com.securityagency.dao
package com.securityagency.dao;

// Подключает Facility для использования в FacilityDao
import com.securityagency.model.Facility;

/**
 * Объявляет операции чтения и изменения записей объектов охраны.
 */
// Объявляет FacilityDao. Связи: FacilityDaoImpl и FacilityController
public interface FacilityDao extends Dao<Facility, Long> {
}

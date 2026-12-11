// Размещает класс в пакете com.securityagency.dto
package com.securityagency.dto;

// Подключает BigDecimal для использования в ContractDetails
import java.math.BigDecimal;
// Подключает LocalDate для использования в ContractDetails
import java.time.LocalDate;

/**
 * Хранит подготовленные для таблицы сведения о договоре и названия связанных записей.
 */
// Объявляет ContractDetails. Связи: ContractDaoImpl и таблица договоров
public class ContractDetails {

    // Объявляет номер договора для ContractDaoImpl и таблица договоров
    private Long contractId;
    // Объявляет имя клиента для ContractDaoImpl и таблица договоров
    private String clientFullName;
    // Объявляет имя охранника для ContractDaoImpl и таблица договоров
    private String guardFullName;
    // Объявляет название объекта для ContractDaoImpl и таблица договоров
    private String facilityTitle;
    // Объявляет дату начала для ContractDaoImpl и таблица договоров
    private LocalDate startDate;
    // Объявляет дату окончания для ContractDaoImpl и таблица договоров
    private LocalDate endDate;
    // Объявляет абонентскую плату для ContractDaoImpl и таблица договоров
    private BigDecimal monthlyFee;
    // Объявляет статус для ContractDaoImpl и таблица договоров
    private String status;

    /**
     * Создает объект представления договора.
     *
     * @param contractId идентификатор договора
     * @param clientFullName полное имя клиента
     * @param guardFullName полное имя охранника
     * @param facilityTitle наименование объекта
     * @param startDate дата начала договора
     * @param endDate дата окончания договора
     * @param monthlyFee ежемесячная стоимость
     * @param status статус договора
     */
    // Конструктор ContractDetails подготавливает экземпляр для ContractDaoImpl и таблица договоров
    public ContractDetails(Long contractId, String clientFullName, String guardFullName,
                           // Объявляет endDate, для ContractDaoImpl и таблица договоров
                           String facilityTitle, LocalDate startDate, LocalDate endDate,
                           // Объявляет параметры продолжения сигнатуры: monthlyFee, status
                           BigDecimal monthlyFee, String status) {
        // Сохраняет номер договора экземпляра для ContractDaoImpl и таблица договоров
        this.contractId = contractId;
        // Сохраняет имя клиента экземпляра для ContractDaoImpl и таблица договоров
        this.clientFullName = clientFullName;
        // Сохраняет имя охранника экземпляра для ContractDaoImpl и таблица договоров
        this.guardFullName = guardFullName;
        // Сохраняет название объекта экземпляра для ContractDaoImpl и таблица договоров
        this.facilityTitle = facilityTitle;
        // Сохраняет дату начала экземпляра для ContractDaoImpl и таблица договоров
        this.startDate = startDate;
        // Сохраняет дату окончания экземпляра для ContractDaoImpl и таблица договоров
        this.endDate = endDate;
        // Сохраняет абонентскую плату экземпляра для ContractDaoImpl и таблица договоров
        this.monthlyFee = monthlyFee;
        // Сохраняет статус экземпляра для ContractDaoImpl и таблица договоров
        this.status = status;
    }

    /**
     * Возвращает идентификатор договора.
     *
     * @return идентификатор договора
     */
    // Читает номер договора для ContractDaoImpl и таблица договоров
    public Long getContractId() {
        // Возвращает номер договора из getContractId
        return contractId;
    }

    /**
     * Возвращает полное имя клиента.
     *
     * @return полное имя клиента
     */
    // Читает имя клиента для ContractDaoImpl и таблица договоров
    public String getClientFullName() {
        // Возвращает имя клиента из getClientFullName
        return clientFullName;
    }

    /**
     * Возвращает полное имя охранника.
     *
     * @return полное имя охранника
     */
    // Читает имя охранника для ContractDaoImpl и таблица договоров
    public String getGuardFullName() {
        // Возвращает имя охранника из getGuardFullName
        return guardFullName;
    }

    /**
     * Возвращает наименование объекта.
     *
     * @return наименование объекта
     */
    // Читает название объекта для ContractDaoImpl и таблица договоров
    public String getFacilityTitle() {
        // Возвращает название объекта из getFacilityTitle
        return facilityTitle;
    }

    /**
     * Возвращает дату начала договора.
     *
     * @return дата начала договора
     */
    // Читает дату начала для ContractDaoImpl и таблица договоров
    public LocalDate getStartDate() {
        // Возвращает дату начала из getStartDate
        return startDate;
    }

    /**
     * Возвращает дату окончания договора.
     *
     * @return дата окончания договора
     */
    // Читает дату окончания для ContractDaoImpl и таблица договоров
    public LocalDate getEndDate() {
        // Возвращает дату окончания из getEndDate
        return endDate;
    }

    /**
     * Возвращает ежемесячную стоимость услуг.
     *
     * @return ежемесячная стоимость услуг
     */
    // Читает абонентскую плату для ContractDaoImpl и таблица договоров
    public BigDecimal getMonthlyFee() {
        // Возвращает абонентскую плату из getMonthlyFee
        return monthlyFee;
    }

    /**
     * Возвращает статус договора.
     *
     * @return статус договора
     */
    // Читает статус для ContractDaoImpl и таблица договоров
    public String getStatus() {
        // Возвращает статус из getStatus
        return status;
    }
}

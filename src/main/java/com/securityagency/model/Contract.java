// Размещает класс в пакете com.securityagency.model
package com.securityagency.model;

// Подключает BigDecimal для использования в Contract
import java.math.BigDecimal;
// Подключает LocalDate для использования в Contract
import java.time.LocalDate;

/**
 * Хранит данные одного договора и идентификаторы связанного клиента, сотрудника и объекта.
 */
// Объявляет Contract. Связи: FXML и DAO
public class Contract {

    // Объявляет идентификатор для FXML и DAO
    private Long id;
    // Объявляет ключ клиента для FXML и DAO
    private Long clientId;
    // Объявляет ключ охранника для FXML и DAO
    private Long guardId;
    // Объявляет ключ объекта для FXML и DAO
    private Long facilityId;
    // Объявляет дату начала для FXML и DAO
    private LocalDate startDate;
    // Объявляет дату окончания для FXML и DAO
    private LocalDate endDate;
    // Объявляет абонентскую плату для FXML и DAO
    private BigDecimal monthlyFee;
    // Объявляет статус для FXML и DAO
    private String status;

    /**
     * Создает пустой объект договора.
     */
    // Конструктор Contract подготавливает экземпляр для FXML и DAO
    public Contract() {
    }

    /**
     * Создает договор без идентификатора.
     *
     * @param clientId идентификатор клиента
     * @param guardId идентификатор охранника
     * @param facilityId идентификатор объекта
     * @param startDate дата начала действия договора
     * @param endDate дата окончания действия договора
     * @param monthlyFee ежемесячная стоимость услуг
     * @param status статус договора
     */
    // Конструктор Contract подготавливает экземпляр для FXML и DAO
    public Contract(Long clientId, Long guardId, Long facilityId, LocalDate startDate,
                    // Объявляет параметры продолжения сигнатуры: endDate, monthlyFee, status
                    LocalDate endDate, BigDecimal monthlyFee, String status) {
        // Сохраняет ключ клиента экземпляра для FXML и DAO
        this.clientId = clientId;
        // Сохраняет ключ охранника экземпляра для FXML и DAO
        this.guardId = guardId;
        // Сохраняет ключ объекта экземпляра для FXML и DAO
        this.facilityId = facilityId;
        // Сохраняет дату начала экземпляра для FXML и DAO
        this.startDate = startDate;
        // Сохраняет дату окончания экземпляра для FXML и DAO
        this.endDate = endDate;
        // Сохраняет абонентскую плату экземпляра для FXML и DAO
        this.monthlyFee = monthlyFee;
        // Сохраняет статус экземпляра для FXML и DAO
        this.status = status;
    }

    /**
     * Создает договор с полным набором полей.
     *
     * @param id идентификатор договора
     * @param clientId идентификатор клиента
     * @param guardId идентификатор охранника
     * @param facilityId идентификатор объекта
     * @param startDate дата начала действия договора
     * @param endDate дата окончания действия договора
     * @param monthlyFee ежемесячная стоимость услуг
     * @param status статус договора
     */
    // Конструктор Contract подготавливает экземпляр для FXML и DAO
    public Contract(Long id, Long clientId, Long guardId, Long facilityId, LocalDate startDate,
                    // Объявляет параметры продолжения сигнатуры: endDate, monthlyFee, status
                    LocalDate endDate, BigDecimal monthlyFee, String status) {
        // Сохраняет идентификатор экземпляра для FXML и DAO
        this.id = id;
        // Сохраняет ключ клиента экземпляра для FXML и DAO
        this.clientId = clientId;
        // Сохраняет ключ охранника экземпляра для FXML и DAO
        this.guardId = guardId;
        // Сохраняет ключ объекта экземпляра для FXML и DAO
        this.facilityId = facilityId;
        // Сохраняет дату начала экземпляра для FXML и DAO
        this.startDate = startDate;
        // Сохраняет дату окончания экземпляра для FXML и DAO
        this.endDate = endDate;
        // Сохраняет абонентскую плату экземпляра для FXML и DAO
        this.monthlyFee = monthlyFee;
        // Сохраняет статус экземпляра для FXML и DAO
        this.status = status;
    }

    /**
     * Возвращает идентификатор договора.
     *
     * @return идентификатор договора
     */
    // Читает идентификатор для FXML и DAO
    public Long getId() {
        // Возвращает идентификатор из getId
        return id;
    }

    /**
     * Устанавливает идентификатор договора.
     *
     * @param id идентификатор договора
     */
    // Записывает идентификатор для FXML и DAO
    public void setId(Long id) {
        // Сохраняет идентификатор экземпляра для FXML и DAO
        this.id = id;
    }

    /**
     * Возвращает идентификатор клиента.
     *
     * @return идентификатор клиента
     */
    // Читает ключ клиента для FXML и DAO
    public Long getClientId() {
        // Возвращает ключ клиента из getClientId
        return clientId;
    }

    /**
     * Устанавливает идентификатор клиента.
     *
     * @param clientId идентификатор клиента
     */
    // Записывает ключ клиента для FXML и DAO
    public void setClientId(Long clientId) {
        // Сохраняет ключ клиента экземпляра для FXML и DAO
        this.clientId = clientId;
    }

    /**
     * Возвращает идентификатор охранника.
     *
     * @return идентификатор охранника
     */
    // Читает ключ охранника для FXML и DAO
    public Long getGuardId() {
        // Возвращает ключ охранника из getGuardId
        return guardId;
    }

    /**
     * Устанавливает идентификатор охранника.
     *
     * @param guardId идентификатор охранника
     */
    // Записывает ключ охранника для FXML и DAO
    public void setGuardId(Long guardId) {
        // Сохраняет ключ охранника экземпляра для FXML и DAO
        this.guardId = guardId;
    }

    /**
     * Возвращает идентификатор объекта.
     *
     * @return идентификатор объекта
     */
    // Читает ключ объекта для FXML и DAO
    public Long getFacilityId() {
        // Возвращает ключ объекта из getFacilityId
        return facilityId;
    }

    /**
     * Устанавливает идентификатор объекта.
     *
     * @param facilityId идентификатор объекта
     */
    // Записывает ключ объекта для FXML и DAO
    public void setFacilityId(Long facilityId) {
        // Сохраняет ключ объекта экземпляра для FXML и DAO
        this.facilityId = facilityId;
    }

    /**
     * Возвращает дату начала действия договора.
     *
     * @return дата начала действия договора
     */
    // Читает дату начала для FXML и DAO
    public LocalDate getStartDate() {
        // Возвращает дату начала из getStartDate
        return startDate;
    }

    /**
     * Устанавливает дату начала действия договора.
     *
     * @param startDate дата начала действия договора
     */
    // Записывает дату начала для FXML и DAO
    public void setStartDate(LocalDate startDate) {
        // Сохраняет дату начала экземпляра для FXML и DAO
        this.startDate = startDate;
    }

    /**
     * Возвращает дату окончания действия договора.
     *
     * @return дата окончания действия договора
     */
    // Читает дату окончания для FXML и DAO
    public LocalDate getEndDate() {
        // Возвращает дату окончания из getEndDate
        return endDate;
    }

    /**
     * Устанавливает дату окончания действия договора.
     *
     * @param endDate дата окончания действия договора
     */
    // Записывает дату окончания для FXML и DAO
    public void setEndDate(LocalDate endDate) {
        // Сохраняет дату окончания экземпляра для FXML и DAO
        this.endDate = endDate;
    }

    /**
     * Возвращает ежемесячную стоимость услуг.
     *
     * @return ежемесячная стоимость услуг
     */
    // Читает абонентскую плату для FXML и DAO
    public BigDecimal getMonthlyFee() {
        // Возвращает абонентскую плату из getMonthlyFee
        return monthlyFee;
    }

    /**
     * Устанавливает ежемесячную стоимость услуг.
     *
     * @param monthlyFee ежемесячная стоимость услуг
     */
    // Записывает абонентскую плату для FXML и DAO
    public void setMonthlyFee(BigDecimal monthlyFee) {
        // Сохраняет абонентскую плату экземпляра для FXML и DAO
        this.monthlyFee = monthlyFee;
    }

    /**
     * Возвращает статус договора.
     *
     * @return статус договора
     */
    // Читает статус для FXML и DAO
    public String getStatus() {
        // Возвращает статус из getStatus
        return status;
    }

    /**
     * Устанавливает статус договора.
     *
     * @param status статус договора
     */
    // Записывает статус для FXML и DAO
    public void setStatus(String status) {
        // Сохраняет статус экземпляра для FXML и DAO
        this.status = status;
    }
}

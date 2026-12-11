// Размещает класс в пакете com.securityagency.model
package com.securityagency.model;

/**
 * Хранит данные одного объекта охраны: название, адрес и уровень охраны.
 */
// Объявляет Facility. Связи: FXML и DAO
public class Facility {

    // Объявляет идентификатор для FXML и DAO
    private Long id;
    // Объявляет название для FXML и DAO
    private String title;
    // Объявляет адрес объекта для FXML и DAO
    private String address;
    // Объявляет уровень безопасности для FXML и DAO
    private String securityLevel;

    /**
     * Создает пустой объект.
     */
    // Конструктор Facility подготавливает экземпляр для FXML и DAO
    public Facility() {
    }

    /**
     * Создает объект без идентификатора.
     *
     * @param title наименование объекта
     * @param address адрес объекта
     * @param securityLevel уровень охраны
     */
    // Конструктор Facility подготавливает экземпляр для FXML и DAO
    public Facility(String title, String address, String securityLevel) {
        // Сохраняет название экземпляра для FXML и DAO
        this.title = title;
        // Сохраняет адрес объекта экземпляра для FXML и DAO
        this.address = address;
        // Сохраняет уровень безопасности экземпляра для FXML и DAO
        this.securityLevel = securityLevel;
    }

    /**
     * Создает объект с полным набором полей.
     *
     * @param id идентификатор объекта
     * @param title наименование объекта
     * @param address адрес объекта
     * @param securityLevel уровень охраны
     */
    // Конструктор Facility подготавливает экземпляр для FXML и DAO
    public Facility(Long id, String title, String address, String securityLevel) {
        // Сохраняет идентификатор экземпляра для FXML и DAO
        this.id = id;
        // Сохраняет название экземпляра для FXML и DAO
        this.title = title;
        // Сохраняет адрес объекта экземпляра для FXML и DAO
        this.address = address;
        // Сохраняет уровень безопасности экземпляра для FXML и DAO
        this.securityLevel = securityLevel;
    }

    /**
     * Возвращает идентификатор объекта.
     *
     * @return идентификатор объекта
     */
    // Читает идентификатор для FXML и DAO
    public Long getId() {
        // Возвращает идентификатор из getId
        return id;
    }

    /**
     * Устанавливает идентификатор объекта.
     *
     * @param id идентификатор объекта
     */
    // Записывает идентификатор для FXML и DAO
    public void setId(Long id) {
        // Сохраняет идентификатор экземпляра для FXML и DAO
        this.id = id;
    }

    /**
     * Возвращает наименование объекта.
     *
     * @return наименование объекта
     */
    // Читает название для FXML и DAO
    public String getTitle() {
        // Возвращает название из getTitle
        return title;
    }

    /**
     * Устанавливает наименование объекта.
     *
     * @param title наименование объекта
     */
    // Записывает название для FXML и DAO
    public void setTitle(String title) {
        // Сохраняет название экземпляра для FXML и DAO
        this.title = title;
    }

    /**
     * Возвращает адрес объекта.
     *
     * @return адрес объекта
     */
    // Читает адрес объекта для FXML и DAO
    public String getAddress() {
        // Возвращает адрес объекта из getAddress
        return address;
    }

    /**
     * Устанавливает адрес объекта.
     *
     * @param address адрес объекта
     */
    // Записывает адрес объекта для FXML и DAO
    public void setAddress(String address) {
        // Сохраняет адрес объекта экземпляра для FXML и DAO
        this.address = address;
    }

    /**
     * Возвращает уровень охраны объекта.
     *
     * @return уровень охраны объекта
     */
    // Читает уровень безопасности для FXML и DAO
    public String getSecurityLevel() {
        // Возвращает уровень безопасности из getSecurityLevel
        return securityLevel;
    }

    /**
     * Устанавливает уровень охраны объекта.
     *
     * @param securityLevel уровень охраны объекта
     */
    // Записывает уровень безопасности для FXML и DAO
    public void setSecurityLevel(String securityLevel) {
        // Сохраняет уровень безопасности экземпляра для FXML и DAO
        this.securityLevel = securityLevel;
    }
}

// Размещает класс в пакете com.securityagency.model
package com.securityagency.model;

/**
 * Хранит данные одного клиента: идентификатор, имя, фамилию, телефон и адрес электронной почты.
 */
// Объявляет Client. Связи: FXML и DAO
public class Client {

    // Объявляет идентификатор для FXML и DAO
    private Long id;
    // Объявляет имя для FXML и DAO
    private String firstName;
    // Объявляет фамилию для FXML и DAO
    private String lastName;
    // Объявляет телефон для FXML и DAO
    private String phone;
    // Объявляет адрес почты для FXML и DAO
    private String email;

    /**
     * Создает пустой объект клиента.
     */
    /**
     * Создаёт модель клиента и заполняет её данными из параметров.
     */
    // Конструктор Client подготавливает экземпляр для FXML и DAO
    public Client() {
    }

    /**
     * Создает клиента без идентификатора.
     *
     * @param firstName имя клиента
     * @param lastName фамилия клиента
     * @param phone телефон клиента
     * @param email адрес электронной почты клиента
     */
    // Конструктор Client подготавливает экземпляр для FXML и DAO
    public Client(String firstName, String lastName, String phone, String email) {
        // Сохраняет имя экземпляра для FXML и DAO
        this.firstName = firstName;
        // Сохраняет фамилию экземпляра для FXML и DAO
        this.lastName = lastName;
        // Сохраняет телефон экземпляра для FXML и DAO
        this.phone = phone;
        // Сохраняет адрес почты экземпляра для FXML и DAO
        this.email = email;
    }

    /**
     * Создает клиента с полным набором полей.
     *
     * @param id идентификатор клиента
     * @param firstName имя клиента
     * @param lastName фамилия клиента
     * @param phone телефон клиента
     * @param email адрес электронной почты клиента
     */
    // Конструктор Client подготавливает экземпляр для FXML и DAO
    public Client(Long id, String firstName, String lastName, String phone, String email) {
        // Сохраняет идентификатор экземпляра для FXML и DAO
        this.id = id;
        // Сохраняет имя экземпляра для FXML и DAO
        this.firstName = firstName;
        // Сохраняет фамилию экземпляра для FXML и DAO
        this.lastName = lastName;
        // Сохраняет телефон экземпляра для FXML и DAO
        this.phone = phone;
        // Сохраняет адрес почты экземпляра для FXML и DAO
        this.email = email;
    }

    /**
     * Возвращает идентификатор клиента.
     *
     * @return идентификатор клиента
     */
    // Читает идентификатор для FXML и DAO
    public Long getId() {
        // Возвращает идентификатор из getId
        return id;
    }

    /**
     * Устанавливает идентификатор клиента.
     *
     * @param id идентификатор клиента
     */
    // Записывает идентификатор для FXML и DAO
    public void setId(Long id) {
        // Сохраняет идентификатор экземпляра для FXML и DAO
        this.id = id;
    }

    /**
     * Возвращает имя клиента.
     *
     * @return имя клиента
     */
    // Читает имя для FXML и DAO
    public String getFirstName() {
        // Возвращает имя из getFirstName
        return firstName;
    }

    /**
     * Устанавливает имя клиента.
     *
     * @param firstName имя клиента
     */
    // Записывает имя для FXML и DAO
    public void setFirstName(String firstName) {
        // Сохраняет имя экземпляра для FXML и DAO
        this.firstName = firstName;
    }

    /**
     * Возвращает фамилию клиента.
     *
     * @return фамилия клиента
     */
    // Читает фамилию для FXML и DAO
    public String getLastName() {
        // Возвращает фамилию из getLastName
        return lastName;
    }

    /**
     * Устанавливает фамилию клиента.
     *
     * @param lastName фамилия клиента
     */
    // Записывает фамилию для FXML и DAO
    public void setLastName(String lastName) {
        // Сохраняет фамилию экземпляра для FXML и DAO
        this.lastName = lastName;
    }

    /**
     * Возвращает телефон клиента.
     *
     * @return телефон клиента
     */
    // Читает телефон для FXML и DAO
    public String getPhone() {
        // Возвращает телефон из getPhone
        return phone;
    }

    /**
     * Устанавливает телефон клиента.
     *
     * @param phone телефон клиента
     */
    // Записывает телефон для FXML и DAO
    public void setPhone(String phone) {
        // Сохраняет телефон экземпляра для FXML и DAO
        this.phone = phone;
    }

    /**
     * Возвращает электронную почту клиента.
     *
     * @return электронная почта клиента
     */
    // Читает адрес почты для FXML и DAO
    public String getEmail() {
        // Возвращает адрес почты из getEmail
        return email;
    }

    /**
     * Устанавливает электронную почту клиента.
     *
     * @param email электронная почта клиента
     */
    // Записывает адрес почты для FXML и DAO
    public void setEmail(String email) {
        // Сохраняет адрес почты экземпляра для FXML и DAO
        this.email = email;
    }
}

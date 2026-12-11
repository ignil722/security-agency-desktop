// Размещает класс в пакете com.securityagency.model
package com.securityagency.model;

/**
 * Хранит данные одного сотрудника охраны: имя, фамилию, телефон и квалификацию.
 */
// Объявляет Guard. Связи: FXML и DAO
public class Guard {

    // Объявляет идентификатор для FXML и DAO
    private Long id;
    // Объявляет имя для FXML и DAO
    private String firstName;
    // Объявляет фамилию для FXML и DAO
    private String lastName;
    // Объявляет телефон для FXML и DAO
    private String phone;
    // Объявляет квалификацию для FXML и DAO
    private String qualificationRank;

    /**
     * Создает пустой объект охранника.
     */
    /**
     * Создаёт модель сотрудника охраны и заполняет её переданными данными.
     */
    // Конструктор Guard подготавливает экземпляр для FXML и DAO
    public Guard() {
    }

    /**
     * Создает охранника без идентификатора.
     *
     * @param firstName имя охранника
     * @param lastName фамилия охранника
     * @param phone телефон охранника
     * @param qualificationRank квалификационный уровень охранника
     */
    // Конструктор Guard подготавливает экземпляр для FXML и DAO
    public Guard(String firstName, String lastName, String phone, String qualificationRank) {
        // Сохраняет имя экземпляра для FXML и DAO
        this.firstName = firstName;
        // Сохраняет фамилию экземпляра для FXML и DAO
        this.lastName = lastName;
        // Сохраняет телефон экземпляра для FXML и DAO
        this.phone = phone;
        // Сохраняет квалификацию экземпляра для FXML и DAO
        this.qualificationRank = qualificationRank;
    }

    /**
     * Создает охранника с полным набором полей.
     *
     * @param id идентификатор охранника
     * @param firstName имя охранника
     * @param lastName фамилия охранника
     * @param phone телефон охранника
     * @param qualificationRank квалификационный уровень охранника
     */
    // Конструктор Guard подготавливает экземпляр для FXML и DAO
    public Guard(Long id, String firstName, String lastName, String phone, String qualificationRank) {
        // Сохраняет идентификатор экземпляра для FXML и DAO
        this.id = id;
        // Сохраняет имя экземпляра для FXML и DAO
        this.firstName = firstName;
        // Сохраняет фамилию экземпляра для FXML и DAO
        this.lastName = lastName;
        // Сохраняет телефон экземпляра для FXML и DAO
        this.phone = phone;
        // Сохраняет квалификацию экземпляра для FXML и DAO
        this.qualificationRank = qualificationRank;
    }

    /**
     * Возвращает идентификатор охранника.
     *
     * @return идентификатор охранника
     */
    // Читает идентификатор для FXML и DAO
    public Long getId() {
        // Возвращает идентификатор из getId
        return id;
    }

    /**
     * Устанавливает идентификатор охранника.
     *
     * @param id идентификатор охранника
     */
    // Записывает идентификатор для FXML и DAO
    public void setId(Long id) {
        // Сохраняет идентификатор экземпляра для FXML и DAO
        this.id = id;
    }

    /**
     * Возвращает имя охранника.
     *
     * @return имя охранника
     */
    // Читает имя для FXML и DAO
    public String getFirstName() {
        // Возвращает имя из getFirstName
        return firstName;
    }

    /**
     * Устанавливает имя охранника.
     *
     * @param firstName имя охранника
     */
    // Записывает имя для FXML и DAO
    public void setFirstName(String firstName) {
        // Сохраняет имя экземпляра для FXML и DAO
        this.firstName = firstName;
    }

    /**
     * Возвращает фамилию охранника.
     *
     * @return фамилия охранника
     */
    // Читает фамилию для FXML и DAO
    public String getLastName() {
        // Возвращает фамилию из getLastName
        return lastName;
    }

    /**
     * Устанавливает фамилию охранника.
     *
     * @param lastName фамилия охранника
     */
    // Записывает фамилию для FXML и DAO
    public void setLastName(String lastName) {
        // Сохраняет фамилию экземпляра для FXML и DAO
        this.lastName = lastName;
    }

    /**
     * Возвращает телефон охранника.
     *
     * @return телефон охранника
     */
    // Читает телефон для FXML и DAO
    public String getPhone() {
        // Возвращает телефон из getPhone
        return phone;
    }

    /**
     * Устанавливает телефон охранника.
     *
     * @param phone телефон охранника
     */
    // Записывает телефон для FXML и DAO
    public void setPhone(String phone) {
        // Сохраняет телефон экземпляра для FXML и DAO
        this.phone = phone;
    }

    /**
     * Возвращает квалификационный уровень охранника.
     *
     * @return квалификационный уровень охранника
     */
    // Читает квалификацию для FXML и DAO
    public String getQualificationRank() {
        // Возвращает квалификацию из getQualificationRank
        return qualificationRank;
    }

    /**
     * Устанавливает квалификационный уровень охранника.
     *
     * @param qualificationRank квалификационный уровень охранника
     */
    // Записывает квалификацию для FXML и DAO
    public void setQualificationRank(String qualificationRank) {
        // Сохраняет квалификацию экземпляра для FXML и DAO
        this.qualificationRank = qualificationRank;
    }
}

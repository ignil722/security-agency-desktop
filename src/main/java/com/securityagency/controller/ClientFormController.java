// Размещает класс в пакете com.securityagency.controller
package com.securityagency.controller;

// Подключает Client для использования в ClientFormController
import com.securityagency.model.Client;
// Подключает AlertHelper для связи с диалог JavaFX и тексты ResourceBundle
import com.securityagency.util.AlertHelper;
// Подключает EntityFormController для использования в ClientFormController
import com.securityagency.util.EntityFormController;
// Подключает FXML для использования в ClientFormController
import javafx.fxml.FXML;
// Подключает Initializable для использования в ClientFormController
import javafx.fxml.Initializable;
// Подключает TextField для использования в ClientFormController
import javafx.scene.control.TextField;
// Подключает Stage для использования в ClientFormController
import javafx.stage.Stage;

// Подключает URL для использования в ClientFormController
import java.net.URL;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Заполняет форму клиента, проверяет введённые данные и сообщает, сохранена ли запись.
 */
// Объявляет ClientFormController. Связи: FXML формы и DialogManager
public class ClientFormController implements Initializable, EntityFormController<Client> {

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет firstNameField для FXML формы и DialogManager
    private TextField firstNameField;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет lastNameField для FXML формы и DialogManager
    private TextField lastNameField;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет phoneField для FXML формы и DialogManager
    private TextField phoneField;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет emailField для FXML формы и DialogManager
    private TextField emailField;

    // Объявляет dialogStage для FXML формы и DialogManager
    private Stage dialogStage;
    // Объявляет client для FXML формы и DialogManager
    private Client client;
    // Объявляет saved для FXML формы и DialogManager
    private boolean saved;
    // Объявляет bundle для FXML формы и DialogManager
    private ResourceBundle bundle;

    /**
     * Инициализирует форму клиента.
     *
     * @param location адрес FXML-ресурса
     * @param resources пакет локализации
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Привязывает элементы FXML и подготавливает начальное состояние
    public void initialize(URL location, ResourceBundle resources) {
        // Подготавливаем начальное состояние формы после загрузки FXML.
        // Сохраняет bundle экземпляра для FXML формы и DialogManager
        this.bundle = resources;
    }

    /**
     * Сохраняет ссылку на окно формы, чтобы обработчики могли закрыть его.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт экземпляр окна для закрытия формы
    public void setDialogStage(Stage dialogStage) {
        // Сохраняет dialogStage экземпляра для FXML формы и DialogManager
        this.dialogStage = dialogStage;
    }

    /**
     * Передаёт клиента в форму для заполнения полей при редактировании.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт модели данные для показа в диалоге
    public void setEntity(Client entity) {
        // При редактировании переносим значения выбранного клиента в поля формы.
        // Сохраняет client экземпляра для FXML формы и DialogManager
        this.client = entity;
        // Проверяет условие entity != null
        if (entity != null) {
            // Вызывает setText у firstNameField в операции setEntity
            firstNameField.setText(entity.getFirstName());
            // Вызывает setText у lastNameField в операции setEntity
            lastNameField.setText(entity.getLastName());
            // Вызывает setText у phoneField в операции setEntity
            phoneField.setText(entity.getPhone());
            // Вызывает setText у emailField в операции setEntity
            emailField.setText(entity.getEmail());
        }
    }

    /**
     * Возвращает true, если пользователь подтвердил сохранение формы.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Сообщает DialogManager, подтвердил ли пользователь сохранение
    public boolean isSaved() {
        // Возвращает saved из isSaved
        return saved;
    }

    /**
     * Возвращает клиента, заполненного данными формы.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт управление getEntity в этом классе
    public Client getEntity() {
        // Возвращает client из getEntity
        return client;
    }

    /**
     * Сохраняет введенные данные клиента.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Проверяет ввод и передаёт результат формы в DialogManager
    public void handleSave() {
        // Проверяем ввод, собираем поля в модель и помечаем форму как сохранённую.
        // Проверяет условие !validateInput()
        if (!validateInput()) {
            // Завершает метод без дальнейших действий
            return;
        }
        // Вызывает setFirstName у client в операции handleSave
        client.setFirstName(firstNameField.getText().trim());
        // Вызывает setLastName у client в операции handleSave
        client.setLastName(lastNameField.getText().trim());
        // Вызывает setPhone у client в операции handleSave
        client.setPhone(phoneField.getText().trim());
        // Вызывает setEmail у client в операции handleSave
        client.setEmail(emailField.getText().trim());
        // Заполняет saved на шаге handleSave
        saved = true;
        // Вызывает close у dialogStage в операции handleSave
        dialogStage.close();
    }

    /**
     * Закрывает форму без сохранения.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Закрывает окно формы без передачи изменений в DAO
    public void handleCancel() {
        // Закрываем диалог без установки признака сохранения.
        // Вызывает close у dialogStage в операции handleCancel
        dialogStage.close();
    }

    /**
     * Проверяет, что обязательные поля клиента заполнены, а email содержит символ @.
     */
    // Проверяет поля перед сохранением формы
    private boolean validateInput() {
        // Проверяем обязательные поля и формат значений до сохранения.
        // Проверяет условие firstNameField.getText().isBlank() || lastNameField.getText().isBlank(
        if (firstNameField.getText().isBlank() || lastNameField.getText().isBlank()
                // Дополняет условие проверками phoneField, emailField
                || phoneField.getText().isBlank() || emailField.getText().isBlank()) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(dialogStage,
                    // Берёт перевод ключа alert.validation.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.validation.title"),
                    // Берёт перевод ключа message.validation.required из main_ru.properties или main_en.properties
                    bundle.getString("message.validation.required"));
            // Возвращает false из validateInput
            return false;
        }
        // Проверяет условие !emailField.getText().contains("@")
        if (!emailField.getText().contains("@")) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(dialogStage,
                    // Берёт перевод ключа alert.validation.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.validation.title"),
                    // Берёт перевод ключа message.validation.email из main_ru.properties или main_en.properties
                    bundle.getString("message.validation.email"));
            // Возвращает false из validateInput
            return false;
        }
        // Возвращает true из validateInput
        return true;
    }
}

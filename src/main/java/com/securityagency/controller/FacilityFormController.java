// Размещает класс в пакете com.securityagency.controller
package com.securityagency.controller;

// Подключает Facility для использования в FacilityFormController
import com.securityagency.model.Facility;
// Подключает AlertHelper для связи с диалог JavaFX и тексты ResourceBundle
import com.securityagency.util.AlertHelper;
// Подключает EntityFormController для использования в FacilityFormController
import com.securityagency.util.EntityFormController;
// Подключает ReferenceData для связи с справочные коды моделей и файлы перевода
import com.securityagency.util.ReferenceData;
// Подключает FXCollections для использования в FacilityFormController
import javafx.collections.FXCollections;
// Подключает FXML для использования в FacilityFormController
import javafx.fxml.FXML;
// Подключает Initializable для использования в FacilityFormController
import javafx.fxml.Initializable;
// Подключает ComboBox для использования в FacilityFormController
import javafx.scene.control.ComboBox;
// Подключает TextField для использования в FacilityFormController
import javafx.scene.control.TextField;
// Подключает Stage для использования в FacilityFormController
import javafx.stage.Stage;

// Подключает URL для использования в FacilityFormController
import java.net.URL;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Заполняет форму объекта охраны и проверяет данные перед сохранением.
 */
// Объявляет FacilityFormController. Связи: FXML формы и DialogManager
public class FacilityFormController implements Initializable, EntityFormController<Facility> {

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет titleField для FXML формы и DialogManager
    private TextField titleField;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет addressField для FXML формы и DialogManager
    private TextField addressField;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет securityLevelComboBox для FXML формы и DialogManager
    private ComboBox<String> securityLevelComboBox;

    // Объявляет dialogStage для FXML формы и DialogManager
    private Stage dialogStage;
    // Объявляет facility для FXML формы и DialogManager
    private Facility facility;
    // Объявляет saved для FXML формы и DialogManager
    private boolean saved;
    // Объявляет bundle для FXML формы и DialogManager
    private ResourceBundle bundle;

    /**
     * Инициализирует форму объекта охраны.
     *
     * @param location адрес FXML-ресурса
     * @param resources пакет локализации
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Привязывает элементы FXML и подготавливает начальное состояние
    public void initialize(URL location, ResourceBundle resources) {
        // Подготавливаем элементы формы после загрузки FXML.
        // Сохраняет bundle экземпляра для FXML формы и DialogManager
        this.bundle = resources;
        // Вызывает setItems у securityLevelComboBox в операции initialize
        securityLevelComboBox.setItems(FXCollections.observableArrayList(ReferenceData.SECURITY_LEVELS));
        // Вызывает setCellFactory у securityLevelComboBox в операции initialize
        securityLevelComboBox.setCellFactory(listView -> new ReferenceCell(bundle, ReferenceCell.Type.SECURITY_LEVEL));
        // Вызывает setButtonCell у securityLevelComboBox в операции initialize
        securityLevelComboBox.setButtonCell(new ReferenceCell(bundle, ReferenceCell.Type.SECURITY_LEVEL));
    }

    /**
     * Сохраняет ссылку на окно формы объекта охраны.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт экземпляр окна для закрытия формы
    public void setDialogStage(Stage dialogStage) {
        // Сохраняет dialogStage экземпляра для FXML формы и DialogManager
        this.dialogStage = dialogStage;
    }

    /**
     * Передаёт объект в форму для заполнения полей при редактировании.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт модели данные для показа в диалоге
    public void setEntity(Facility entity) {
        // Заполняем поля данными объекта при редактировании.
        // Сохраняет facility экземпляра для FXML формы и DialogManager
        this.facility = entity;
        // Проверяет условие entity != null
        if (entity != null) {
            // Вызывает setText у titleField в операции setEntity
            titleField.setText(entity.getTitle());
            // Вызывает setText у addressField в операции setEntity
            addressField.setText(entity.getAddress());
            // Вызывает setValue у securityLevelComboBox в операции setEntity
            securityLevelComboBox.setValue(ReferenceData.normalizeSecurityLevel(entity.getSecurityLevel()));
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
     * Возвращает объект охраны, заполненный данными формы.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт управление getEntity в этом классе
    public Facility getEntity() {
        // Возвращает facility из getEntity
        return facility;
    }

    /**
     * Сохраняет введенные данные объекта.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Проверяет ввод и передаёт результат формы в DialogManager
    public void handleSave() {
        // После проверки переносим поля в модель и подтверждаем сохранение.
        // Проверяет условие !validateInput()
        if (!validateInput()) {
            // Завершает метод без дальнейших действий
            return;
        }
        // Вызывает setTitle у facility в операции handleSave
        facility.setTitle(titleField.getText().trim());
        // Вызывает setAddress у facility в операции handleSave
        facility.setAddress(addressField.getText().trim());
        // Вызывает setSecurityLevel у facility в операции handleSave
        facility.setSecurityLevel(securityLevelComboBox.getValue());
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
        // Закрываем форму, не подтверждая изменения.
        // Вызывает close у dialogStage в операции handleCancel
        dialogStage.close();
    }

    /**
     * Проверяет заполнение названия и адреса объекта и выбор уровня охраны.
     */
    // Проверяет поля перед сохранением формы
    private boolean validateInput() {
        // Проверяем обязательные текстовые поля и уровень охраны.
        // Проверяет условие titleField.getText().isBlank() || addressField.getText().isBlank(
        if (titleField.getText().isBlank() || addressField.getText().isBlank()
                // Заполняет securityLevelComboBox.getValue() на шаге validateInput
                || securityLevelComboBox.getValue() == null) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(dialogStage,
                    // Берёт перевод ключа alert.validation.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.validation.title"),
                    // Берёт перевод ключа message.validation.required из main_ru.properties или main_en.properties
                    bundle.getString("message.validation.required"));
            // Возвращает false из validateInput
            return false;
        }
        // Возвращает true из validateInput
        return true;
    }
}

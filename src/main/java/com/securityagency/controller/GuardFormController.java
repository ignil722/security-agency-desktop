// Размещает класс в пакете com.securityagency.controller
package com.securityagency.controller;

// Подключает Guard для использования в GuardFormController
import com.securityagency.model.Guard;
// Подключает AlertHelper для связи с диалог JavaFX и тексты ResourceBundle
import com.securityagency.util.AlertHelper;
// Подключает EntityFormController для использования в GuardFormController
import com.securityagency.util.EntityFormController;
// Подключает ReferenceData для связи с справочные коды моделей и файлы перевода
import com.securityagency.util.ReferenceData;
// Подключает FXCollections для использования в GuardFormController
import javafx.collections.FXCollections;
// Подключает FXML для использования в GuardFormController
import javafx.fxml.FXML;
// Подключает Initializable для использования в GuardFormController
import javafx.fxml.Initializable;
// Подключает ComboBox для использования в GuardFormController
import javafx.scene.control.ComboBox;
// Подключает TextField для использования в GuardFormController
import javafx.scene.control.TextField;
// Подключает Stage для использования в GuardFormController
import javafx.stage.Stage;

// Подключает URL для использования в GuardFormController
import java.net.URL;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Заполняет форму сотрудника охраны и проверяет данные перед сохранением.
 */
// Объявляет GuardFormController. Связи: FXML формы и DialogManager
public class GuardFormController implements Initializable, EntityFormController<Guard> {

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
    // Объявляет qualificationRankComboBox для FXML формы и DialogManager
    private ComboBox<String> qualificationRankComboBox;

    // Объявляет dialogStage для FXML формы и DialogManager
    private Stage dialogStage;
    // Объявляет guard для FXML формы и DialogManager
    private Guard guard;
    // Объявляет saved для FXML формы и DialogManager
    private boolean saved;
    // Объявляет bundle для FXML формы и DialogManager
    private ResourceBundle bundle;

    /**
     * Инициализирует форму охранника.
     *
     * @param location адрес FXML-ресурса
     * @param resources пакет локализации
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Привязывает элементы FXML и подготавливает начальное состояние
    public void initialize(URL location, ResourceBundle resources) {
        // Подготавливаем форму сотрудника после загрузки FXML.
        // Сохраняет bundle экземпляра для FXML формы и DialogManager
        this.bundle = resources;
        // Вызывает setItems у qualificationRankComboBox в операции initialize
        qualificationRankComboBox.setItems(FXCollections.observableArrayList(ReferenceData.GUARD_RANKS));
        // Вызывает setCellFactory у qualificationRankComboBox в операции initialize
        qualificationRankComboBox.setCellFactory(listView -> new ReferenceCell(bundle, ReferenceCell.Type.GUARD_RANK));
        // Вызывает setButtonCell у qualificationRankComboBox в операции initialize
        qualificationRankComboBox.setButtonCell(new ReferenceCell(bundle, ReferenceCell.Type.GUARD_RANK));
    }

    /**
     * Сохраняет ссылку на окно формы сотрудника.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт экземпляр окна для закрытия формы
    public void setDialogStage(Stage dialogStage) {
        // Сохраняет dialogStage экземпляра для FXML формы и DialogManager
        this.dialogStage = dialogStage;
    }

    /**
     * Передаёт сотрудника в форму для заполнения полей при редактировании.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт модели данные для показа в диалоге
    public void setEntity(Guard entity) {
        // Заполняем поля данными существующего сотрудника при редактировании.
        // Сохраняет guard экземпляра для FXML формы и DialogManager
        this.guard = entity;
        // Проверяет условие entity != null
        if (entity != null) {
            // Вызывает setText у firstNameField в операции setEntity
            firstNameField.setText(entity.getFirstName());
            // Вызывает setText у lastNameField в операции setEntity
            lastNameField.setText(entity.getLastName());
            // Вызывает setText у phoneField в операции setEntity
            phoneField.setText(entity.getPhone());
            // Вызывает setValue у qualificationRankComboBox в операции setEntity
            qualificationRankComboBox.setValue(ReferenceData.normalizeGuardRank(entity.getQualificationRank()));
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
     * Возвращает сотрудника, заполненного данными формы.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт управление getEntity в этом классе
    public Guard getEntity() {
        // Возвращает guard из getEntity
        return guard;
    }

    /**
     * Сохраняет введенные данные охранника.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Проверяет ввод и передаёт результат формы в DialogManager
    public void handleSave() {
        // Проверяем ввод, обновляем модель и подтверждаем сохранение.
        // Проверяет условие !validateInput()
        if (!validateInput()) {
            // Завершает метод без дальнейших действий
            return;
        }
        // Вызывает setFirstName у guard в операции handleSave
        guard.setFirstName(firstNameField.getText().trim());
        // Вызывает setLastName у guard в операции handleSave
        guard.setLastName(lastNameField.getText().trim());
        // Вызывает setPhone у guard в операции handleSave
        guard.setPhone(phoneField.getText().trim());
        // Вызывает setQualificationRank у guard в операции handleSave
        guard.setQualificationRank(qualificationRankComboBox.getValue());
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
        // Закрываем диалог без сохранения.
        // Вызывает close у dialogStage в операции handleCancel
        dialogStage.close();
    }

    /**
     * Проверяет заполнение обязательных данных сотрудника и выбор квалификационного разряда.
     */
    // Проверяет поля перед сохранением формы
    private boolean validateInput() {
        // Проверяем, что обязательные поля заполнены.
        // Проверяет условие firstNameField.getText().isBlank() || lastNameField.getText().isBlank(
        if (firstNameField.getText().isBlank() || lastNameField.getText().isBlank()
                // Заполняет qualificationRankComboBox.getValue() на шаге validateInput
                || phoneField.getText().isBlank() || qualificationRankComboBox.getValue() == null) {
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

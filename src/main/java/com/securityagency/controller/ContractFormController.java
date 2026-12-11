// Размещает класс в пакете com.securityagency.controller
package com.securityagency.controller;

// Подключает ClientDao для использования в ContractFormController
import com.securityagency.dao.ClientDao;
// Подключает FacilityDao для использования в ContractFormController
import com.securityagency.dao.FacilityDao;
// Подключает GuardDao для использования в ContractFormController
import com.securityagency.dao.GuardDao;
// Подключает ClientDaoImpl для использования в ContractFormController
import com.securityagency.dao.impl.ClientDaoImpl;
// Подключает FacilityDaoImpl для использования в ContractFormController
import com.securityagency.dao.impl.FacilityDaoImpl;
// Подключает GuardDaoImpl для использования в ContractFormController
import com.securityagency.dao.impl.GuardDaoImpl;
// Подключает Client для использования в ContractFormController
import com.securityagency.model.Client;
// Подключает Contract для использования в ContractFormController
import com.securityagency.model.Contract;
// Подключает Facility для использования в ContractFormController
import com.securityagency.model.Facility;
// Подключает Guard для использования в ContractFormController
import com.securityagency.model.Guard;
// Подключает AlertHelper для связи с диалог JavaFX и тексты ResourceBundle
import com.securityagency.util.AlertHelper;
// Подключает EntityFormController для использования в ContractFormController
import com.securityagency.util.EntityFormController;
// Подключает ReferenceData для связи с справочные коды моделей и файлы перевода
import com.securityagency.util.ReferenceData;
// Подключает FXCollections для использования в ContractFormController
import javafx.collections.FXCollections;
// Подключает FXML для использования в ContractFormController
import javafx.fxml.FXML;
// Подключает Initializable для использования в ContractFormController
import javafx.fxml.Initializable;
// Подключает ComboBox для использования в ContractFormController
import javafx.scene.control.ComboBox;
// Подключает DatePicker для использования в ContractFormController
import javafx.scene.control.DatePicker;
// Подключает TextField для использования в ContractFormController
import javafx.scene.control.TextField;
// Подключает Stage для использования в ContractFormController
import javafx.stage.Stage;
// Подключает StringConverter для использования в ContractFormController
import javafx.util.StringConverter;

// Подключает BigDecimal для использования в ContractFormController
import java.math.BigDecimal;
// Подключает URL для использования в ContractFormController
import java.net.URL;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Заполняет и проверяет форму договора, включая выбор клиента, сотрудника и объекта охраны.
 */
// Объявляет ContractFormController. Связи: FXML формы и DialogManager
public class ContractFormController implements Initializable, EntityFormController<Contract> {

    // Заполняет clientDao на шаге ContractFormController
    private final ClientDao clientDao = new ClientDaoImpl();
    // Заполняет guardDao на шаге ContractFormController
    private final GuardDao guardDao = new GuardDaoImpl();
    // Заполняет facilityDao на шаге ContractFormController
    private final FacilityDao facilityDao = new FacilityDaoImpl();

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clientComboBox для FXML формы и DialogManager
    private ComboBox<Client> clientComboBox;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет guardComboBox для FXML формы и DialogManager
    private ComboBox<Guard> guardComboBox;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет facilityComboBox для FXML формы и DialogManager
    private ComboBox<Facility> facilityComboBox;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет startDatePicker для FXML формы и DialogManager
    private DatePicker startDatePicker;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет endDatePicker для FXML формы и DialogManager
    private DatePicker endDatePicker;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет monthlyFeeField для FXML формы и DialogManager
    private TextField monthlyFeeField;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет statusComboBox для FXML формы и DialogManager
    private ComboBox<String> statusComboBox;

    // Объявляет dialogStage для FXML формы и DialogManager
    private Stage dialogStage;
    // Объявляет contract для FXML формы и DialogManager
    private Contract contract;
    // Объявляет saved для FXML формы и DialogManager
    private boolean saved;
    // Объявляет bundle для FXML формы и DialogManager
    private ResourceBundle bundle;

    /**
     * Инициализирует форму договора.
     *
     * @param location адрес FXML-ресурса
     * @param resources пакет локализации
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Привязывает элементы FXML и подготавливает начальное состояние
    public void initialize(URL location, ResourceBundle resources) {
        // Загружаем варианты клиента, сотрудника, объекта и статуса для списков формы.
        // Сохраняет bundle экземпляра для FXML формы и DialogManager
        this.bundle = resources;
        // Вызывает setItems у clientComboBox в операции initialize
        clientComboBox.setItems(FXCollections.observableArrayList(clientDao.findAll()));
        // Вызывает setItems у guardComboBox в операции initialize
        guardComboBox.setItems(FXCollections.observableArrayList(guardDao.findAll()));
        // Вызывает setItems у facilityComboBox в операции initialize
        facilityComboBox.setItems(FXCollections.observableArrayList(facilityDao.findAll()));
        // Вызывает setItems у statusComboBox в операции initialize
        statusComboBox.setItems(FXCollections.observableArrayList(ReferenceData.CONTRACT_STATUSES));
        // Вызывает setCellFactory у statusComboBox в операции initialize
        statusComboBox.setCellFactory(listView -> new ReferenceCell(bundle, ReferenceCell.Type.CONTRACT_STATUS));
        // Вызывает setButtonCell у statusComboBox в операции initialize
        statusComboBox.setButtonCell(new ReferenceCell(bundle, ReferenceCell.Type.CONTRACT_STATUS));

        // Вызывает setConverter у clientComboBox в операции initialize
        clientComboBox.setConverter(new StringConverter<>() {
            /**
             * Формирует подпись клиента для отображения в выпадающем списке договора.
             */
            // Проверяет сигнатуру метода интерфейса или базового класса
            @Override
            // Передаёт управление toString в этом классе
            public String toString(Client object) {
                // Возвращает вычисленное значение из toString
                return object == null ? "" : object.getLastName() + " " + object.getFirstName();
            }
            /**
             * Преобразование произвольного текста в клиента не используется: запись выбирается из списка.
             */
            // Проверяет сигнатуру метода интерфейса или базового класса
            @Override
            // Передаёт управление fromString в этом классе
            public Client fromString(String string) {
                // Возвращает отсутствие результата вызывающему коду
                return null;
            }
        });
        // Вызывает setConverter у guardComboBox в операции fromString
        guardComboBox.setConverter(new StringConverter<>() {
            /**
             * Формирует подпись сотрудника охраны для отображения в выпадающем списке договора.
             */
            // Проверяет сигнатуру метода интерфейса или базового класса
            @Override
            // Передаёт управление toString в этом классе
            public String toString(Guard object) {
                // Возвращает вычисленное значение из toString
                return object == null ? "" : object.getLastName() + " " + object.getFirstName();
            }
            /**
             * Преобразование произвольного текста в сотрудника не используется: запись выбирается из списка.
             */
            // Проверяет сигнатуру метода интерфейса или базового класса
            @Override
            // Передаёт управление fromString в этом классе
            public Guard fromString(String string) {
                // Возвращает отсутствие результата вызывающему коду
                return null;
            }
        });
        // Вызывает setConverter у facilityComboBox в операции fromString
        facilityComboBox.setConverter(new StringConverter<>() {
            /**
             * Возвращает название объекта охраны для отображения в выпадающем списке.
             */
            // Проверяет сигнатуру метода интерфейса или базового класса
            @Override
            // Передаёт управление toString в этом классе
            public String toString(Facility object) {
                // Возвращает object == null ? "" : object.getTitle() из toString
                return object == null ? "" : object.getTitle();
            }
            /**
             * Преобразование произвольного текста в объект не используется: запись выбирается из списка.
             */
            // Проверяет сигнатуру метода интерфейса или базового класса
            @Override
            // Передаёт управление fromString в этом классе
            public Facility fromString(String string) {
                // Возвращает отсутствие результата вызывающему коду
                return null;
            }
        });
    }

    /**
     * Сохраняет ссылку на окно формы договора.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт экземпляр окна для закрытия формы
    public void setDialogStage(Stage dialogStage) {
        // Сохраняет dialogStage экземпляра для FXML формы и DialogManager
        this.dialogStage = dialogStage;
    }

    /**
     * Передаёт договор в форму и заполняет связанные поля при редактировании.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт модели данные для показа в диалоге
    public void setEntity(Contract entity) {
        // При редактировании выбираем связанные записи и заполняем остальные поля.
        // Сохраняет contract экземпляра для FXML формы и DialogManager
        this.contract = entity;
        // Проверяет условие entity != null
        if (entity != null) {
            // Передаёт управление selectClient в этом классе
            selectClient(entity.getClientId());
            // Передаёт управление selectGuard в этом классе
            selectGuard(entity.getGuardId());
            // Передаёт управление selectFacility в этом классе
            selectFacility(entity.getFacilityId());
            // Вызывает setValue у startDatePicker в операции setEntity
            startDatePicker.setValue(entity.getStartDate());
            // Вызывает setValue у endDatePicker в операции setEntity
            endDatePicker.setValue(entity.getEndDate());
            // Заполняет monthlyFeeField.setText(entity.getMonthlyFee() на шаге setEntity
            monthlyFeeField.setText(entity.getMonthlyFee() == null ? "" : entity.getMonthlyFee().toPlainString());
            // Вызывает setValue у statusComboBox в операции setEntity
            statusComboBox.setValue(ReferenceData.normalizeContractStatus(entity.getStatus()));
        }
    }

    /**
     * Возвращает true, если пользователь подтвердил сохранение договора.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Сообщает DialogManager, подтвердил ли пользователь сохранение
    public boolean isSaved() {
        // Возвращает saved из isSaved
        return saved;
    }

    /**
     * Возвращает договор с данными, введёнными в форме.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт управление getEntity в этом классе
    public Contract getEntity() {
        // Возвращает contract из getEntity
        return contract;
    }

    /**
     * Сохраняет введенные данные договора.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Проверяет ввод и передаёт результат формы в DialogManager
    public void handleSave() {
        // После проверки переносим выбранные значения и поля формы в модель договора.
        // Проверяет условие !validateInput()
        if (!validateInput()) {
            // Завершает метод без дальнейших действий
            return;
        }
        // Вызывает setClientId у contract в операции handleSave
        contract.setClientId(clientComboBox.getValue().getId());
        // Вызывает setGuardId у contract в операции handleSave
        contract.setGuardId(guardComboBox.getValue().getId());
        // Вызывает setFacilityId у contract в операции handleSave
        contract.setFacilityId(facilityComboBox.getValue().getId());
        // Вызывает setStartDate у contract в операции handleSave
        contract.setStartDate(startDatePicker.getValue());
        // Вызывает setEndDate у contract в операции handleSave
        contract.setEndDate(endDatePicker.getValue());
        // Вызывает setMonthlyFee у contract в операции handleSave
        contract.setMonthlyFee(new BigDecimal(monthlyFeeField.getText().trim().replace(",", ".")));
        // Вызывает setStatus у contract в операции handleSave
        contract.setStatus(statusComboBox.getValue());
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
        // Закрываем форму; вызывающий контроллер определит отмену по признаку saved.
        // Вызывает close у dialogStage в операции handleCancel
        dialogStage.close();
    }

    /**
     * Проверяет обязательные связи и поля договора, порядок дат и допустимость суммы.
     */
    // Проверяет поля перед сохранением формы
    private boolean validateInput() {
        // Проверяем связанные записи, обязательные поля, даты и неотрицательную сумму.
        // Проверяет условие clientComboBox.getValue() == null || guardComboBox.getValue(
        if (clientComboBox.getValue() == null || guardComboBox.getValue() == null
                // Заполняет facilityComboBox.getValue() на шаге validateInput
                || facilityComboBox.getValue() == null || startDatePicker.getValue() == null
                // Заполняет statusComboBox.getValue() на шаге validateInput
                || monthlyFeeField.getText().isBlank() || statusComboBox.getValue() == null) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(dialogStage,
                    // Берёт перевод ключа alert.validation.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.validation.title"),
                    // Берёт перевод ключа message.validation.required из main_ru.properties или main_en.properties
                    bundle.getString("message.validation.required"));
            // Возвращает false из validateInput
            return false;
        }
        // Проверяет условие endDatePicker.getValue() != null && endDatePicker.getValue().isBefore(startDatePicker.getValue())
        if (endDatePicker.getValue() != null && endDatePicker.getValue().isBefore(startDatePicker.getValue())) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(dialogStage,
                    // Берёт перевод ключа alert.validation.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.validation.title"),
                    // Берёт перевод ключа message.validation.date из main_ru.properties или main_en.properties
                    bundle.getString("message.validation.date"));
            // Возвращает false из validateInput
            return false;
        }
        // Начинает блок обработки ошибок следующих действий
        try {
            // Заполняет value на шаге validateInput
            BigDecimal value = new BigDecimal(monthlyFeeField.getText().trim().replace(",", "."));
            // Проверяет условие value.compareTo(BigDecimal.ZERO) < 0
            if (value.compareTo(BigDecimal.ZERO) < 0) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showWarning(dialogStage,
                        // Берёт перевод ключа alert.validation.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.validation.title"),
                        // Берёт перевод ключа message.validation.money из main_ru.properties или main_en.properties
                        bundle.getString("message.validation.money"));
                // Возвращает false из validateInput
                return false;
            }
        // Перехватывает ошибку validateInput для обработки и записи в журнал
        } catch (NumberFormatException exception) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(dialogStage,
                    // Берёт перевод ключа alert.validation.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.validation.title"),
                    // Берёт перевод ключа message.validation.money из main_ru.properties или main_en.properties
                    bundle.getString("message.validation.money"));
            // Возвращает false из validateInput
            return false;
        }
        // Возвращает true из validateInput
        return true;
    }
    /**
     * Выбирает в списке клиента с указанным идентификатором при редактировании договора.
     */
    // Находит по ключу и выбирает запись в списке формы (selectClient)
    private void selectClient(Long clientId) {
        // Проверяет условие clientId == null
        if (clientId == null) {
            // Завершает метод без дальнейших действий
            return;
        }
        // Вызывает getItems у clientComboBox в операции selectClient
        clientComboBox.getItems().stream()
                // Продолжает преобразование filter в selectClient
                .filter(clientItem -> clientId.equals(clientItem.getId()))
                // Продолжает преобразование findFirst в selectClient
                .findFirst()
                // Продолжает преобразование ifPresent в selectClient
                .ifPresent(clientComboBox::setValue);
    }
    /**
     * Выбирает в списке сотрудника охраны с указанным идентификатором при редактировании договора.
     */
    // Находит по ключу и выбирает запись в списке формы (selectGuard)
    private void selectGuard(Long guardId) {
        // Проверяет условие guardId == null
        if (guardId == null) {
            // Завершает метод без дальнейших действий
            return;
        }
        // Вызывает getItems у guardComboBox в операции selectGuard
        guardComboBox.getItems().stream()
                // Продолжает преобразование filter в selectGuard
                .filter(guardItem -> guardId.equals(guardItem.getId()))
                // Продолжает преобразование findFirst в selectGuard
                .findFirst()
                // Продолжает преобразование ifPresent в selectGuard
                .ifPresent(guardComboBox::setValue);
    }
    /**
     * Выбирает в списке объект охраны с указанным идентификатором при редактировании договора.
     */

    // Находит по ключу и выбирает запись в списке формы (selectFacility)
    private void selectFacility(Long facilityId) {
        // Проверяет условие facilityId == null
        if (facilityId == null) {
            // Завершает метод без дальнейших действий
            return;
        }
        // Вызывает getItems у facilityComboBox в операции selectFacility
        facilityComboBox.getItems().stream()
                // Продолжает преобразование filter в selectFacility
                .filter(facilityItem -> facilityId.equals(facilityItem.getId()))
                // Продолжает преобразование findFirst в selectFacility
                .findFirst()
                // Продолжает преобразование ifPresent в selectFacility
                .ifPresent(facilityComboBox::setValue);
    }
}

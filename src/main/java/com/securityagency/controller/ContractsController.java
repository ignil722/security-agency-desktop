// Размещает класс в пакете com.securityagency.controller
package com.securityagency.controller;

// Подключает ContractDao для использования в ContractsController
import com.securityagency.dao.ContractDao;
// Подключает ContractDaoImpl для использования в ContractsController
import com.securityagency.dao.impl.ContractDaoImpl;
// Подключает ContractDetails для связи с ContractDaoImpl и таблица договоров
import com.securityagency.dto.ContractDetails;
// Подключает Contract для использования в ContractsController
import com.securityagency.model.Contract;
// Подключает AlertHelper для связи с диалог JavaFX и тексты ResourceBundle
import com.securityagency.util.AlertHelper;
// Подключает DialogManager для связи с FXML формы и EntityFormController
import com.securityagency.util.DialogManager;
// Подключает ReferenceData для связи с справочные коды моделей и файлы перевода
import com.securityagency.util.ReferenceData;
// Подключает SimpleObjectProperty для использования в ContractsController
import javafx.beans.property.SimpleObjectProperty;
// Подключает SimpleStringProperty для использования в ContractsController
import javafx.beans.property.SimpleStringProperty;
// Подключает FXCollections для использования в ContractsController
import javafx.collections.FXCollections;
// Подключает ObservableList для использования в ContractsController
import javafx.collections.ObservableList;
// Подключает FXML для использования в ContractsController
import javafx.fxml.FXML;
// Подключает Initializable для использования в ContractsController
import javafx.fxml.Initializable;
// Подключает Button для использования в ContractsController
import javafx.scene.control.Button;
// Подключает Label для использования в ContractsController
import javafx.scene.control.Label;
// Подключает TableColumn для использования в ContractsController
import javafx.scene.control.TableColumn;
// Подключает TableView для использования в ContractsController
import javafx.scene.control.TableView;
// Подключает TextField для использования в ContractsController
import javafx.scene.control.TextField;
// Подключает Window для использования в ContractsController
import javafx.stage.Window;
// Подключает Logger для использования в ContractsController
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает BigDecimal для использования в ContractsController
import java.math.BigDecimal;
// Подключает URL для использования в ContractsController
import java.net.URL;
// Подключает LocalDate для использования в ContractsController
import java.time.LocalDate;
// Подключает Collection для использования в ContractsController
import java.util.Collection;
// Подключает Optional для использования в ContractsController
import java.util.Optional;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Показывает договоры и обрабатывает создание, изменение, удаление и повторную загрузку записей.
 */
// Объявляет ContractsController. Связи: FXML реестра, TableView и ContractDao
public class ContractsController implements Initializable {

    // Связывает операцию ContractsController с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(ContractsController.class);

    // Заполняет contractDao на шаге ContractsController
    private final ContractDao contractDao = new ContractDaoImpl();
    // Заполняет contractItems на шаге ContractsController
    private final ObservableList<ContractDetails> contractItems = FXCollections.observableArrayList();

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет contractTable для FXML реестра, TableView и ContractDao
    private TableView<ContractDetails> contractTable;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет contractIdColumn для FXML реестра, TableView и ContractDao
    private TableColumn<ContractDetails, Long> contractIdColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clientNameColumn для FXML реестра, TableView и ContractDao
    private TableColumn<ContractDetails, String> clientNameColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет guardNameColumn для FXML реестра, TableView и ContractDao
    private TableColumn<ContractDetails, String> guardNameColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет facilityTitleColumn для FXML реестра, TableView и ContractDao
    private TableColumn<ContractDetails, String> facilityTitleColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет startDateColumn для FXML реестра, TableView и ContractDao
    private TableColumn<ContractDetails, LocalDate> startDateColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет endDateColumn для FXML реестра, TableView и ContractDao
    private TableColumn<ContractDetails, LocalDate> endDateColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет monthlyFeeColumn для FXML реестра, TableView и ContractDao
    private TableColumn<ContractDetails, String> monthlyFeeColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет statusColumn для FXML реестра, TableView и ContractDao
    private TableColumn<ContractDetails, String> statusColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет searchField для FXML реестра, TableView и ContractDao
    private TextField searchField;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clearSearchButton для FXML реестра, TableView и ContractDao
    private Button clearSearchButton;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет searchResultCount для FXML реестра, TableView и ContractDao
    private Label searchResultCount;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет contractStatusLabel для FXML реестра, TableView и ContractDao
    private Label contractStatusLabel;

    // Объявляет bundle для FXML реестра, TableView и ContractDao
    private ResourceBundle bundle;

    /**
     * Инициализирует элементы вкладки договоров.
     *
     * @param location адрес FXML-ресурса
     * @param resources пакет локализации
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Привязывает элементы FXML и подготавливает начальное состояние
    public void initialize(URL location, ResourceBundle resources) {
        // Настраиваем таблицу и загружаем договоры вместе с именами связанных записей.
        // Сохраняет bundle экземпляра для FXML реестра, TableView и ContractDao
        this.bundle = resources;
        // Настраивает поля модели для столбцов TableView
        configureColumns();
        // Связывает список DAO и поля поиска FXML через TableSearch
        TableSearch.install(contractTable, contractItems, searchField, clearSearchButton, searchResultCount, resources);
        // Читает объединённые строки через ContractDao и обновляет таблицу
        loadContracts();
    }

    /**
     * Обновляет список договоров.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Заново читает реестр через DAO
    public void handleRefresh() {
        // Заново загружаем договоры из базы.
        // Читает объединённые строки через ContractDao и обновляет таблицу
        loadContracts();
    }

    /**
     * Открывает форму создания договора.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Принимает команду «Добавить» и открывает форму новой записи
    public void handleAdd() {
        // Создаём новый договор; подтверждённый результат формы сохраняем через DAO.
        // Заполняет contract на шаге handleAdd
        Contract contract = new Contract();
        // Вызывает setStartDate у contract в операции handleAdd
        contract.setStartDate(LocalDate.now());
        // Вызывает setEndDate у contract в операции handleAdd
        contract.setEndDate(LocalDate.now().plusMonths(6));
        // Вызывает setMonthlyFee у contract в операции handleAdd
        contract.setMonthlyFee(BigDecimal.ZERO);
        // Вызывает setStatus у contract в операции handleAdd
        contract.setStatus("ACTIVE");

        // Передаёт DialogManager FXML, локаль и модель для редактирования
        Optional<Contract> result = DialogManager.showEntityDialog(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Передаёт bundle как следующий аргумент вызова handleAdd
                bundle,
                // Указывает ресурс формы, который загружает FXMLLoader
                "/com/securityagency/view/contract-form.fxml",
                // Берёт перевод ключа dialog.contract.add из main_ru.properties или main_en.properties
                bundle.getString("dialog.contract.add"),
                // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
                (ContractFormController controller) -> controller.setEntity(contract)
        );
        // Вызывает ifPresent у result в операции handleAdd
        result.ifPresent(entity -> {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Вызывает setStatus у entity в операции handleAdd
                entity.setStatus(ReferenceData.normalizeContractStatus(entity.getStatus()));
                // Заполняет saved на шаге handleAdd
                Contract saved = contractDao.save(entity);
                // Читает объединённые строки через ContractDao и обновляет таблицу
                loadContracts();
                // Связывает операцию handleAdd с выводом SLF4J по настройкам logback.xml
                logger.info("Договор добавлен, id={}", saved.getId());
            // Перехватывает ошибку handleAdd для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.contract.save.error из main_ru.properties или main_en.properties
                        bundle.getString("message.contract.save.error"));
                // Связывает операцию handleAdd с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка добавления договора", exception);
            }
        });
    }

    /**
     * Открывает форму редактирования договора.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Принимает команду «Изменить» для выделенной строки
    public void handleEdit() {
        // Копируем договор перед редактированием, чтобы отмена не меняла исходные данные.
        // Читает или меняет выбор пользователя в таблице или списке JavaFX
        ContractDetails selected = contractTable.getSelectionModel().getSelectedItem();
        // Проверяет условие selected == null
        if (selected == null) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(getWindow(),
                    // Берёт перевод ключа alert.warning.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.warning.title"),
                    // Берёт перевод ключа message.contract.select из main_ru.properties или main_en.properties
                    bundle.getString("message.contract.select"));
            // Завершает метод без дальнейших действий
            return;
        }

        // Объявляет editableContract для FXML реестра, TableView и ContractDao
        Contract editableContract;
        // Начинает блок обработки ошибок следующих действий
        try {
            // Заполняет editableContract на шаге handleEdit
            editableContract = contractDao.findById(selected.getContractId());
            // Проверяет условие editableContract == null
            if (editableContract == null) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.contract.load.error из main_ru.properties или main_en.properties
                        bundle.getString("message.contract.load.error"));
                // Завершает метод без дальнейших действий
                return;
            }
        // Перехватывает ошибку handleEdit для обработки и записи в журнал
        } catch (RuntimeException exception) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showError(getWindow(),
                    // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.error.title"),
                    // Берёт перевод ключа message.contract.load.error из main_ru.properties или main_en.properties
                    bundle.getString("message.contract.load.error"));
            // Связывает операцию handleEdit с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка чтения договора для редактирования", exception);
            // Завершает метод без дальнейших действий
            return;
        }

        // Передаёт DialogManager FXML, локаль и модель для редактирования
        Optional<Contract> result = DialogManager.showEntityDialog(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Передаёт bundle как следующий аргумент вызова handleEdit
                bundle,
                // Указывает ресурс формы, который загружает FXMLLoader
                "/com/securityagency/view/contract-form.fxml",
                // Берёт перевод ключа dialog.contract.edit из main_ru.properties или main_en.properties
                bundle.getString("dialog.contract.edit"),
                // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
                (ContractFormController controller) -> controller.setEntity(copyContract(editableContract))
        );
        // Вызывает ifPresent у result в операции handleEdit
        result.ifPresent(entity -> {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Вызывает setStatus у entity в операции handleEdit
                entity.setStatus(ReferenceData.normalizeContractStatus(entity.getStatus()));
                // Заполняет updated на шаге handleEdit
                Contract updated = contractDao.update(entity);
                // Читает объединённые строки через ContractDao и обновляет таблицу
                loadContracts();
                // Связывает операцию handleEdit с выводом SLF4J по настройкам logback.xml
                logger.info("Договор обновлен, id={}", updated.getId());
            // Перехватывает ошибку handleEdit для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.contract.update.error из main_ru.properties или main_en.properties
                        bundle.getString("message.contract.update.error"));
                // Связывает операцию handleEdit с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка обновления договора", exception);
            }
        });
    }

    /**
     * Удаляет выбранный договор.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Обрабатывает команду «Удалить» и подтверждение
    public void handleDelete() {
        // Удаляем договор только после подтверждения пользователя.
        // Читает или меняет выбор пользователя в таблице или списке JavaFX
        ContractDetails selected = contractTable.getSelectionModel().getSelectedItem();
        // Проверяет условие selected == null
        if (selected == null) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(getWindow(),
                    // Берёт перевод ключа alert.warning.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.warning.title"),
                    // Берёт перевод ключа message.contract.select из main_ru.properties или main_en.properties
                    bundle.getString("message.contract.select"));
            // Завершает метод без дальнейших действий
            return;
        }

        // Открывает сообщение или подтверждение через AlertHelper
        boolean confirmed = AlertHelper.showConfirmation(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Берёт перевод ключа alert.confirm.title из main_ru.properties или main_en.properties
                bundle.getString("alert.confirm.title"),
                // Берёт перевод ключа message.contract.delete.confirm из main_ru.properties или main_en.properties
                bundle.getString("message.contract.delete.confirm")
        );
        // Проверяет условие confirmed
        if (confirmed) {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Вызывает deleteById у contractDao в операции handleDelete
                contractDao.deleteById(selected.getContractId());
                // Читает объединённые строки через ContractDao и обновляет таблицу
                loadContracts();
                // Связывает операцию handleDelete с выводом SLF4J по настройкам logback.xml
                logger.info("Договор удален, id={}", selected.getContractId());
            // Перехватывает ошибку handleDelete для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.contract.delete.error из main_ru.properties или main_en.properties
                        bundle.getString("message.contract.delete.error"));
                // Связывает операцию handleDelete с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка удаления договора", exception);
            }
        }
    }

    /**
     * Настраивает отображение сведений о договоре и связанных клиенте, сотруднике и объекте.
     */
    // Настраивает отображение значений в столбцах FXML
    private void configureColumns() {
        // Колонки получают значения из ContractDetails с данными связанных таблиц.
        // Связывает столбец contractIdColumn со значением модели для отображения и поиска
        contractIdColumn.setCellValueFactory(cellData ->
                // Передаёт параметр или продолжение выражения для configureColumns
                new SimpleObjectProperty<>(cellData.getValue().getContractId()));
        // Связывает столбец clientNameColumn со значением модели для отображения и поиска
        clientNameColumn.setCellValueFactory(cellData ->
                // Передаёт управление SimpleStringProperty в этом классе
                new SimpleStringProperty(cellData.getValue().getClientFullName()));
        // Связывает столбец guardNameColumn со значением модели для отображения и поиска
        guardNameColumn.setCellValueFactory(cellData ->
                // Передаёт управление SimpleStringProperty в этом классе
                new SimpleStringProperty(cellData.getValue().getGuardFullName()));
        // Связывает столбец facilityTitleColumn со значением модели для отображения и поиска
        facilityTitleColumn.setCellValueFactory(cellData ->
                // Передаёт управление SimpleStringProperty в этом классе
                new SimpleStringProperty(cellData.getValue().getFacilityTitle()));
        // Связывает столбец startDateColumn со значением модели для отображения и поиска
        startDateColumn.setCellValueFactory(cellData ->
                // Передаёт параметр или продолжение выражения для configureColumns
                new SimpleObjectProperty<>(cellData.getValue().getStartDate()));
        // Связывает столбец endDateColumn со значением модели для отображения и поиска
        endDateColumn.setCellValueFactory(cellData ->
                // Передаёт параметр или продолжение выражения для configureColumns
                new SimpleObjectProperty<>(cellData.getValue().getEndDate()));
        // Связывает столбец monthlyFeeColumn со значением модели для отображения и поиска
        monthlyFeeColumn.setCellValueFactory(cellData ->
                // Передаёт управление SimpleStringProperty в этом классе
                new SimpleStringProperty(ReferenceData.formatMoney(
                        // Вызывает getValue у cellData в операции configureColumns
                        cellData.getValue().getMonthlyFee(), bundle.getLocale())));
        // Связывает столбец statusColumn со значением модели для отображения и поиска
        statusColumn.setCellValueFactory(cellData ->
                // Передаёт управление SimpleStringProperty в этом классе
                new SimpleStringProperty(ReferenceData.localizeContractStatus(
                        // Вызывает getValue у cellData в операции configureColumns
                        cellData.getValue().getStatus(), bundle)));
    }

    /**
     * Загружает подробные сведения о договорах из базы и обновляет таблицу.
     */
    // Получает строки через DAO и обновляет таблицу (loadContracts)
    private void loadContracts() {
        // Запрашиваем договоры вместе с данными клиента, сотрудника и объекта.
        // Начинает блок обработки ошибок следующих действий
        try {
            // Заполняет contracts на шаге loadContracts
            Collection<ContractDetails> contracts = contractDao.findDetailedContracts();
            // Заменяет содержимое наблюдаемого списка и обновляет видимый реестр
            contractItems.setAll(contracts);
            // Берёт перевод ключа label.status.loaded из main_ru.properties или main_en.properties
            contractStatusLabel.setText(bundle.getString("label.status.loaded") + " " + contracts.size());
            // Связывает операцию loadContracts с выводом SLF4J по настройкам logback.xml
            logger.info("Вкладка договоров обновлена, записей={}", contracts.size());
        // Перехватывает ошибку loadContracts для обработки и записи в журнал
        } catch (RuntimeException exception) {
            // Берёт перевод ключа message.load.error из main_ru.properties или main_en.properties
            contractStatusLabel.setText(bundle.getString("message.load.error"));
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showError(getWindow(),
                    // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.error.title"),
                    // Берёт перевод ключа message.load.error из main_ru.properties или main_en.properties
                    bundle.getString("message.load.error"));
            // Связывает операцию loadContracts с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка загрузки вкладки договоров", exception);
        }
    }

    /**
     * Создаёт копию договора для безопасного редактирования до подтверждения формы.
     */
    // Копирует модель для редактирования без изменения строки до подтверждения (copyContract)
    private Contract copyContract(Contract source) {
        // Копируем поля договора, чтобы форма редактирования работала с отдельным объектом.
        // Передаёт управление Contract в этом классе
        return new Contract(
                // Вызывает getId у source в операции copyContract
                source.getId(),
                // Вызывает getClientId у source в операции copyContract
                source.getClientId(),
                // Вызывает getGuardId у source в операции copyContract
                source.getGuardId(),
                // Вызывает getFacilityId у source в операции copyContract
                source.getFacilityId(),
                // Вызывает getStartDate у source в операции copyContract
                source.getStartDate(),
                // Вызывает getEndDate у source в операции copyContract
                source.getEndDate(),
                // Вызывает getMonthlyFee у source в операции copyContract
                source.getMonthlyFee(),
                // Вызывает getStatus у source в операции copyContract
                source.getStatus()
        );
    }

    /**
     * Возвращает родительское окно таблицы договоров, если она уже размещена на сцене.
     */
    // Передаёт главное окно в качестве владельца диалога
    private Window getWindow() {
        // Возвращает вычисленное значение из getWindow
        return contractTable.getScene() == null ? null : contractTable.getScene().getWindow();
    }
}

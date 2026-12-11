// Размещает класс в пакете com.securityagency.controller
package com.securityagency.controller;

// Подключает FacilityDao для использования в FacilitiesController
import com.securityagency.dao.FacilityDao;
// Подключает FacilityDaoImpl для использования в FacilitiesController
import com.securityagency.dao.impl.FacilityDaoImpl;
// Подключает Facility для использования в FacilitiesController
import com.securityagency.model.Facility;
// Подключает AlertHelper для связи с диалог JavaFX и тексты ResourceBundle
import com.securityagency.util.AlertHelper;
// Подключает DialogManager для связи с FXML формы и EntityFormController
import com.securityagency.util.DialogManager;
// Подключает ReferenceData для связи с справочные коды моделей и файлы перевода
import com.securityagency.util.ReferenceData;
// Подключает SimpleObjectProperty для использования в FacilitiesController
import javafx.beans.property.SimpleObjectProperty;
// Подключает SimpleStringProperty для использования в FacilitiesController
import javafx.beans.property.SimpleStringProperty;
// Подключает FXCollections для использования в FacilitiesController
import javafx.collections.FXCollections;
// Подключает ObservableList для использования в FacilitiesController
import javafx.collections.ObservableList;
// Подключает FXML для использования в FacilitiesController
import javafx.fxml.FXML;
// Подключает Initializable для использования в FacilitiesController
import javafx.fxml.Initializable;
// Подключает Button для использования в FacilitiesController
import javafx.scene.control.Button;
// Подключает Label для использования в FacilitiesController
import javafx.scene.control.Label;
// Подключает TableColumn для использования в FacilitiesController
import javafx.scene.control.TableColumn;
// Подключает TableView для использования в FacilitiesController
import javafx.scene.control.TableView;
// Подключает TextField для использования в FacilitiesController
import javafx.scene.control.TextField;
// Подключает Window для использования в FacilitiesController
import javafx.stage.Window;
// Подключает Logger для использования в FacilitiesController
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает URL для использования в FacilitiesController
import java.net.URL;
// Подключает Collection для использования в FacilitiesController
import java.util.Collection;
// Подключает Optional для использования в FacilitiesController
import java.util.Optional;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Показывает объекты охраны и обрабатывает добавление, изменение, удаление и обновление списка.
 */
// Объявляет FacilitiesController. Связи: FXML реестра, TableView и FacilityDao
public class FacilitiesController implements Initializable {

    // Связывает операцию FacilitiesController с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(FacilitiesController.class);

    // Заполняет facilityDao на шаге FacilitiesController
    private final FacilityDao facilityDao = new FacilityDaoImpl();
    // Заполняет facilities на шаге FacilitiesController
    private final ObservableList<Facility> facilities = FXCollections.observableArrayList();

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет facilityTable для FXML реестра, TableView и FacilityDao
    private TableView<Facility> facilityTable;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет facilityIdColumn для FXML реестра, TableView и FacilityDao
    private TableColumn<Facility, Long> facilityIdColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет facilityTitleColumn для FXML реестра, TableView и FacilityDao
    private TableColumn<Facility, String> facilityTitleColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет facilityAddressColumn для FXML реестра, TableView и FacilityDao
    private TableColumn<Facility, String> facilityAddressColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет facilitySecurityLevelColumn для FXML реестра, TableView и FacilityDao
    private TableColumn<Facility, String> facilitySecurityLevelColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет searchField для FXML реестра, TableView и FacilityDao
    private TextField searchField;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clearSearchButton для FXML реестра, TableView и FacilityDao
    private Button clearSearchButton;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет searchResultCount для FXML реестра, TableView и FacilityDao
    private Label searchResultCount;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет facilityStatusLabel для FXML реестра, TableView и FacilityDao
    private Label facilityStatusLabel;

    // Объявляет bundle для FXML реестра, TableView и FacilityDao
    private ResourceBundle bundle;

    /**
     * Инициализирует элементы вкладки объектов.
     *
     * @param location адрес FXML-ресурса
     * @param resources пакет локализации
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Привязывает элементы FXML и подготавливает начальное состояние
    public void initialize(URL location, ResourceBundle resources) {
        // Настраиваем колонки, подключаем список объектов к таблице и загружаем записи.
        // Сохраняет bundle экземпляра для FXML реестра, TableView и FacilityDao
        this.bundle = resources;
        // Настраивает поля модели для столбцов TableView
        configureColumns();
        // Связывает список DAO и поля поиска FXML через TableSearch
        TableSearch.install(facilityTable, facilities, searchField, clearSearchButton, searchResultCount, resources);
        // Читает объекты через FacilityDao и обновляет таблицу
        loadFacilities();
    }

    /**
     * Обновляет список объектов.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Заново читает реестр через DAO
    public void handleRefresh() {
        // Повторно загружаем объекты охраны из базы.
        // Читает объекты через FacilityDao и обновляет таблицу
        loadFacilities();
    }

    /**
     * Открывает форму создания объекта.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Принимает команду «Добавить» и открывает форму новой записи
    public void handleAdd() {
        // Открываем форму нового объекта и сохраняем его после подтверждения.
        // Заполняет facility на шаге handleAdd
        Facility facility = new Facility();
        // Передаёт DialogManager FXML, локаль и модель для редактирования
        Optional<Facility> result = DialogManager.showEntityDialog(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Передаёт bundle как следующий аргумент вызова handleAdd
                bundle,
                // Указывает ресурс формы, который загружает FXMLLoader
                "/com/securityagency/view/facility-form.fxml",
                // Берёт перевод ключа dialog.facility.add из main_ru.properties или main_en.properties
                bundle.getString("dialog.facility.add"),
                // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
                (FacilityFormController controller) -> controller.setEntity(facility)
        );
        // Вызывает ifPresent у result в операции handleAdd
        result.ifPresent(entity -> {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Вызывает setSecurityLevel у entity в операции handleAdd
                entity.setSecurityLevel(ReferenceData.normalizeSecurityLevel(entity.getSecurityLevel()));
                // Заполняет saved на шаге handleAdd
                Facility saved = facilityDao.save(entity);
                // Читает объекты через FacilityDao и обновляет таблицу
                loadFacilities();
                // Связывает операцию handleAdd с выводом SLF4J по настройкам logback.xml
                logger.info("Объект охраны добавлен, id={}", saved.getId());
            // Перехватывает ошибку handleAdd для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.facility.save.error из main_ru.properties или main_en.properties
                        bundle.getString("message.facility.save.error"));
                // Связывает операцию handleAdd с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка добавления объекта охраны", exception);
            }
        });
    }

    /**
     * Открывает форму редактирования объекта.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Принимает команду «Изменить» для выделенной строки
    public void handleEdit() {
        // Передаём в форму копию объекта, поэтому отмена не меняет исходную запись.
        // Читает или меняет выбор пользователя в таблице или списке JavaFX
        Facility selected = facilityTable.getSelectionModel().getSelectedItem();
        // Проверяет условие selected == null
        if (selected == null) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(getWindow(),
                    // Берёт перевод ключа alert.warning.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.warning.title"),
                    // Берёт перевод ключа message.facility.select из main_ru.properties или main_en.properties
                    bundle.getString("message.facility.select"));
            // Завершает метод без дальнейших действий
            return;
        }
        // Заполняет editableFacility на шаге handleEdit
        Facility editableFacility = copyFacility(selected);
        // Передаёт DialogManager FXML, локаль и модель для редактирования
        Optional<Facility> result = DialogManager.showEntityDialog(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Передаёт bundle как следующий аргумент вызова handleEdit
                bundle,
                // Указывает ресурс формы, который загружает FXMLLoader
                "/com/securityagency/view/facility-form.fxml",
                // Берёт перевод ключа dialog.facility.edit из main_ru.properties или main_en.properties
                bundle.getString("dialog.facility.edit"),
                // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
                (FacilityFormController controller) -> controller.setEntity(editableFacility)
        );
        // Вызывает ifPresent у result в операции handleEdit
        result.ifPresent(entity -> {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Вызывает setSecurityLevel у entity в операции handleEdit
                entity.setSecurityLevel(ReferenceData.normalizeSecurityLevel(entity.getSecurityLevel()));
                // Заполняет updated на шаге handleEdit
                Facility updated = facilityDao.update(entity);
                // Читает объекты через FacilityDao и обновляет таблицу
                loadFacilities();
                // Связывает операцию handleEdit с выводом SLF4J по настройкам logback.xml
                logger.info("Объект охраны обновлен, id={}", updated.getId());
            // Перехватывает ошибку handleEdit для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.facility.update.error из main_ru.properties или main_en.properties
                        bundle.getString("message.facility.update.error"));
                // Связывает операцию handleEdit с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка обновления объекта охраны", exception);
            }
        });
    }

    /**
     * Удаляет выбранный объект.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Обрабатывает команду «Удалить» и подтверждение
    public void handleDelete() {
        // Перед удалением объекта показываем запрос подтверждения.
        // Читает или меняет выбор пользователя в таблице или списке JavaFX
        Facility selected = facilityTable.getSelectionModel().getSelectedItem();
        // Проверяет условие selected == null
        if (selected == null) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(getWindow(),
                    // Берёт перевод ключа alert.warning.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.warning.title"),
                    // Берёт перевод ключа message.facility.select из main_ru.properties или main_en.properties
                    bundle.getString("message.facility.select"));
            // Завершает метод без дальнейших действий
            return;
        }

        // Открывает сообщение или подтверждение через AlertHelper
        boolean confirmed = AlertHelper.showConfirmation(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Берёт перевод ключа alert.confirm.title из main_ru.properties или main_en.properties
                bundle.getString("alert.confirm.title"),
                // Берёт перевод ключа message.facility.delete.confirm из main_ru.properties или main_en.properties
                bundle.getString("message.facility.delete.confirm")
        );
        // Проверяет условие confirmed
        if (confirmed) {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Вызывает deleteById у facilityDao в операции handleDelete
                facilityDao.deleteById(selected.getId());
                // Читает объекты через FacilityDao и обновляет таблицу
                loadFacilities();
                // Связывает операцию handleDelete с выводом SLF4J по настройкам logback.xml
                logger.info("Объект охраны удален, id={}", selected.getId());
            // Перехватывает ошибку handleDelete для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.facility.delete.error из main_ru.properties или main_en.properties
                        bundle.getString("message.facility.delete.error"));
                // Связывает операцию handleDelete с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка удаления объекта охраны", exception);
            }
        }
    }

    /**
     * Связывает колонки таблицы объектов охраны с моделью Facility и локализует уровень охраны.
     */
    // Настраивает отображение значений в столбцах FXML
    private void configureColumns() {
        // Связываем колонки таблицы со свойствами модели Facility.
        // Связывает столбец facilityIdColumn со значением модели для отображения и поиска
        facilityIdColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));
        // Связывает столбец facilityTitleColumn со значением модели для отображения и поиска
        facilityTitleColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTitle()));
        // Связывает столбец facilityAddressColumn со значением модели для отображения и поиска
        facilityAddressColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getAddress()));
        // Связывает столбец facilitySecurityLevelColumn со значением модели для отображения и поиска
        facilitySecurityLevelColumn.setCellValueFactory(cellData ->
                // Передаёт управление SimpleStringProperty в этом классе
                new SimpleStringProperty(ReferenceData.localizeSecurityLevel(
                        // Вызывает getValue у cellData в операции configureColumns
                        cellData.getValue().getSecurityLevel(), bundle)));
    }

    /**
     * Загружает объекты охраны из базы и обновляет таблицу и строку состояния.
     */
    // Получает строки через DAO и обновляет таблицу (loadFacilities)
    private void loadFacilities() {
        // Получаем объекты через DAO и обновляем список, связанный с таблицей.
        // Начинает блок обработки ошибок следующих действий
        try {
            // Заполняет facilityList на шаге loadFacilities
            Collection<Facility> facilityList = facilityDao.findAll();
            // Заменяет содержимое наблюдаемого списка и обновляет видимый реестр
            facilities.setAll(facilityList);
            // Берёт перевод ключа label.status.loaded из main_ru.properties или main_en.properties
            facilityStatusLabel.setText(bundle.getString("label.status.loaded") + " " + facilityList.size());
            // Связывает операцию loadFacilities с выводом SLF4J по настройкам logback.xml
            logger.info("Вкладка объектов охраны обновлена, записей={}", facilityList.size());
        // Перехватывает ошибку loadFacilities для обработки и записи в журнал
        } catch (RuntimeException exception) {
            // Берёт перевод ключа message.load.error из main_ru.properties или main_en.properties
            facilityStatusLabel.setText(bundle.getString("message.load.error"));
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showError(getWindow(),
                    // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.error.title"),
                    // Берёт перевод ключа message.load.error из main_ru.properties или main_en.properties
                    bundle.getString("message.load.error"));
            // Связывает операцию loadFacilities с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка загрузки вкладки объектов охраны", exception);
        }
    }

    /**
     * Создаёт копию объекта охраны, чтобы изменения формы применялись только после сохранения.
     */
    // Копирует модель для редактирования без изменения строки до подтверждения (copyFacility)
    private Facility copyFacility(Facility source) {
        // Создаём отдельный объект для формы редактирования.
        // Передаёт управление Facility в этом классе
        return new Facility(
                // Вызывает getId у source в операции copyFacility
                source.getId(),
                // Вызывает getTitle у source в операции copyFacility
                source.getTitle(),
                // Вызывает getAddress у source в операции copyFacility
                source.getAddress(),
                // Вызывает getSecurityLevel у source в операции copyFacility
                source.getSecurityLevel()
        );
    }

    /**
     * Возвращает окно, которому принадлежит таблица объектов, если сцена уже создана.
     */
    // Передаёт главное окно в качестве владельца диалога
    private Window getWindow() {
        // Возвращает вычисленное значение из getWindow
        return facilityTable.getScene() == null ? null : facilityTable.getScene().getWindow();
    }
}

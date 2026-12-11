// Размещает класс в пакете com.securityagency.controller
package com.securityagency.controller;

// Подключает GuardDao для использования в GuardsController
import com.securityagency.dao.GuardDao;
// Подключает GuardDaoImpl для использования в GuardsController
import com.securityagency.dao.impl.GuardDaoImpl;
// Подключает Guard для использования в GuardsController
import com.securityagency.model.Guard;
// Подключает AlertHelper для связи с диалог JavaFX и тексты ResourceBundle
import com.securityagency.util.AlertHelper;
// Подключает DialogManager для связи с FXML формы и EntityFormController
import com.securityagency.util.DialogManager;
// Подключает ReferenceData для связи с справочные коды моделей и файлы перевода
import com.securityagency.util.ReferenceData;
// Подключает SimpleObjectProperty для использования в GuardsController
import javafx.beans.property.SimpleObjectProperty;
// Подключает SimpleStringProperty для использования в GuardsController
import javafx.beans.property.SimpleStringProperty;
// Подключает FXCollections для использования в GuardsController
import javafx.collections.FXCollections;
// Подключает ObservableList для использования в GuardsController
import javafx.collections.ObservableList;
// Подключает FXML для использования в GuardsController
import javafx.fxml.FXML;
// Подключает Initializable для использования в GuardsController
import javafx.fxml.Initializable;
// Подключает Button для использования в GuardsController
import javafx.scene.control.Button;
// Подключает Label для использования в GuardsController
import javafx.scene.control.Label;
// Подключает TableColumn для использования в GuardsController
import javafx.scene.control.TableColumn;
// Подключает TableView для использования в GuardsController
import javafx.scene.control.TableView;
// Подключает TextField для использования в GuardsController
import javafx.scene.control.TextField;
// Подключает Window для использования в GuardsController
import javafx.stage.Window;
// Подключает Logger для использования в GuardsController
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает URL для использования в GuardsController
import java.net.URL;
// Подключает Collection для использования в GuardsController
import java.util.Collection;
// Подключает Optional для использования в GuardsController
import java.util.Optional;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Показывает сотрудников охраны и обрабатывает добавление, изменение, удаление и обновление записей.
 */
// Объявляет GuardsController. Связи: FXML реестра, TableView и GuardDao
public class GuardsController implements Initializable {

    // Связывает операцию GuardsController с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(GuardsController.class);

    // Заполняет guardDao на шаге GuardsController
    private final GuardDao guardDao = new GuardDaoImpl();
    // Заполняет guards на шаге GuardsController
    private final ObservableList<Guard> guards = FXCollections.observableArrayList();

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет guardTable для FXML реестра, TableView и GuardDao
    private TableView<Guard> guardTable;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет guardIdColumn для FXML реестра, TableView и GuardDao
    private TableColumn<Guard, Long> guardIdColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет guardFirstNameColumn для FXML реестра, TableView и GuardDao
    private TableColumn<Guard, String> guardFirstNameColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет guardLastNameColumn для FXML реестра, TableView и GuardDao
    private TableColumn<Guard, String> guardLastNameColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет guardPhoneColumn для FXML реестра, TableView и GuardDao
    private TableColumn<Guard, String> guardPhoneColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет guardRankColumn для FXML реестра, TableView и GuardDao
    private TableColumn<Guard, String> guardRankColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет searchField для FXML реестра, TableView и GuardDao
    private TextField searchField;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clearSearchButton для FXML реестра, TableView и GuardDao
    private Button clearSearchButton;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет searchResultCount для FXML реестра, TableView и GuardDao
    private Label searchResultCount;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет guardStatusLabel для FXML реестра, TableView и GuardDao
    private Label guardStatusLabel;

    // Объявляет bundle для FXML реестра, TableView и GuardDao
    private ResourceBundle bundle;

    /**
     * Инициализирует элементы вкладки охранников.
     *
     * @param location адрес FXML-ресурса
     * @param resources пакет локализации
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Привязывает элементы FXML и подготавливает начальное состояние
    public void initialize(URL location, ResourceBundle resources) {
        // Настраиваем колонки, подключаем список сотрудников и загружаем записи.
        // Сохраняет bundle экземпляра для FXML реестра, TableView и GuardDao
        this.bundle = resources;
        // Настраивает поля модели для столбцов TableView
        configureColumns();
        // Связывает список DAO и поля поиска FXML через TableSearch
        TableSearch.install(guardTable, guards, searchField, clearSearchButton, searchResultCount, resources);
        // Читает охранников через GuardDao и обновляет таблицу
        loadGuards();
    }

    /**
     * Обновляет список охранников.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Заново читает реестр через DAO
    public void handleRefresh() {
        // Заново читаем список сотрудников охраны из базы.
        // Читает охранников через GuardDao и обновляет таблицу
        loadGuards();
    }

    /**
     * Открывает форму создания охранника.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Принимает команду «Добавить» и открывает форму новой записи
    public void handleAdd() {
        // Открываем форму нового сотрудника и сохраняем данные после подтверждения.
        // Заполняет guard на шаге handleAdd
        Guard guard = new Guard();
        // Передаёт DialogManager FXML, локаль и модель для редактирования
        Optional<Guard> result = DialogManager.showEntityDialog(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Передаёт bundle как следующий аргумент вызова handleAdd
                bundle,
                // Указывает ресурс формы, который загружает FXMLLoader
                "/com/securityagency/view/guard-form.fxml",
                // Берёт перевод ключа dialog.guard.add из main_ru.properties или main_en.properties
                bundle.getString("dialog.guard.add"),
                // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
                (GuardFormController controller) -> controller.setEntity(guard)
        );
        // Вызывает ifPresent у result в операции handleAdd
        result.ifPresent(entity -> {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Вызывает setQualificationRank у entity в операции handleAdd
                entity.setQualificationRank(ReferenceData.normalizeGuardRank(entity.getQualificationRank()));
                // Заполняет saved на шаге handleAdd
                Guard saved = guardDao.save(entity);
                // Читает охранников через GuardDao и обновляет таблицу
                loadGuards();
                // Связывает операцию handleAdd с выводом SLF4J по настройкам logback.xml
                logger.info("Охранник добавлен, id={}", saved.getId());
            // Перехватывает ошибку handleAdd для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.guard.save.error из main_ru.properties или main_en.properties
                        bundle.getString("message.guard.save.error"));
                // Связывает операцию handleAdd с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка добавления охранника", exception);
            }
        });
    }

    /**
     * Открывает форму редактирования охранника.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Принимает команду «Изменить» для выделенной строки
    public void handleEdit() {
        // Редактируем копию сотрудника, чтобы можно было отменить форму без изменений.
        // Читает или меняет выбор пользователя в таблице или списке JavaFX
        Guard selected = guardTable.getSelectionModel().getSelectedItem();
        // Проверяет условие selected == null
        if (selected == null) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(getWindow(),
                    // Берёт перевод ключа alert.warning.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.warning.title"),
                    // Берёт перевод ключа message.guard.select из main_ru.properties или main_en.properties
                    bundle.getString("message.guard.select"));
            // Завершает метод без дальнейших действий
            return;
        }
        // Заполняет editableGuard на шаге handleEdit
        Guard editableGuard = copyGuard(selected);
        // Передаёт DialogManager FXML, локаль и модель для редактирования
        Optional<Guard> result = DialogManager.showEntityDialog(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Передаёт bundle как следующий аргумент вызова handleEdit
                bundle,
                // Указывает ресурс формы, который загружает FXMLLoader
                "/com/securityagency/view/guard-form.fxml",
                // Берёт перевод ключа dialog.guard.edit из main_ru.properties или main_en.properties
                bundle.getString("dialog.guard.edit"),
                // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
                (GuardFormController controller) -> controller.setEntity(editableGuard)
        );
        // Вызывает ifPresent у result в операции handleEdit
        result.ifPresent(entity -> {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Вызывает setQualificationRank у entity в операции handleEdit
                entity.setQualificationRank(ReferenceData.normalizeGuardRank(entity.getQualificationRank()));
                // Заполняет updated на шаге handleEdit
                Guard updated = guardDao.update(entity);
                // Читает охранников через GuardDao и обновляет таблицу
                loadGuards();
                // Связывает операцию handleEdit с выводом SLF4J по настройкам logback.xml
                logger.info("Охранник обновлен, id={}", updated.getId());
            // Перехватывает ошибку handleEdit для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.guard.update.error из main_ru.properties или main_en.properties
                        bundle.getString("message.guard.update.error"));
                // Связывает операцию handleEdit с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка обновления охранника", exception);
            }
        });
    }

    /**
     * Удаляет выбранного охранника.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Обрабатывает команду «Удалить» и подтверждение
    public void handleDelete() {
        // Удаляем сотрудника только после подтверждения действия.
        // Читает или меняет выбор пользователя в таблице или списке JavaFX
        Guard selected = guardTable.getSelectionModel().getSelectedItem();
        // Проверяет условие selected == null
        if (selected == null) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(getWindow(),
                    // Берёт перевод ключа alert.warning.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.warning.title"),
                    // Берёт перевод ключа message.guard.select из main_ru.properties или main_en.properties
                    bundle.getString("message.guard.select"));
            // Завершает метод без дальнейших действий
            return;
        }

        // Открывает сообщение или подтверждение через AlertHelper
        boolean confirmed = AlertHelper.showConfirmation(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Берёт перевод ключа alert.confirm.title из main_ru.properties или main_en.properties
                bundle.getString("alert.confirm.title"),
                // Берёт перевод ключа message.guard.delete.confirm из main_ru.properties или main_en.properties
                bundle.getString("message.guard.delete.confirm")
        );
        // Проверяет условие confirmed
        if (confirmed) {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Вызывает deleteById у guardDao в операции handleDelete
                guardDao.deleteById(selected.getId());
                // Читает охранников через GuardDao и обновляет таблицу
                loadGuards();
                // Связывает операцию handleDelete с выводом SLF4J по настройкам logback.xml
                logger.info("Охранник удален, id={}", selected.getId());
            // Перехватывает ошибку handleDelete для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.guard.delete.error из main_ru.properties или main_en.properties
                        bundle.getString("message.guard.delete.error"));
                // Связывает операцию handleDelete с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка удаления охранника", exception);
            }
        }
    }

    /**
     * Связывает колонки таблицы сотрудников с моделью Guard и локализует квалификационный разряд.
     */
    // Настраивает отображение значений в столбцах FXML
    private void configureColumns() {
        // Для каждой колонки выбираем поле модели Guard, которое нужно показать.
        // Связывает столбец guardIdColumn со значением модели для отображения и поиска
        guardIdColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));
        // Связывает столбец guardFirstNameColumn со значением модели для отображения и поиска
        guardFirstNameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFirstName()));
        // Связывает столбец guardLastNameColumn со значением модели для отображения и поиска
        guardLastNameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getLastName()));
        // Связывает столбец guardPhoneColumn со значением модели для отображения и поиска
        guardPhoneColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPhone()));
        // Связывает столбец guardRankColumn со значением модели для отображения и поиска
        guardRankColumn.setCellValueFactory(cellData ->
                // Передаёт управление SimpleStringProperty в этом классе
                new SimpleStringProperty(ReferenceData.localizeGuardRank(
                        // Вызывает getValue у cellData в операции configureColumns
                        cellData.getValue().getQualificationRank(), bundle)));
    }

    /**
     * Загружает сотрудников охраны из базы и обновляет таблицу и строку состояния.
     */
    // Получает строки через DAO и обновляет таблицу (loadGuards)
    private void loadGuards() {
        // Загружаем сотрудников через DAO и обновляем ObservableList таблицы.
        // Начинает блок обработки ошибок следующих действий
        try {
            // Заполняет guardList на шаге loadGuards
            Collection<Guard> guardList = guardDao.findAll();
            // Заменяет содержимое наблюдаемого списка и обновляет видимый реестр
            guards.setAll(guardList);
            // Берёт перевод ключа label.status.loaded из main_ru.properties или main_en.properties
            guardStatusLabel.setText(bundle.getString("label.status.loaded") + " " + guardList.size());
            // Связывает операцию loadGuards с выводом SLF4J по настройкам logback.xml
            logger.info("Вкладка охранников обновлена, записей={}", guardList.size());
        // Перехватывает ошибку loadGuards для обработки и записи в журнал
        } catch (RuntimeException exception) {
            // Берёт перевод ключа message.load.error из main_ru.properties или main_en.properties
            guardStatusLabel.setText(bundle.getString("message.load.error"));
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showError(getWindow(),
                    // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.error.title"),
                    // Берёт перевод ключа message.load.error из main_ru.properties или main_en.properties
                    bundle.getString("message.load.error"));
            // Связывает операцию loadGuards с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка загрузки вкладки охранников", exception);
        }
    }

    /**
     * Создаёт копию сотрудника охраны для редактирования без изменения исходной записи до сохранения.
     */
    // Копирует модель для редактирования без изменения строки до подтверждения (copyGuard)
    private Guard copyGuard(Guard source) {
        // Копируем поля сотрудника перед редактированием.
        // Передаёт управление Guard в этом классе
        return new Guard(
                // Вызывает getId у source в операции copyGuard
                source.getId(),
                // Вызывает getFirstName у source в операции copyGuard
                source.getFirstName(),
                // Вызывает getLastName у source в операции copyGuard
                source.getLastName(),
                // Вызывает getPhone у source в операции copyGuard
                source.getPhone(),
                // Вызывает getQualificationRank у source в операции copyGuard
                source.getQualificationRank()
        );
    }

    /**
     * Возвращает окно, которому принадлежит таблица сотрудников, если сцена уже создана.
     */
    // Передаёт главное окно в качестве владельца диалога
    private Window getWindow() {
        // Возвращает вычисленное значение из getWindow
        return guardTable.getScene() == null ? null : guardTable.getScene().getWindow();
    }
}

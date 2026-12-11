// Размещает класс в пакете com.securityagency.controller
package com.securityagency.controller;

// Подключает ClientDao для использования в ClientsController
import com.securityagency.dao.ClientDao;
// Подключает ClientDaoImpl для использования в ClientsController
import com.securityagency.dao.impl.ClientDaoImpl;
// Подключает Client для использования в ClientsController
import com.securityagency.model.Client;
// Подключает AlertHelper для связи с диалог JavaFX и тексты ResourceBundle
import com.securityagency.util.AlertHelper;
// Подключает DialogManager для связи с FXML формы и EntityFormController
import com.securityagency.util.DialogManager;
// Подключает SimpleObjectProperty для использования в ClientsController
import javafx.beans.property.SimpleObjectProperty;
// Подключает SimpleStringProperty для использования в ClientsController
import javafx.beans.property.SimpleStringProperty;
// Подключает FXCollections для использования в ClientsController
import javafx.collections.FXCollections;
// Подключает ObservableList для использования в ClientsController
import javafx.collections.ObservableList;
// Подключает FXML для использования в ClientsController
import javafx.fxml.FXML;
// Подключает Initializable для использования в ClientsController
import javafx.fxml.Initializable;
// Подключает Button для использования в ClientsController
import javafx.scene.control.Button;
// Подключает Label для использования в ClientsController
import javafx.scene.control.Label;
// Подключает TableColumn для использования в ClientsController
import javafx.scene.control.TableColumn;
// Подключает TableView для использования в ClientsController
import javafx.scene.control.TableView;
// Подключает TextField для использования в ClientsController
import javafx.scene.control.TextField;
// Подключает Window для использования в ClientsController
import javafx.stage.Window;
// Подключает Logger для использования в ClientsController
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает URL для использования в ClientsController
import java.net.URL;
// Подключает Collection для использования в ClientsController
import java.util.Collection;
// Подключает Optional для использования в ClientsController
import java.util.Optional;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Загружает клиентов в таблицу и обрабатывает добавление, изменение, удаление и обновление записей.
 */
// Объявляет ClientsController. Связи: FXML реестра, TableView и ClientDao
public class ClientsController implements Initializable {

    // Связывает операцию ClientsController с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(ClientsController.class);

    // Заполняет clientDao на шаге ClientsController
    private final ClientDao clientDao = new ClientDaoImpl();
    // Заполняет clients на шаге ClientsController
    private final ObservableList<Client> clients = FXCollections.observableArrayList();

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clientTable для FXML реестра, TableView и ClientDao
    private TableView<Client> clientTable;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clientIdColumn для FXML реестра, TableView и ClientDao
    private TableColumn<Client, Long> clientIdColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clientFirstNameColumn для FXML реестра, TableView и ClientDao
    private TableColumn<Client, String> clientFirstNameColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clientLastNameColumn для FXML реестра, TableView и ClientDao
    private TableColumn<Client, String> clientLastNameColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clientPhoneColumn для FXML реестра, TableView и ClientDao
    private TableColumn<Client, String> clientPhoneColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clientEmailColumn для FXML реестра, TableView и ClientDao
    private TableColumn<Client, String> clientEmailColumn;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет searchField для FXML реестра, TableView и ClientDao
    private TextField searchField;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clearSearchButton для FXML реестра, TableView и ClientDao
    private Button clearSearchButton;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет searchResultCount для FXML реестра, TableView и ClientDao
    private Label searchResultCount;

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет clientStatusLabel для FXML реестра, TableView и ClientDao
    private Label clientStatusLabel;

    // Объявляет bundle для FXML реестра, TableView и ClientDao
    private ResourceBundle bundle;

    /**
     * Инициализирует элементы вкладки клиентов.
     *
     * @param location адрес FXML-ресурса
     * @param resources пакет локализации
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Привязывает элементы FXML и подготавливает начальное состояние
    public void initialize(URL location, ResourceBundle resources) {
        // Настраиваем колонки, подключаем список к таблице и загружаем данные.
        // Сохраняет bundle экземпляра для FXML реестра, TableView и ClientDao
        this.bundle = resources;
        // Настраивает поля модели для столбцов TableView
        configureColumns();
        // Связывает список DAO и поля поиска FXML через TableSearch
        TableSearch.install(clientTable, clients, searchField, clearSearchButton, searchResultCount, resources);
        // Читает клиентов через ClientDao и обновляет таблицу
        loadClients();
    }

    /**
     * Обновляет список клиентов.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Заново читает реестр через DAO
    public void handleRefresh() {
        // Повторно читаем записи из базы, чтобы показать актуальный список.
        // Читает клиентов через ClientDao и обновляет таблицу
        loadClients();
    }

    /**
     * Открывает форму создания клиента.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Принимает команду «Добавить» и открывает форму новой записи
    public void handleAdd() {
        // Открываем пустую форму; запись попадёт в базу только после подтверждения сохранения.
        // Заполняет client на шаге handleAdd
        Client client = new Client();
        // Передаёт DialogManager FXML, локаль и модель для редактирования
        Optional<Client> result = DialogManager.showEntityDialog(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Передаёт bundle как следующий аргумент вызова handleAdd
                bundle,
                // Указывает ресурс формы, который загружает FXMLLoader
                "/com/securityagency/view/client-form.fxml",
                // Берёт перевод ключа dialog.client.add из main_ru.properties или main_en.properties
                bundle.getString("dialog.client.add"),
                // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
                (ClientFormController controller) -> controller.setEntity(client)
        );
        // Вызывает ifPresent у result в операции handleAdd
        result.ifPresent(entity -> {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Заполняет saved на шаге handleAdd
                Client saved = clientDao.save(entity);
                // Читает клиентов через ClientDao и обновляет таблицу
                loadClients();
                // Связывает операцию handleAdd с выводом SLF4J по настройкам logback.xml
                logger.info("Новый клиент добавлен, id={}", saved.getId());
            // Перехватывает ошибку handleAdd для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.client.save.error из main_ru.properties или main_en.properties
                        bundle.getString("message.client.save.error"));
                // Связывает операцию handleAdd с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка добавления клиента", exception);
            }
        });
    }

    /**
     * Открывает форму редактирования клиента.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Принимает команду «Изменить» для выделенной строки
    public void handleEdit() {
        // Редактируем копию выбранного клиента: отмена диалога не изменит исходную запись.
        // Читает или меняет выбор пользователя в таблице или списке JavaFX
        Client selected = clientTable.getSelectionModel().getSelectedItem();
        // Проверяет условие selected == null
        if (selected == null) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(getWindow(),
                    // Берёт перевод ключа alert.warning.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.warning.title"),
                    // Берёт перевод ключа message.client.select из main_ru.properties или main_en.properties
                    bundle.getString("message.client.select"));
            // Завершает метод без дальнейших действий
            return;
        }
        // Заполняет editableClient на шаге handleEdit
        Client editableClient = copyClient(selected);
        // Передаёт DialogManager FXML, локаль и модель для редактирования
        Optional<Client> result = DialogManager.showEntityDialog(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Передаёт bundle как следующий аргумент вызова handleEdit
                bundle,
                // Указывает ресурс формы, который загружает FXMLLoader
                "/com/securityagency/view/client-form.fxml",
                // Берёт перевод ключа dialog.client.edit из main_ru.properties или main_en.properties
                bundle.getString("dialog.client.edit"),
                // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
                (ClientFormController controller) -> controller.setEntity(editableClient)
        );
        // Вызывает ifPresent у result в операции handleEdit
        result.ifPresent(entity -> {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Заполняет updated на шаге handleEdit
                Client updated = clientDao.update(entity);
                // Читает клиентов через ClientDao и обновляет таблицу
                loadClients();
                // Связывает операцию handleEdit с выводом SLF4J по настройкам logback.xml
                logger.info("Клиент обновлен, id={}", updated.getId());
            // Перехватывает ошибку handleEdit для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.client.update.error из main_ru.properties или main_en.properties
                        bundle.getString("message.client.update.error"));
                // Связывает операцию handleEdit с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка обновления клиента", exception);
            }
        });
    }

    /**
     * Удаляет выбранного клиента.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Обрабатывает команду «Удалить» и подтверждение
    public void handleDelete() {
        // Перед удалением просим подтверждение, затем удаляем запись через DAO.
        // Читает или меняет выбор пользователя в таблице или списке JavaFX
        Client selected = clientTable.getSelectionModel().getSelectedItem();
        // Проверяет условие selected == null
        if (selected == null) {
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showWarning(getWindow(),
                    // Берёт перевод ключа alert.warning.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.warning.title"),
                    // Берёт перевод ключа message.client.select из main_ru.properties или main_en.properties
                    bundle.getString("message.client.select"));
            // Завершает метод без дальнейших действий
            return;
        }

        // Открывает сообщение или подтверждение через AlertHelper
        boolean confirmed = AlertHelper.showConfirmation(
                // Передаёт главное окно в качестве владельца диалога
                getWindow(),
                // Берёт перевод ключа alert.confirm.title из main_ru.properties или main_en.properties
                bundle.getString("alert.confirm.title"),
                // Берёт перевод ключа message.client.delete.confirm из main_ru.properties или main_en.properties
                bundle.getString("message.client.delete.confirm")
        );
        // Проверяет условие confirmed
        if (confirmed) {
            // Начинает блок обработки ошибок следующих действий
            try {
                // Вызывает deleteById у clientDao в операции handleDelete
                clientDao.deleteById(selected.getId());
                // Читает клиентов через ClientDao и обновляет таблицу
                loadClients();
                // Связывает операцию handleDelete с выводом SLF4J по настройкам logback.xml
                logger.info("Клиент удален, id={}", selected.getId());
            // Перехватывает ошибку handleDelete для обработки и записи в журнал
            } catch (RuntimeException exception) {
                // Открывает сообщение или подтверждение через AlertHelper
                AlertHelper.showError(getWindow(),
                        // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                        bundle.getString("alert.error.title"),
                        // Берёт перевод ключа message.client.delete.error из main_ru.properties или main_en.properties
                        bundle.getString("message.client.delete.error"));
                // Связывает операцию handleDelete с выводом SLF4J по настройкам logback.xml
                logger.error("Ошибка удаления клиента", exception);
            }
        }
    }

    /**
     * Связывает колонки таблицы клиентов со свойствами модели Client.
     */
    // Настраивает отображение значений в столбцах FXML
    private void configureColumns() {
        // Для каждой колонки задаём поле объекта Client, которое нужно отображать.
        // Связывает столбец clientIdColumn со значением модели для отображения и поиска
        clientIdColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));
        // Связывает столбец clientFirstNameColumn со значением модели для отображения и поиска
        clientFirstNameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFirstName()));
        // Связывает столбец clientLastNameColumn со значением модели для отображения и поиска
        clientLastNameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getLastName()));
        // Связывает столбец clientPhoneColumn со значением модели для отображения и поиска
        clientPhoneColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPhone()));
        // Связывает столбец clientEmailColumn со значением модели для отображения и поиска
        clientEmailColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));
    }

    /**
     * Загружает список клиентов из базы и обновляет таблицу и строку состояния.
     */
    // Получает строки через DAO и обновляет таблицу (loadClients)
    private void loadClients() {
        // Получаем клиентов через DAO и обновляем ObservableList, связанный с таблицей.
        // Начинает блок обработки ошибок следующих действий
        try {
            // Заполняет clientList на шаге loadClients
            Collection<Client> clientList = clientDao.findAll();
            // Заменяет содержимое наблюдаемого списка и обновляет видимый реестр
            clients.setAll(clientList);
            // Берёт перевод ключа label.status.loaded из main_ru.properties или main_en.properties
            clientStatusLabel.setText(bundle.getString("label.status.loaded") + " " + clientList.size());
            // Связывает операцию loadClients с выводом SLF4J по настройкам logback.xml
            logger.info("Вкладка клиентов обновлена, записей={}", clientList.size());
        // Перехватывает ошибку loadClients для обработки и записи в журнал
        } catch (RuntimeException exception) {
            // Берёт перевод ключа message.load.error из main_ru.properties или main_en.properties
            clientStatusLabel.setText(bundle.getString("message.load.error"));
            // Открывает сообщение или подтверждение через AlertHelper
            AlertHelper.showError(getWindow(),
                    // Берёт перевод ключа alert.error.title из main_ru.properties или main_en.properties
                    bundle.getString("alert.error.title"),
                    // Берёт перевод ключа message.load.error из main_ru.properties или main_en.properties
                    bundle.getString("message.load.error"));
            // Связывает операцию loadClients с выводом SLF4J по настройкам logback.xml
            logger.error("Ошибка загрузки вкладки клиентов", exception);
        }
    }

    /**
     * Создаёт копию клиента, чтобы редактирование формы не меняло исходную запись до сохранения.
     */
    // Копирует модель для редактирования без изменения строки до подтверждения (copyClient)
    private Client copyClient(Client source) {
        // Передаёт управление Client в этом классе
        return new Client(
                // Вызывает getId у source в операции copyClient
                source.getId(),
                // Вызывает getFirstName у source в операции copyClient
                source.getFirstName(),
                // Вызывает getLastName у source в операции copyClient
                source.getLastName(),
                // Вызывает getPhone у source в операции copyClient
                source.getPhone(),
                // Вызывает getEmail у source в операции copyClient
                source.getEmail()
        );
    }

    /**
     * Возвращает окно, которому принадлежит таблица клиентов, если сцена уже создана.
     */
    // Передаёт главное окно в качестве владельца диалога
    private Window getWindow() {
        // Возвращает вычисленное значение из getWindow
        return clientTable.getScene() == null ? null : clientTable.getScene().getWindow();
    }
}

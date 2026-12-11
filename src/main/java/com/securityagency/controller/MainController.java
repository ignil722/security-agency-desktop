// Размещает класс в пакете com.securityagency.controller
package com.securityagency.controller;

// Подключает MainApplication для связи с Launcher и main-view.fxml
import com.securityagency.app.MainApplication;
// Подключает LocaleOption для использования в MainController
import com.securityagency.util.LocaleOption;
// Подключает FXCollections для использования в MainController
import javafx.collections.FXCollections;
// Подключает FXML для использования в MainController
import javafx.fxml.FXML;
// Подключает Initializable для использования в MainController
import javafx.fxml.Initializable;
// Подключает ComboBox для использования в MainController
import javafx.scene.control.ComboBox;
// Подключает Logger для использования в MainController
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает URL для использования в MainController
import java.net.URL;
// Подключает Locale для использования в MainController
import java.util.Locale;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Настраивает главное окно приложения и переключение языка интерфейса.
 */
// Объявляет MainController. Связи: JavaFX и смежные классы этого пакета
public class MainController implements Initializable {

    // Связывает операцию MainController с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(MainController.class);

    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Объявляет localeComboBox для JavaFX и смежные классы этого пакета
    private ComboBox<LocaleOption> localeComboBox;

    // Объявляет localeChangeEnabled для JavaFX и смежные классы этого пакета
    private boolean localeChangeEnabled;

    /**
     * Инициализирует элементы главного окна.
     *
     * @param location расположение FXML-файла
     * @param resources ресурсный пакет локализации
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Привязывает элементы FXML и подготавливает начальное состояние
    public void initialize(URL location, ResourceBundle resources) {
        // Заполняем переключатель доступными локалями и выбираем текущий язык.
        // Вызывает setItems у localeComboBox в операции initialize
        localeComboBox.setItems(FXCollections.observableArrayList(
                // Берёт перевод ключа locale.russian из main_ru.properties или main_en.properties
                new LocaleOption(new Locale("ru", "RU"), resources.getString("locale.russian")),
                // Берёт перевод ключа locale.english из main_ru.properties или main_en.properties
                new LocaleOption(new Locale("en", "US"), resources.getString("locale.english"))
        ));

        // Заполняет currentLocale на шаге initialize
        Locale currentLocale = Locale.getDefault();
        // Вызывает getItems у localeComboBox в операции initialize
        localeComboBox.getItems().stream()
                // Продолжает преобразование filter в initialize
                .filter(option -> option.getLocale().getLanguage().equals(currentLocale.getLanguage()))
                // Продолжает преобразование findFirst в initialize
                .findFirst()
                // Продолжает преобразование ifPresent в initialize
                .ifPresent(localeComboBox::setValue);

        // Заполняет localeChangeEnabled на шаге initialize
        localeChangeEnabled = true;
        // Связывает операцию initialize с выводом SLF4J по настройкам logback.xml
        logger.info("Главное окно инициализировано для локали {}", currentLocale);
    }

    /**
     * Обрабатывает переключение языка интерфейса.
     */
    // Разрешает FXMLLoader связать следующий элемент или метод с FXML
    @FXML
    // Обрабатывает выбор языка в main-view.fxml
    public void handleLocaleChange() {
        // При смене языка просим MainApplication перезагрузить окно с новыми переводами.
        // Проверяет условие !localeChangeEnabled || localeComboBox.getValue() == null
        if (!localeChangeEnabled || localeComboBox.getValue() == null) {
            // Завершает метод без дальнейших действий
            return;
        }
        // Заполняет selectedLocale на шаге handleLocaleChange
        Locale selectedLocale = localeComboBox.getValue().getLocale();
        // Проверяет условие !selectedLocale.getLanguage().equals(Locale.getDefault().getLanguage())
        if (!selectedLocale.getLanguage().equals(Locale.getDefault().getLanguage())) {
            // Связывает операцию handleLocaleChange с выводом SLF4J по настройкам logback.xml
            logger.info("Запрошено переключение локали на {}", selectedLocale);
            // Вызывает switchLocale у MainApplication в операции handleLocaleChange
            MainApplication.switchLocale(selectedLocale);
        }
    }
}

// Размещает класс в пакете com.securityagency.app
package com.securityagency.app;

// Подключает DBHelper для связи с config.properties и JDBC
import com.securityagency.util.DBHelper;
// Подключает DatabaseInitializer для связи с schema.sql, data.sql и DBHelper
import com.securityagency.util.DatabaseInitializer;
// Подключает Application для использования в MainApplication
import javafx.application.Application;
// Подключает FXMLLoader для связи с FXML-файл и класс контроллера
import javafx.fxml.FXMLLoader;
// Подключает Scene для использования в MainApplication
import javafx.scene.Scene;
// Подключает Stage для использования в MainApplication
import javafx.stage.Stage;
// Подключает Logger для использования в MainApplication
import org.slf4j.Logger;
// Подключает LoggerFactory для связи с SLF4J и logback.xml
import org.slf4j.LoggerFactory;

// Подключает IOException для использования в MainApplication
import java.io.IOException;
// Подключает Files для использования в MainApplication
import java.nio.file.Files;
// Подключает Path для использования в MainApplication
import java.nio.file.Path;
// Подключает Locale для использования в MainApplication
import java.util.Locale;
// Подключает Properties для использования в MainApplication
import java.util.Properties;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Запускает JavaFX, подготавливает базу и показывает главное окно приложения.
 */
// Объявляет MainApplication. Связи: Launcher и main-view.fxml
public class MainApplication extends Application {

    // Связывает операцию MainApplication с выводом SLF4J по настройкам logback.xml
    private static final Logger logger = LoggerFactory.getLogger(MainApplication.class);
    // Объявляет primaryStage для Launcher и main-view.fxml
    private static Stage primaryStage;

    /**
     * Точка входа JavaFX-приложения.
     *
     * @param stage главное окно приложения
     * @throws IOException если не удалось загрузить FXML-представление
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Выполняется JavaFX при запуске Application
    public void start(Stage stage) throws IOException {
        // Настраиваем локаль и рабочие папки, подготавливаем базу и загружаем главное окно.
        // Заполняет primaryStage на шаге start
        primaryStage = stage;
        // Заполняет properties на шаге start
        Properties properties = DBHelper.getProperties();
        // Заполняет locale на шаге start
        Locale locale = resolveLocale(properties.getProperty("app.locale"));
        // Готовит каталоги database и logs для JDBC и Logback
        prepareRuntimeDirectories();
        // Вызывает initializeDatabase у DatabaseInitializer в операции start
        DatabaseInitializer.initializeDatabase();
        // Загружает main-view.fxml с выбранным языком
        loadMainScene(locale);
        // Связывает операцию start с выводом SLF4J по настройкам logback.xml
        logger.info("Приложение запущено");
    }

    /**
     * Запускает приложение.
     *
     * @param args аргументы командной строки
     */
    // Задаёт точку входа при запуске Java
    public static void main(String[] args) {
        // Передаёт управление жизненному циклу JavaFX Application
        launch(args);
    }

    /**
     * Переключает локаль приложения и перезагружает основную сцену.
     *
     * @param locale новая локаль интерфейса
     */
    // Пересоздаёт главное окно с другой локалью
    public static void switchLocale(Locale locale) {
        // Перезагружаем главное представление с выбранным пакетом переводов.
        // Начинает блок обработки ошибок следующих действий
        try {
            // Загружает main-view.fxml с выбранным языком
            loadMainScene(locale);
            // Связывает операцию switchLocale с выводом SLF4J по настройкам logback.xml
            logger.info("Локаль интерфейса переключена на {}", locale);
        // Перехватывает ошибку switchLocale для обработки и записи в журнал
        } catch (IOException exception) {
            // Связывает операцию switchLocale с выводом SLF4J по настройкам logback.xml
            logger.error("Не удалось переключить локаль приложения", exception);
            // Передаёт ошибку операции switchLocale вызывающему коду
            throw new IllegalStateException("Ошибка переключения локали", exception);
        }
    }

    /**
     * Создает рабочие каталоги приложения, если они отсутствуют.
     */
    // Готовит каталоги database и logs для JDBC и Logback
    private void prepareRuntimeDirectories() {
        // Начинает блок обработки ошибок следующих действий
        try {
            // Вызывает createDirectories у Files в операции prepareRuntimeDirectories
            Files.createDirectories(Path.of("database"));
            // Вызывает createDirectories у Files в операции prepareRuntimeDirectories
            Files.createDirectories(Path.of("logs"));
        // Перехватывает ошибку prepareRuntimeDirectories для обработки и записи в журнал
        } catch (IOException exception) {
            // Связывает операцию prepareRuntimeDirectories с выводом SLF4J по настройкам logback.xml
            logger.error("Не удалось подготовить рабочие каталоги приложения", exception);
            // Передаёт ошибку операции prepareRuntimeDirectories вызывающему коду
            throw new IllegalStateException("Ошибка подготовки рабочих каталогов", exception);
        }
    }

    /**
     * Устанавливает локаль приложения, загружает главное окно и показывает его на сцене.
     */
    // Загружает главное окно и его переводы через FXMLLoader
    private static void loadMainScene(Locale locale) throws IOException {
        // Устанавливаем язык по умолчанию и загружаем тексты интерфейса для него.
        // Вызывает setDefault у Locale в операции loadMainScene
        Locale.setDefault(locale);
        // Заполняет bundle на шаге loadMainScene
        ResourceBundle bundle = ResourceBundle.getBundle("main", locale);
        // Связывает операцию loadMainScene с выводом SLF4J по настройкам logback.xml
        logger.info("Загружены ресурсы для локали {}", locale);

        // FXMLLoader читает разметку главного окна и передаёт ей ресурсный пакет переводов.
        // Заполняет loader на шаге loadMainScene
        FXMLLoader loader = new FXMLLoader(
                // Указывает ресурс формы, который загружает FXMLLoader
                MainApplication.class.getResource("/com/securityagency/view/main-view.fxml"),
                // Передаёт bundle как следующий аргумент вызова loadMainScene
                bundle
        );
        // Заполняет scene на шаге loadMainScene
        Scene scene = new Scene(loader.load(), 1280, 760);
        // Берёт перевод ключа app.title из main_ru.properties или main_en.properties
        primaryStage.setTitle(bundle.getString("app.title"));
        // Вызывает setScene у primaryStage в операции loadMainScene
        primaryStage.setScene(scene);
        // Вызывает setMinWidth у primaryStage в операции loadMainScene
        primaryStage.setMinWidth(1100);
        // Вызывает setMinHeight у primaryStage в операции loadMainScene
        primaryStage.setMinHeight(700);
        // Вызывает show у primaryStage в операции loadMainScene
        primaryStage.show();
    }

    /**
     * Преобразует строковое значение локали в объект Locale.
     *
     * @param localeValue строковое представление локали
     * @return объект Locale
     */
    // Преобразует значение app.locale из config.properties в Locale
    private Locale resolveLocale(String localeValue) {
        // Проверяет условие localeValue == null || localeValue.isBlank()
        if (localeValue == null || localeValue.isBlank()) {
            // Передаёт управление Locale в этом классе
            return new Locale("ru", "RU");
        }

        // Заполняет parts на шаге resolveLocale
        String[] parts = localeValue.split("_");
        // Проверяет условие parts.length == 2
        if (parts.length == 2) {
            // Передаёт управление Locale в этом классе
            return new Locale(parts[0], parts[1]);
        }
        // Возвращает Locale.forLanguageTag(localeValue.replace('_', '-')) из resolveLocale
        return Locale.forLanguageTag(localeValue.replace('_', '-'));
    }
}

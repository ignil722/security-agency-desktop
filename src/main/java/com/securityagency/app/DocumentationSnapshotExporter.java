// Размещает класс в пакете com.securityagency.app
package com.securityagency.app;

// Подключает ClientFormController для использования в DocumentationSnapshotExporter
import com.securityagency.controller.ClientFormController;
// Подключает ContractFormController для использования в DocumentationSnapshotExporter
import com.securityagency.controller.ContractFormController;
// Подключает FacilityFormController для использования в DocumentationSnapshotExporter
import com.securityagency.controller.FacilityFormController;
// Подключает GuardFormController для использования в DocumentationSnapshotExporter
import com.securityagency.controller.GuardFormController;
// Подключает Client для использования в DocumentationSnapshotExporter
import com.securityagency.model.Client;
// Подключает Contract для использования в DocumentationSnapshotExporter
import com.securityagency.model.Contract;
// Подключает Facility для использования в DocumentationSnapshotExporter
import com.securityagency.model.Facility;
// Подключает Guard для использования в DocumentationSnapshotExporter
import com.securityagency.model.Guard;
// Подключает DatabaseInitializer для связи с schema.sql, data.sql и DBHelper
import com.securityagency.util.DatabaseInitializer;
// Подключает Application для использования в DocumentationSnapshotExporter
import javafx.application.Application;
// Подключает Platform для использования в DocumentationSnapshotExporter
import javafx.application.Platform;
// Подключает SwingFXUtils для использования в DocumentationSnapshotExporter
import javafx.embed.swing.SwingFXUtils;
// Подключает FXMLLoader для связи с FXML-файл и класс контроллера
import javafx.fxml.FXMLLoader;
// Подключает Parent для использования в DocumentationSnapshotExporter
import javafx.scene.Parent;
// Подключает Scene для использования в DocumentationSnapshotExporter
import javafx.scene.Scene;
// Подключает WritableImage для использования в DocumentationSnapshotExporter
import javafx.scene.image.WritableImage;
// Подключает Pane для использования в DocumentationSnapshotExporter
import javafx.scene.layout.Pane;
// Подключает Stage для использования в DocumentationSnapshotExporter
import javafx.stage.Stage;

// Подключает ImageIO для использования в DocumentationSnapshotExporter
import javax.imageio.ImageIO;
// Подключает IOException для использования в DocumentationSnapshotExporter
import java.io.IOException;
// Подключает BigDecimal для использования в DocumentationSnapshotExporter
import java.math.BigDecimal;
// Подключает Files для использования в DocumentationSnapshotExporter
import java.nio.file.Files;
// Подключает Path для использования в DocumentationSnapshotExporter
import java.nio.file.Path;
// Подключает LocalDate для использования в DocumentationSnapshotExporter
import java.time.LocalDate;
// Подключает Locale для использования в DocumentationSnapshotExporter
import java.util.Locale;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Создаёт PNG-снимки главного окна и форм приложения, чтобы включить их в документацию.
 */
// Объявляет DocumentationSnapshotExporter. Связи: FXML и docs/screenshots
public class DocumentationSnapshotExporter extends Application {

    /**
     * Запускает экспорт скриншотов JavaFX-форм.
     *
     * @param stage техническое окно JavaFX
     * @throws Exception если произошла ошибка генерации изображений
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Выполняется JavaFX при запуске Application
    public void start(Stage stage) throws Exception {
        // Заполняет locale на шаге start
        Locale locale = new Locale("ru", "RU");
        // Вызывает setDefault у Locale в операции start
        Locale.setDefault(locale);
        // Перед снимками создаём базу и тестовые данные, нужные для заполнения экранов.
        // Вызывает initializeDatabase у DatabaseInitializer в операции start
        DatabaseInitializer.initializeDatabase();
        // Заполняет bundle на шаге start
        ResourceBundle bundle = ResourceBundle.getBundle("main", locale);

        // Все изображения экранов документации складываем в отдельный каталог.
        // Заполняет screenshotDir на шаге start
        Path screenshotDir = Path.of("docs", "screenshots");
        // Вызывает createDirectories у Files в операции start
        Files.createDirectories(screenshotDir);
        // Загружаем каждую форму и сохраняем её снимок в PNG.
        // Передаёт управление exportMainView в этом классе
        exportMainView(bundle, screenshotDir.resolve("main-window.png"));
        // Передаёт управление exportClientForm в этом классе
        exportClientForm(bundle, screenshotDir.resolve("client-form.png"));
        // Передаёт управление exportGuardForm в этом классе
        exportGuardForm(bundle, screenshotDir.resolve("guard-form.png"));
        // Передаёт управление exportFacilityForm в этом классе
        exportFacilityForm(bundle, screenshotDir.resolve("facility-form.png"));
        // Передаёт управление exportContractForm в этом классе
        exportContractForm(bundle, screenshotDir.resolve("contract-form.png"));

        // Вызывает exit у Platform в операции start
        Platform.exit();
    }

    /**
     * Точка входа экспортера.
     *
     * @param args аргументы командной строки
     */
    // Задаёт точку входа при запуске Java
    public static void main(String[] args) {
        // Передаёт управление жизненному циклу JavaFX Application
        launch(args);
    }

    /**
     * Загружает главное FXML-представление с выбранной локализацией и сохраняет снимок окна.
     */
    // Загружает FXML и сохраняет изображение для документации (exportMainView)
    private void exportMainView(ResourceBundle bundle, Path target) throws IOException {
        // Заполняет loader на шаге exportMainView
        FXMLLoader loader = new FXMLLoader(
                // Указывает ресурс формы, который загружает FXMLLoader
                DocumentationSnapshotExporter.class.getResource("/com/securityagency/view/main-view.fxml"),
                // Передаёт bundle как следующий аргумент вызова exportMainView
                bundle
        );
        // Заполняет root на шаге exportMainView
        Parent root = loader.load();
        // Передаёт управление exportNode в этом классе
        exportNode(root, 1280, 760, target);
    }

    /**
     * Загружает FXML-форму клиента и сохраняет её снимок для документации.
     */
    // Загружает FXML и сохраняет изображение для документации (exportClientForm)
    private void exportClientForm(ResourceBundle bundle, Path target) throws IOException {
        // Заполняет loader на шаге exportClientForm
        FXMLLoader loader = new FXMLLoader(
                // Указывает ресурс формы, который загружает FXMLLoader
                DocumentationSnapshotExporter.class.getResource("/com/securityagency/view/client-form.fxml"),
                // Передаёт bundle как следующий аргумент вызова exportClientForm
                bundle
        );
        // Заполняет root на шаге exportClientForm
        Pane root = loader.load();
        // Заполняет controller на шаге exportClientForm
        ClientFormController controller = loader.getController();
        // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
        controller.setEntity(new Client(1L, "Иван", "Смирнов", "+7-999-111-22-33", "ivan.smirnov@example.com"));
        // Передаёт управление exportNode в этом классе
        exportNode(root, 460, 240, target);
    }

    /**
     * Загружает FXML-форму сотрудника охраны и сохраняет её снимок для документации.
     */
    // Загружает FXML и сохраняет изображение для документации (exportGuardForm)
    private void exportGuardForm(ResourceBundle bundle, Path target) throws IOException {
        // Заполняет loader на шаге exportGuardForm
        FXMLLoader loader = new FXMLLoader(
                // Указывает ресурс формы, который загружает FXMLLoader
                DocumentationSnapshotExporter.class.getResource("/com/securityagency/view/guard-form.fxml"),
                // Передаёт bundle как следующий аргумент вызова exportGuardForm
                bundle
        );
        // Заполняет root на шаге exportGuardForm
        Pane root = loader.load();
        // Заполняет controller на шаге exportGuardForm
        GuardFormController controller = loader.getController();
        // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
        controller.setEntity(new Guard(1L, "Сергей", "Волков", "+7-911-100-10-10", "SENIOR_SHIFT"));
        // Передаёт управление exportNode в этом классе
        exportNode(root, 460, 250, target);
    }

    /**
     * Загружает FXML-форму объекта охраны и сохраняет её снимок для документации.
     */
    // Загружает FXML и сохраняет изображение для документации (exportFacilityForm)
    private void exportFacilityForm(ResourceBundle bundle, Path target) throws IOException {
        // Заполняет loader на шаге exportFacilityForm
        FXMLLoader loader = new FXMLLoader(
                // Указывает ресурс формы, который загружает FXMLLoader
                DocumentationSnapshotExporter.class.getResource("/com/securityagency/view/facility-form.fxml"),
                // Передаёт bundle как следующий аргумент вызова exportFacilityForm
                bundle
        );
        // Заполняет root на шаге exportFacilityForm
        Pane root = loader.load();
        // Заполняет controller на шаге exportFacilityForm
        FacilityFormController controller = loader.getController();
        // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
        controller.setEntity(new Facility(1L, "Бизнес-центр Север", "г. Москва, ул. Лесная, д. 8", "HIGH"));
        // Передаёт управление exportNode в этом классе
        exportNode(root, 520, 230, target);
    }

    /**
     * Загружает FXML-форму договора и сохраняет её снимок для документации.
     */
    // Загружает FXML и сохраняет изображение для документации (exportContractForm)
    private void exportContractForm(ResourceBundle bundle, Path target) throws IOException {
        // Заполняет loader на шаге exportContractForm
        FXMLLoader loader = new FXMLLoader(
                // Указывает ресурс формы, который загружает FXMLLoader
                DocumentationSnapshotExporter.class.getResource("/com/securityagency/view/contract-form.fxml"),
                // Передаёт bundle как следующий аргумент вызова exportContractForm
                bundle
        );
        // Заполняет root на шаге exportContractForm
        Pane root = loader.load();
        // Заполняет controller на шаге exportContractForm
        ContractFormController controller = loader.getController();
        // Передаёт редактируемую модель контроллеру FXML перед открытием диалога
        controller.setEntity(new Contract(
                // Передаёт 1L как следующий аргумент вызова exportContractForm
                1L,
                // Передаёт 1L как следующий аргумент вызова exportContractForm
                1L,
                // Передаёт 1L как следующий аргумент вызова exportContractForm
                1L,
                // Передаёт 1L как следующий аргумент вызова exportContractForm
                1L,
                // Вызывает of у LocalDate в операции exportContractForm
                LocalDate.of(2026, 1, 10),
                // Вызывает of у LocalDate в операции exportContractForm
                LocalDate.of(2026, 12, 31),
                // Передаёт управление BigDecimal в этом классе
                new BigDecimal("180000.00"),
                // Передаёт строковое значение в exportContractForm
                "ACTIVE"
        ));
        // Передаёт управление exportNode в этом классе
        exportNode(root, 560, 360, target);
    }

    /**
     * Создаёт сцену заданного размера, рассчитывает её разметку и записывает изображение узла в файл.
     */
    // Сохраняет снимок сцены JavaFX в PNG
    private void exportNode(Parent root, double width, double height, Path target) throws IOException {
        // Заполняет scene на шаге exportNode
        Scene scene = new Scene(root, width, height);
        // Вызывает applyCss у root в операции exportNode
        root.applyCss();
        // Вызывает layout у root в операции exportNode
        root.layout();
        // Заполняет image на шаге exportNode
        WritableImage image = root.snapshot(null, null);
        // Вызывает write у ImageIO в операции exportNode
        ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", target.toFile());
        // Вызывает setRoot у scene в операции exportNode
        scene.setRoot(new Pane());
    }
}

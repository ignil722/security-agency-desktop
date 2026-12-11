// Размещает класс в пакете com.securityagency.util
package com.securityagency.util;

// Подключает FXMLLoader для связи с FXML-файл и класс контроллера
import javafx.fxml.FXMLLoader;
// Подключает Scene для использования в DialogManager
import javafx.scene.Scene;
// Подключает Pane для использования в DialogManager
import javafx.scene.layout.Pane;
// Подключает Modality для использования в DialogManager
import javafx.stage.Modality;
// Подключает Stage для использования в DialogManager
import javafx.stage.Stage;
// Подключает Window для использования в DialogManager
import javafx.stage.Window;

// Подключает IOException для использования в DialogManager
import java.io.IOException;
// Подключает Optional для использования в DialogManager
import java.util.Optional;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;
// Подключает Consumer для использования в DialogManager
import java.util.function.Consumer;

/**
 * Открывает модальные окна форм из FXML и возвращает результат после выбора пользователя.
 */
// Объявляет DialogManager. Связи: FXML формы и EntityFormController
public final class DialogManager {

    /**
     * Закрытый конструктор запрещает создавать экземпляры менеджера модальных окон.
     */
    // Закрывает создание служебного класса извне
    private DialogManager() {
    }

    /**
     * Открывает модальное окно редактирования сущности.
     *
     * @param owner родительское окно
     * @param bundle ресурсный пакет локализации
     * @param fxmlPath путь к FXML-файлу
     * @param title заголовок окна
     * @param initializer дополнительная настройка контроллера
     * @param <T> тип сущности
     * @param <C> тип контроллера формы
     * @return сохраненная сущность, если пользователь нажал кнопку сохранения
     */
    // Загружает FXML формы и возвращает подтверждённую запись
    public static <T, C extends EntityFormController<T>> Optional<T> showEntityDialog(
            // Объявляет параметры продолжения сигнатуры: owner
            Window owner,
            // Объявляет параметры продолжения сигнатуры: bundle
            ResourceBundle bundle,
            // Объявляет параметры продолжения сигнатуры: fxmlPath
            String fxmlPath,
            // Объявляет параметры продолжения сигнатуры: title
            String title,
            // Передаёт параметр или продолжение выражения для showEntityDialog
            Consumer<C> initializer) {
        // Создаём модальное окно, настраиваем контроллер формы и ждём решения пользователя.
        // Начинает блок обработки ошибок следующих действий
        try {
            // Заполняет loader на шаге showEntityDialog
            FXMLLoader loader = new FXMLLoader(DialogManager.class.getResource(fxmlPath), bundle);
            // Заполняет root на шаге showEntityDialog
            Pane root = loader.load();
            // Заполняет controller на шаге showEntityDialog
            C controller = loader.getController();

            // Заполняет dialogStage на шаге showEntityDialog
            Stage dialogStage = new Stage();
            // Вызывает initOwner у dialogStage в операции showEntityDialog
            dialogStage.initOwner(owner);
            // Вызывает initModality у dialogStage в операции showEntityDialog
            dialogStage.initModality(Modality.WINDOW_MODAL);
            // Вызывает setTitle у dialogStage в операции showEntityDialog
            dialogStage.setTitle(title);
            // Вызывает setScene у dialogStage в операции showEntityDialog
            dialogStage.setScene(new Scene(root));
            // Вызывает setResizable у dialogStage в операции showEntityDialog
            dialogStage.setResizable(false);

            // Вызывает setDialogStage у controller в операции showEntityDialog
            controller.setDialogStage(dialogStage);
            // Вызывает accept у initializer в операции showEntityDialog
            initializer.accept(controller);
            // Вызывает showAndWait у dialogStage в операции showEntityDialog
            dialogStage.showAndWait();

            // Проверяет условие controller.isSaved()
            if (controller.isSaved()) {
                // Возвращает Optional.of(controller.getEntity()) из showEntityDialog
                return Optional.of(controller.getEntity());
            }
            // Возвращает Optional.empty() из showEntityDialog
            return Optional.empty();
        // Перехватывает ошибку showEntityDialog для обработки и записи в журнал
        } catch (IOException exception) {
            // Передаёт ошибку операции showEntityDialog вызывающему коду
            throw new IllegalStateException("Не удалось открыть окно " + fxmlPath, exception);
        }
    }
}

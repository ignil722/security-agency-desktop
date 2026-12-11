// Размещает класс в пакете com.securityagency.util
package com.securityagency.util;

// Подключает Alert для использования в AlertHelper
import javafx.scene.control.Alert;
// Подключает ButtonType для использования в AlertHelper
import javafx.scene.control.ButtonType;
// Подключает Window для использования в AlertHelper
import javafx.stage.Window;

// Подключает Optional для использования в AlertHelper
import java.util.Optional;

/**
 * Создаёт информационные окна, предупреждения, сообщения об ошибках и запросы подтверждения.
 */
// Объявляет AlertHelper. Связи: диалог JavaFX и тексты ResourceBundle
public final class AlertHelper {

    /**
     * Закрытый конструктор оставляет класс статическим набором методов для диалогов.
     */
    // Закрывает создание служебного класса извне
    private AlertHelper() {
    }

    /**
     * Показывает информационное сообщение.
     *
     * @param owner родительское окно
     * @param title заголовок окна
     * @param content текст сообщения
     */
    // Передаёт управление showInfo в этом классе
    public static void showInfo(Window owner, String title, String content) {
        // Создаёт модальное сообщение JavaFX для контроллера
        showAlert(owner, Alert.AlertType.INFORMATION, title, content);
    }

    /**
     * Показывает предупреждение.
     *
     * @param owner родительское окно
     * @param title заголовок окна
     * @param content текст сообщения
     */
    // Передаёт управление showWarning в этом классе
    public static void showWarning(Window owner, String title, String content) {
        // Создаёт модальное сообщение JavaFX для контроллера
        showAlert(owner, Alert.AlertType.WARNING, title, content);
    }

    /**
     * Показывает сообщение об ошибке.
     *
     * @param owner родительское окно
     * @param title заголовок окна
     * @param content текст сообщения
     */
    // Передаёт управление showError в этом классе
    public static void showError(Window owner, String title, String content) {
        // Создаёт модальное сообщение JavaFX для контроллера
        showAlert(owner, Alert.AlertType.ERROR, title, content);
    }

    /**
     * Показывает диалог подтверждения действия.
     *
     * @param owner родительское окно
     * @param title заголовок окна
     * @param content текст подтверждения
     * @return {@code true}, если пользователь подтвердил действие
     */
    // Передаёт управление showConfirmation в этом классе
    public static boolean showConfirmation(Window owner, String title, String content) {
        // Показываем диалог подтверждения и возвращаем ответ пользователя.
        // Заполняет alert на шаге showConfirmation
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        // Вызывает initOwner у alert в операции showConfirmation
        alert.initOwner(owner);
        // Вызывает setTitle у alert в операции showConfirmation
        alert.setTitle(title);
        // Вызывает setHeaderText у alert в операции showConfirmation
        alert.setHeaderText(null);
        // Вызывает setContentText у alert в операции showConfirmation
        alert.setContentText(content);
        // Заполняет result на шаге showConfirmation
        Optional<ButtonType> result = alert.showAndWait();
        // Возвращает result.isPresent() && result.get() == ButtonType.OK из showConfirmation
        return result.isPresent() && result.get() == ButtonType.OK;
    }
    /**
     * Создаёт и показывает диалог указанного типа с заданным заголовком и сообщением.
     */
    // Создаёт модальное сообщение JavaFX для контроллера
    private static void showAlert(Window owner, Alert.AlertType type, String title, String content) {
        // Заполняет alert на шаге showAlert
        Alert alert = new Alert(type);
        // Вызывает initOwner у alert в операции showAlert
        alert.initOwner(owner);
        // Вызывает setTitle у alert в операции showAlert
        alert.setTitle(title);
        // Вызывает setHeaderText у alert в операции showAlert
        alert.setHeaderText(null);
        // Вызывает setContentText у alert в операции showAlert
        alert.setContentText(content);
        // Вызывает showAndWait у alert в операции showAlert
        alert.showAndWait();
    }
}

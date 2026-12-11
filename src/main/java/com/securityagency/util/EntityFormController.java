// Размещает класс в пакете com.securityagency.util
package com.securityagency.util;

// Подключает Stage для использования в EntityFormController
import javafx.stage.Stage;

/**
 * Задаёт общий контракт для контроллеров форм: передать запись, получить результат и закрыть окно.
 * @param <T> тип редактируемой сущности
 */
// Объявляет EntityFormController. Связи: JavaFX и смежные классы этого пакета
public interface EntityFormController<T> {

    /**
     * Устанавливает окно диалога, которым управляет контроллер.
     *
     * @param dialogStage окно диалога
     */
    // Передаёт управление setDialogStage в этом классе
    void setDialogStage(Stage dialogStage);

    /**
     * Передает в форму редактируемую сущность.
     *
     * @param entity редактируемая сущность
     */
    // Передаёт управление setEntity в этом классе
    void setEntity(T entity);

    /**
     * Возвращает флаг успешного сохранения.
     *
     * @return {@code true}, если пользователь подтвердил сохранение
     */
    // Передаёт управление isSaved в этом классе
    boolean isSaved();

    /**
     * Возвращает сущность после редактирования.
     *
     * @return заполненная сущность
     */
    // Передаёт управление getEntity в этом классе
    T getEntity();
}

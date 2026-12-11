// Размещает класс в пакете com.securityagency.controller
package com.securityagency.controller;

// Подключает ReferenceData для связи с справочные коды моделей и файлы перевода
import com.securityagency.util.ReferenceData;
// Подключает ListCell для использования в ReferenceCell
import javafx.scene.control.ListCell;

// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Показывает в выпадающем списке понятные локализованные названия статусов, уровней охраны и квалификаций.
 */
// Объявляет ReferenceCell. Связи: ComboBox формы и ReferenceData
public class ReferenceCell extends ListCell<String> {

    /**
     * Тип справочного значения.
     */
    // Объявляет ReferenceCell. Связи: ComboBox формы и ReferenceData
    public enum Type {
        // Передаёт параметр или продолжение выражения для ReferenceCell
        CONTRACT_STATUS,
        // Передаёт параметр или продолжение выражения для ReferenceCell
        GUARD_RANK,
        // Передаёт параметр или продолжение выражения для ReferenceCell
        SECURITY_LEVEL
    }

    // Объявляет bundle для ComboBox формы и ReferenceData
    private final ResourceBundle bundle;
    // Объявляет type для ComboBox формы и ReferenceData
    private final Type type;

    /**
     * Создает ячейку локализованного отображения кода.
     *
     * @param bundle ресурсный пакет локализации
     * @param type тип справочного значения
     */
    // Конструктор ReferenceCell подготавливает экземпляр для ComboBox формы и ReferenceData
    public ReferenceCell(ResourceBundle bundle, Type type) {
        // Сохраняет bundle экземпляра для ComboBox формы и ReferenceData
        this.bundle = bundle;
        // Сохраняет type экземпляра для ComboBox формы и ReferenceData
        this.type = type;
    }

    /**
     * Обновляет отображаемое значение ячейки.
     *
     * @param item значение ячейки
     * @param empty флаг пустой ячейки
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт управление updateItem в этом классе
    protected void updateItem(String item, boolean empty) {
        // Вызывает updateItem у super в операции updateItem
        super.updateItem(item, empty);
        // Проверяет условие empty || item == null
        if (empty || item == null) {
            // Передаёт управление setText в этом классе
            setText(null);
            // Завершает метод без дальнейших действий
            return;
        }

        // Заполняет text на шаге updateItem
        String text = switch (type) {
            // Выбирает соответствующий результат ветки updateItem
            case CONTRACT_STATUS -> ReferenceData.localizeContractStatus(item, bundle);
            // Выбирает соответствующий результат ветки updateItem
            case GUARD_RANK -> ReferenceData.localizeGuardRank(item, bundle);
            // Выбирает соответствующий результат ветки updateItem
            case SECURITY_LEVEL -> ReferenceData.localizeSecurityLevel(item, bundle);
        };
        // Передаёт управление setText в этом классе
        setText(text);
    }
}

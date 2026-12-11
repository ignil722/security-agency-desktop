// Размещает класс в пакете com.securityagency.util
package com.securityagency.util;

// Подключает Locale для использования в LocaleOption
import java.util.Locale;

/**
 * Хранит локаль приложения и подпись языка, показываемую в переключателе.
 */
// Объявляет LocaleOption. Связи: JavaFX и смежные классы этого пакета
public class LocaleOption {

    // Объявляет locale для JavaFX и смежные классы этого пакета
    private final Locale locale;
    // Объявляет displayName для JavaFX и смежные классы этого пакета
    private final String displayName;

    /**
     * Создает вариант локали.
     *
     * @param locale целевая локаль
     * @param displayName отображаемое имя локали
     */
    // Конструктор LocaleOption подготавливает экземпляр для JavaFX и смежные классы этого пакета
    public LocaleOption(Locale locale, String displayName) {
        // Сохраняет locale экземпляра для JavaFX и смежные классы этого пакета
        this.locale = locale;
        // Сохраняет displayName экземпляра для JavaFX и смежные классы этого пакета
        this.displayName = displayName;
    }

    /**
     * Возвращает локаль.
     *
     * @return объект локали
     */
    // Читает locale для JavaFX и смежные классы этого пакета
    public Locale getLocale() {
        // Возвращает locale из getLocale
        return locale;
    }

    /**
     * Возвращает отображаемое имя локали.
     *
     * @return отображаемое имя локали
     */
    // Читает displayName для JavaFX и смежные классы этого пакета
    public String getDisplayName() {
        // Возвращает displayName из getDisplayName
        return displayName;
    }
    /**
     * Возвращает подпись локали, чтобы ComboBox показывал понятное название языка.
     */
    // Проверяет сигнатуру метода интерфейса или базового класса
    @Override
    // Передаёт управление toString в этом классе
    public String toString() {
        // Возвращает displayName из toString
        return displayName;
    }
}

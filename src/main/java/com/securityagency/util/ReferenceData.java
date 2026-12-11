// Размещает класс в пакете com.securityagency.util
package com.securityagency.util;

// Подключает BigDecimal для использования в ReferenceData
import java.math.BigDecimal;
// Подключает NumberFormat для использования в ReferenceData
import java.text.NumberFormat;
// Подключает List для использования в ReferenceData
import java.util.List;
// Подключает Locale для использования в ReferenceData
import java.util.Locale;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;

/**
 * Хранит коды справочников и преобразует их в локализованные подписи интерфейса.
 */
// Объявляет ReferenceData. Связи: справочные коды моделей и файлы перевода
public final class ReferenceData {

    /**
     * Доступные статусы договоров.
     */
    // Заполняет CONTRACT_STATUSES на шаге ReferenceData
    public static final List<String> CONTRACT_STATUSES = List.of(
            // Передаёт строковое значение в ReferenceData
            "ACTIVE",
            // Передаёт строковое значение в ReferenceData
            "PREPARATION",
            // Передаёт строковое значение в ReferenceData
            "SUSPENDED",
            // Передаёт строковое значение в ReferenceData
            "COMPLETED"
    );

    /**
     * Доступные квалификационные уровни охранников.
     */
    // Заполняет GUARD_RANKS на шаге ReferenceData
    public static final List<String> GUARD_RANKS = List.of(
            // Передаёт строковое значение в ReferenceData
            "SENIOR_SHIFT",
            // Передаёт строковое значение в ReferenceData
            "PERSONAL_GUARD",
            // Передаёт строковое значение в ReferenceData
            "POST_GUARD",
            // Передаёт строковое значение в ReferenceData
            "MOBILE_PATROL"
    );

    /**
     * Доступные уровни безопасности объекта.
     */
    // Заполняет SECURITY_LEVELS на шаге ReferenceData
    public static final List<String> SECURITY_LEVELS = List.of(
            // Передаёт строковое значение в ReferenceData
            "BASIC",
            // Передаёт строковое значение в ReferenceData
            "MEDIUM",
            // Передаёт строковое значение в ReferenceData
            "HIGH",
            // Передаёт строковое значение в ReferenceData
            "STRATEGIC"
    );
    /**
     * Закрытый конструктор запрещает создавать экземпляры класса со статическими справочными методами.
     */
    // Закрывает создание служебного класса извне
    private ReferenceData() {
    }

    /**
     * Локализует статус договора.
     *
     * @param status исходное значение статуса
     * @param bundle ресурсный пакет локализации
     * @return локализованная строка
     */
    // Получает локализованную подпись через ResourceBundle (localizeContractStatus)
    public static String localizeContractStatus(String status, ResourceBundle bundle) {
        // Заполняет normalized на шаге localizeContractStatus
        String normalized = normalizeContractStatus(status);
        // Получает перевод по ключу и возвращает запасной текст при его отсутствии
        return localizeByKey(bundle, "status." + normalized.toLowerCase(Locale.ROOT), status);
    }

    /**
     * Локализует квалификацию охранника.
     *
     * @param rank исходное значение квалификации
     * @param bundle ресурсный пакет локализации
     * @return локализованная строка
     */
    // Получает локализованную подпись через ResourceBundle (localizeGuardRank)
    public static String localizeGuardRank(String rank, ResourceBundle bundle) {
        // Заполняет normalized на шаге localizeGuardRank
        String normalized = normalizeGuardRank(rank);
        // Получает перевод по ключу и возвращает запасной текст при его отсутствии
        return localizeByKey(bundle, "guard.rank." + normalized.toLowerCase(Locale.ROOT), rank);
    }

    /**
     * Локализует уровень безопасности объекта.
     *
     * @param level исходное значение уровня безопасности
     * @param bundle ресурсный пакет локализации
     * @return локализованная строка
     */
    // Получает локализованную подпись через ResourceBundle (localizeSecurityLevel)
    public static String localizeSecurityLevel(String level, ResourceBundle bundle) {
        // Заполняет normalized на шаге localizeSecurityLevel
        String normalized = normalizeSecurityLevel(level);
        // Получает перевод по ключу и возвращает запасной текст при его отсутствии
        return localizeByKey(bundle, "security.level." + normalized.toLowerCase(Locale.ROOT), level);
    }

    /**
     * Возвращает код статуса договора.
     *
     * @param status исходное значение статуса
     * @return нормализованный код статуса
     */
    // Преобразует справочное значение к каноническому коду (normalizeContractStatus)
    public static String normalizeContractStatus(String status) {
        // Проверяет условие status == null
        if (status == null) {
            // Возвращает "ACTIVE" из normalizeContractStatus
            return "ACTIVE";
        }
        // Возвращает switch (status.trim().toUpperCase(Locale.ROOT)) { из normalizeContractStatus
        return switch (status.trim().toUpperCase(Locale.ROOT)) {
            // Выбирает соответствующий результат ветки normalizeContractStatus
            case "АКТИВЕН", "ACTIVE" -> "ACTIVE";
            // Выбирает соответствующий результат ветки normalizeContractStatus
            case "ПОДГОТОВКА", "PREPARATION" -> "PREPARATION";
            // Выбирает соответствующий результат ветки normalizeContractStatus
            case "ПРИОСТАНОВЛЕН", "SUSPENDED" -> "SUSPENDED";
            // Выбирает соответствующий результат ветки normalizeContractStatus
            case "ЗАВЕРШЕН", "COMPLETED" -> "COMPLETED";
            // Выбирает соответствующий результат ветки normalizeContractStatus
            default -> status.trim().toUpperCase(Locale.ROOT);
        };
    }

    /**
     * Возвращает код квалификационного уровня охранника.
     *
     * @param rank исходное значение квалификации
     * @return нормализованный код
     */
    // Преобразует справочное значение к каноническому коду (normalizeGuardRank)
    public static String normalizeGuardRank(String rank) {
        // Проверяет условие rank == null
        if (rank == null) {
            // Возвращает "POST_GUARD" из normalizeGuardRank
            return "POST_GUARD";
        }
        // Возвращает switch (rank.trim().toUpperCase(Locale.ROOT)) { из normalizeGuardRank
        return switch (rank.trim().toUpperCase(Locale.ROOT)) {
            // Выбирает соответствующий результат ветки normalizeGuardRank
            case "СТАРШИЙ СМЕНЫ", "SENIOR_SHIFT" -> "SENIOR_SHIFT";
            // Выбирает соответствующий результат ветки normalizeGuardRank
            case "ЛИЧНЫЙ ОХРАННИК", "PERSONAL_GUARD" -> "PERSONAL_GUARD";
            // Выбирает соответствующий результат ветки normalizeGuardRank
            case "ПОСТОВАЯ ОХРАНА", "POST_GUARD" -> "POST_GUARD";
            // Выбирает соответствующий результат ветки normalizeGuardRank
            case "МОБИЛЬНЫЙ ПАТРУЛЬ", "MOBILE_PATROL" -> "MOBILE_PATROL";
            // Выбирает соответствующий результат ветки normalizeGuardRank
            default -> rank.trim().toUpperCase(Locale.ROOT);
        };
    }

    /**
     * Возвращает код уровня безопасности объекта.
     *
     * @param level исходное значение уровня безопасности
     * @return нормализованный код
     */
    // Преобразует справочное значение к каноническому коду (normalizeSecurityLevel)
    public static String normalizeSecurityLevel(String level) {
        // Проверяет условие level == null
        if (level == null) {
            // Возвращает "BASIC" из normalizeSecurityLevel
            return "BASIC";
        }
        // Возвращает switch (level.trim().toUpperCase(Locale.ROOT)) { из normalizeSecurityLevel
        return switch (level.trim().toUpperCase(Locale.ROOT)) {
            // Выбирает соответствующий результат ветки normalizeSecurityLevel
            case "БАЗОВЫЙ", "BASIC" -> "BASIC";
            // Выбирает соответствующий результат ветки normalizeSecurityLevel
            case "СРЕДНИЙ", "MEDIUM" -> "MEDIUM";
            // Выбирает соответствующий результат ветки normalizeSecurityLevel
            case "ВЫСОКИЙ", "HIGH" -> "HIGH";
            // Выбирает соответствующий результат ветки normalizeSecurityLevel
            case "СТРАТЕГИЧЕСКИЙ", "STRATEGIC" -> "STRATEGIC";
            // Выбирает соответствующий результат ветки normalizeSecurityLevel
            default -> level.trim().toUpperCase(Locale.ROOT);
        };
    }

    /**
     * Форматирует денежное значение в соответствии с локалью.
     *
     * @param value денежное значение
     * @param locale локаль форматирования
     * @return строковое представление суммы
     */
    // Форматирует число для текущей локали
    public static String formatMoney(BigDecimal value, Locale locale) {
        // Проверяет условие value == null
        if (value == null) {
            // Возвращает "" из formatMoney
            return "";
        }
        // Заполняет numberFormat на шаге formatMoney
        NumberFormat numberFormat = NumberFormat.getNumberInstance(locale);
        // Вызывает setMinimumFractionDigits у numberFormat в операции formatMoney
        numberFormat.setMinimumFractionDigits(2);
        // Вызывает setMaximumFractionDigits у numberFormat в операции formatMoney
        numberFormat.setMaximumFractionDigits(2);
        // Возвращает numberFormat.format(value) из formatMoney
        return numberFormat.format(value);
    }

    /**
     * Возвращает перевод по ключу, а если его нет — запасной текст или пустую строку.
     */
    // Получает локализованную подпись через ResourceBundle (localizeByKey)
    private static String localizeByKey(ResourceBundle bundle, String key, String fallback) {
        // Проверяет условие bundle.containsKey(key)
        if (bundle.containsKey(key)) {
            // Возвращает bundle.getString(key) из localizeByKey
            return bundle.getString(key);
        }
        // Возвращает fallback == null ? "" : fallback из localizeByKey
        return fallback == null ? "" : fallback;
    }
}

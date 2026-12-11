// Размещает класс в пакете com.securityagency.controller
package com.securityagency.controller;

// Подключает Bindings для использования в TableSearch
import javafx.beans.binding.Bindings;
// Подключает ObservableList для использования в TableSearch
import javafx.collections.ObservableList;
// Подключает FilteredList для использования в TableSearch
import javafx.collections.transformation.FilteredList;
// Подключает SortedList для использования в TableSearch
import javafx.collections.transformation.SortedList;
// Подключает Button для использования в TableSearch
import javafx.scene.control.Button;
// Подключает Label для использования в TableSearch
import javafx.scene.control.Label;
// Подключает TableColumn для использования в TableSearch
import javafx.scene.control.TableColumn;
// Подключает TableView для использования в TableSearch
import javafx.scene.control.TableView;
// Подключает TextField для использования в TableSearch
import javafx.scene.control.TextField;

// Подключает Arrays для использования в TableSearch
import java.util.Arrays;
// Подключает List для использования в TableSearch
import java.util.List;
// Подключает Locale для использования в TableSearch
import java.util.Locale;
// Подключает Objects для использования в TableSearch
import java.util.Objects;
// Подключает ResourceBundle для связи с main_ru.properties и main_en.properties
import java.util.ResourceBundle;
// Подключает Predicate для использования в TableSearch
import java.util.function.Predicate;

/** Подключает поиск по столбцам реестра, сохраняя сортировку и обновление таблицы. */
// Объявляет TableSearch. Связи: четыре контроллера реестров
final class TableSearch {

    // Закрывает создание служебного класса извне
    private TableSearch() {
    }

    // Подключает фильтр, сортировку и счётчик к TableView
    static <T> void install(TableView<T> table, ObservableList<T> rows, TextField input, Button clear,
                            // Принимает счётчик результатов и переводы интерфейса
                            Label resultCount, ResourceBundle resources) {
        // Создаёт представление строк, удовлетворяющих текущему поиску
        FilteredList<T> filtered = new FilteredList<>(rows);
        // Оборачивает найденные строки для сортировки TableView
        SortedList<T> sorted = new SortedList<>(filtered);
        // Передаёт текущий порядок столбцов из TableView в SortedList
        sorted.comparatorProperty().bind(table.comparatorProperty());
        // Показывает в TableView отфильтрованные и отсортированные записи
        table.setItems(sorted);

        // Подписывает обработчик на изменения элемента input
        input.textProperty().addListener((observable, previous, query) ->
                // Передаёт фильтру новое условие из поисковой строки
                filtered.setPredicate(searchPredicate(table, query)));
        // Деактивирует кнопку очистки при пустой строке поиска
        clear.disableProperty().bind(input.textProperty().isEmpty());
        // Назначает кнопке обработчик очистки поля поиска
        clear.setOnAction(event -> {
            // Сбрасывает текст и условие отбора в FilteredList
            input.clear();
            // Возвращает фокус в поисковое поле после очистки
            input.requestFocus();
        });

        // Берёт перевод ключа label.search.results из main_ru.properties или main_en.properties
        resultCount.textProperty().bind(Bindings.concat(resources.getString("label.search.results"),
                // Передаёт строковое значение в install
                " ", Bindings.size(filtered)));
        // Связывает свойство resultCount с изменениями другого элемента или списка
        resultCount.visibleProperty().bind(Bindings.createBooleanBinding(
                // Показывает счётчик только при непустом поисковом запросе
                () -> !input.getText().isBlank(), input.textProperty()));
        // Исключает скрытый счётчик из раскладки JavaFX
        resultCount.managedProperty().bind(resultCount.visibleProperty());

        // Заполняет placeholder на шаге install
        Label placeholder = new Label();
        // Связывает свойство placeholder с изменениями другого элемента или списка
        placeholder.textProperty().bind(Bindings.when(resultCount.visibleProperty())
                // Берёт перевод ключа label.search.noResults из main_ru.properties или main_en.properties
                .then(resources.getString("label.search.noResults"))
                // Берёт перевод ключа label.search.empty из main_ru.properties или main_en.properties
                .otherwise(resources.getString("label.search.empty")));
        // Задаёт сообщение, которое TableView показывает без строк
        table.setPlaceholder(placeholder);
    }

    // Строит условие отбора по тексту столбцов
    private static <T> Predicate<T> searchPredicate(TableView<T> table, String query) {
        // Проверяет условие query.isBlank()
        if (query.isBlank()) {
            // Возвращает отсутствие результата вызывающему коду
            return null;
        }

        // Заполняет terms на шаге searchPredicate
        String[] terms = normalize(query).strip().split("\\s+");
        // Заполняет columns на шаге searchPredicate
        List<TableColumn<T, ?>> columns = List.copyOf(table.getColumns());
        // Возвращает условие отбора для каждой строки TableView
        return row -> {
            // Заполняет values на шаге searchPredicate
            List<String> values = columns.stream()
                    // Продолжает преобразование map в searchPredicate
                    .map(column -> normalize(Objects.toString(column.getCellData(row), "")))
                    // Продолжает преобразование toList в searchPredicate
                    .toList();
            // Требует совпадения каждого слова запроса в строке
            return Arrays.stream(terms).allMatch(term ->
                    // Проверяет, есть ли подходящее значение хотя бы в одном столбце
                    values.stream().anyMatch(value -> value.contains(term)));
        };
    }

    // Приводит регистр и заменяет ё на е для сравнения
    private static String normalize(String text) {
        // Возвращает text.toLowerCase(Locale.ROOT).replace('ё', 'е') из normalize
        return text.toLowerCase(Locale.ROOT).replace('ё', 'е');
    }
}

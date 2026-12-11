// Размещает класс в пакете com.securityagency.app
package com.securityagency.app;

/**
 * Отдельная точка запуска утилиты, которая экспортирует скриншоты интерфейса для документации.
 */
// Объявляет DocumentationSnapshotLauncher. Связи: JavaFX и смежные классы этого пакета
public final class DocumentationSnapshotLauncher {

    /**
     * Закрытый конструктор запрещает создавать экземпляры класса запуска экспортера.
     */
    // Закрывает создание служебного класса извне
    private DocumentationSnapshotLauncher() {
    }

    /**
     * Запускает JavaFX-экспортер скриншотов документации.
     *
     * @param args аргументы командной строки
     */
    // Задаёт точку входа при запуске Java
    public static void main(String[] args) {
        // Вызывает main у DocumentationSnapshotExporter в операции main
        DocumentationSnapshotExporter.main(args);
    }
}

// Размещает класс в пакете com.securityagency.app
package com.securityagency.app;

/**
 * Стартовый класс, который передаёт запуск JavaFX-приложения в MainApplication.
 */
// Объявляет Launcher. Связи: JavaFX и смежные классы этого пакета
public final class Launcher {

    /**
     * Закрытый конструктор запрещает создавать экземпляры вспомогательного класса запуска.
     */
    // Закрывает создание служебного класса извне
    private Launcher() {
    }

    /**
     * Запускает JavaFX-приложение.
     *
     * @param args аргументы командной строки
     */
    // Задаёт точку входа при запуске Java
    public static void main(String[] args) {
        // Вызывает main у MainApplication в операции main
        MainApplication.main(args);
    }
}

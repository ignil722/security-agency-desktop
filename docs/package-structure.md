# Структура пакетов

- `com.securityagency.app` — классы запуска приложения и экспортера скриншотов.
- `com.securityagency.controller` — контроллеры главного окна, вкладок и диалоговых форм.
- `com.securityagency.dao` — DAO-интерфейсы.
- `com.securityagency.dao.impl` — JDBC-реализации DAO.
- `com.securityagency.dto` — DTO для объединенных данных.
- `com.securityagency.model` — POJO-модели предметной области.
- `com.securityagency.util` — утилиты работы с БД, локализацией, окнами и сообщениями.

## Ресурсы

- `src/main/resources/com/securityagency/view` — FXML-файлы интерфейса.
- `src/main/resources/db` — SQL-скрипты создания и наполнения БД.
- `src/main/resources/main_ru.properties`, `main_en.properties` — файлы локализации.
- `src/main/resources/config.properties` — конфигурация подключения к БД.
- `src/main/resources/statements.properties` — SQL-запросы DAO-слоя.
- `src/main/resources/logback.xml` — конфигурация логирования.

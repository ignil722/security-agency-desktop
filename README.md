# Security Agency Desktop

Учебный кроссплатформенный проект по дисциплине «Разработка кроссплатформенных приложений».

## Стек

- Java 17+
- JavaFX
- JDBC
- H2 Database
- SLF4J + Logback
- Maven

## Запуск

```bash
mvn javafx:run
```

В IntelliJ IDEA откройте каталог с файлом [pom.xml](pom.xml) как Maven-проект. В Project Structure выберите установленный JDK 17 или новее (проверено на JDK 23). Дождитесь импорта зависимостей Maven и запустите конфигурацию **Security Agency**. Она вызывает [Launcher.java](src/main/java/com/securityagency/app/Launcher.java) и использует корень проекта как рабочий каталог. Целевая версия компиляции — Java 17.

Файловая база H2 создаётся в каталоге database, журнал приложения — в logs. У проекта есть демонстрационные SQL-данные. Для проверки на копии исходной базы укажите отдельный рабочий каталог с копией папки database.

## Проверка

```bash
mvn test
mvn javadoc:javadoc
```

## Основные артефакты

- SQL-скрипты: [schema.sql](src/main/resources/db/schema.sql), [data.sql](src/main/resources/db/data.sql)
- FXML-представления: [src/main/resources/com/securityagency/view](src/main/resources/com/securityagency/view)
- JavaDoc: [docs/javadoc/index.html](docs/javadoc/index.html)
- Диаграммы: [docs/diagrams](docs/diagrams)
- Скриншоты форм: [docs/screenshots](docs/screenshots)
- Пояснительная записка передаётся отдельно в формате DOCX.
- Пользовательское руководство: [user-guide.md](docs/user-guide.md)

## Структура проекта

- `src/main/java/com/securityagency/model` — модели данных
- `src/main/java/com/securityagency/dao` — DAO-интерфейсы
- `src/main/java/com/securityagency/dao/impl` — JDBC-реализации
- `src/main/java/com/securityagency/controller` — контроллеры JavaFX
- `src/main/resources/com/securityagency/view` — FXML-файлы
- `docs` — документация, диаграммы, скриншоты и отчет

# Night City GameStore

## За проекта

Курсова работа на Java за управление на магазин за видеоигри.
Графичният интерфейс е направен със Swing, а данните се
съхраняват в MS SQL Server.

Дизайнът е вдъхновен от Cyberpunk 2077.

## Функции

- Показване на всички игри
- Добавяне, редактиране и изтриване на игри
- Търсене по заглавие
- Сортиране
- Проверка на въведените данни

## Използвани технологии

- Java 25
- Java Swing
- MS SQL Server Express
- JDBC Driver 13.6.2
- Visual Studio Code

## База данни

Базата се казва GameStore и съдържа една таблица (games)
с 22 видеоигри.

За създаване на базата може да се използва GameStore.sql
или резервното копие GameStore.bak.

Връзката е чрез Windows Authentication на
127.0.0.1:1433. При нужда настройките могат да се
променят в Database.java.

## Стартиране

Необходими са Java JDK 25 и настроен SQL Server
с достъп до базата GameStore.

Командите се изпълняват от главната папка на проекта.

Компилиране:

```powershell
javac -cp "lib/*" -d bin src/*.java
```

Стартиране:

```powershell
java --enable-native-access=ALL-UNNAMED "-Djava.library.path=lib" -cp "bin;lib/*" App
```

## Структура

- src - Java код
- lib - JDBC библиотеки
- assets - иконка
- bin - компилирани файлове

Цените и наличностите на игрите са примерни.

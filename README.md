# Todo Notification System (Java)

A small Java 17 / Maven console project demonstrating the **Observer** and **Strategy** design patterns in a Todo application.

## Features
- `TodoEvent` describes CREATE, UPDATE and DELETE events.
- `TodoObserver` defines the observer contract.
- `EmailObserver` and `LoggingObserver` react to Todo changes.
- `NotificationStrategy` defines interchangeable notification delivery strategies.
- `EmailNotificationStrategy` and `LoggingNotificationStrategy` implement delivery choices.
- The selected strategy can be changed at runtime using `NotificationPreference`.
- Todo create, read, update and delete operations trigger notifications.

> Email delivery is simulated with console output. To send real emails, integrate an email provider or JavaMail implementation and configure credentials securely.

## Requirements
- JDK 17 or later
- Maven 3.6 or later

## Run in terminal
From the project root:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.example.todo.Main"
```

If the Maven Exec plugin is not available, compile and run directly:

```bash
mkdir -p out
javac -d out $(find src/main/java -name "*.java")
java -cp out com.example.todo.Main
```

## Run in Eclipse
1. Extract the ZIP file.
2. Open Eclipse and select **File → Import → Maven → Existing Maven Projects**.
3. Browse to the extracted `TodoNotificationSystem` folder and select `pom.xml`.
4. Finish the import and wait for Maven to resolve the project.
5. Open `src/main/java/com/example/todo/Main.java`.
6. Right-click → **Run As → Java Application**.

## Project structure

```text
TodoNotificationSystem/
├── pom.xml
├── README.md
└── src/main/java/com/example/todo/
    ├── Main.java
    ├── model/Todo.java
    ├── observer/TodoEvent.java
    ├── observer/TodoObserver.java
    ├── observer/EmailObserver.java
    ├── observer/LoggingObserver.java
    ├── strategy/NotificationStrategy.java
    ├── strategy/EmailNotificationStrategy.java
    ├── strategy/LoggingNotificationStrategy.java
    ├── strategy/NotificationPreference.java
    └── service/TodoService.java
```

## Design pattern overview
- **Observer:** `TodoService` publishes events to registered observers after each successful create, update or delete operation.
- **Strategy:** `TodoService` delegates the selected delivery behavior to a `NotificationStrategy`. The preference can be changed without changing CRUD logic.

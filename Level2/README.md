# Level 2 - Intermediate Tasks

| Task | Program | Source file |
|---|---|---|
| Task 3 | Task Manager (CRUD) | `src/main/java/level2/TaskManager.java` |
| Task 4 | Temperature Converter | `src/main/java/level2/TemperatureConverter.java` |

## Build

```bash
cd ..
./build.sh
```

or with Maven:

```bash
mvn clean package
```

## Run

```bash
java -jar out/TaskManager.jar
java -jar out/TemperatureConverter.jar
```

or use the helper script:

```bash
./run.sh
```

## Task 3 - Task Manager

The `Task` class stores the id, title, description and status of a task. The
`TaskManager` class keeps all tasks in an `ArrayList` and the console menu gives
the five options:

1. Create a new task
2. View all tasks
3. Update a task
4. Delete a task
5. Exit

The update and delete options first ask for the task id, the task is then found in
the list before it is changed or removed.

## Task 4 - Temperature Converter

The program asks for a temperature value and then for the conversion direction.
Celsius to Fahrenheit uses `(celsius * 9 / 5) + 32` and Fahrenheit to Celsius uses
`(fahrenheit - 32) * 5 / 9`. The answer is rounded to two decimal places and a few
reference points are printed at the end.

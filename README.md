# Cognifyz Technologies - Software Development Internship

All six tasks from the Software Development task list are completed in Java 17.
Every level is kept in its own folder so it can be shared and reviewed separately.

| Level | Task | Program | Source file |
|---|---|---|---|
| 1 - Beginner | Task 1 | Number Guessing Game | `Level1/src/main/java/level1/NumberGuessingGame.java` |
| 1 - Beginner | Task 2 | Number Pattern Printer | `Level1/src/main/java/level1/PatternPrinter.java` |
| 2 - Intermediate | Task 3 | Task Manager (CRUD) | `Level2/src/main/java/level2/TaskManager.java` |
| 2 - Intermediate | Task 4 | Temperature Converter | `Level2/src/main/java/level2/TemperatureConverter.java` |
| 3 - Advanced | Task 5 | Task Manager with File Storage | `Level3/src/main/java/level3/PersistentTaskManager.java` |
| 3 - Advanced | Task 6 | Interactive Web Scraper | `Level3/src/main/java/level3/WebScraper.java` |

## Project structure

```
Cognifyz-Software-Development/
|-- README.md
|-- build.sh
|-- .gitignore
|-- Level1/
|   |-- README.md
|   |-- pom.xml
|   |-- run.sh
|   |-- out/                       runnable jars created by build.sh
|   `-- src/main/java/level1/
|       |-- NumberGuessingGame.java
|       `-- PatternPrinter.java
|-- Level2/
|   |-- README.md
|   |-- pom.xml
|   |-- run.sh
|   `-- src/main/java/level2/
|       |-- Task.java
|       |-- TaskManager.java
|       `-- TemperatureConverter.java
`-- Level3/
    |-- README.md
    |-- pom.xml
    |-- run.sh
    |-- lib/jsoup-1.17.2.jar
    `-- src/main/java/level3/
        |-- Task.java
        |-- PersistentTaskManager.java
        `-- WebScraper.java
```

## Requirements

- JDK 17 or above (`java -version`)
- Maven 3.8 or above, only needed if you want to build with the pom files
- Internet connection for the web scraping task

## Build

Linux and macOS:

```bash
./build.sh
```

The script compiles every level and creates a runnable jar for each program.
Maven works as well, run it inside the level folder you need:

```bash
cd Level3
mvn clean package
```

## Run

Linux and macOS:

```bash
java -jar Level1/out/NumberGuessingGame.jar
java -jar Level1/out/PatternPrinter.jar
java -jar Level2/out/TaskManager.jar
java -jar Level2/out/TemperatureConverter.jar
java -jar Level3/out/PersistentTaskManager.jar
java -jar Level3/out/WebScraper.jar
```

Windows (Command Prompt), inside the level folder:

```bat
mvn clean package
mvn exec:java -Dexec.mainClass="level1.NumberGuessingGame"
```

Windows without Maven:

```bat
javac -d out src\main\java\level1\*.java
java -cp out level1.NumberGuessingGame
```

For Level 3 the jsoup jar has to be on the classpath:

```bat
javac -cp lib\jsoup-1.17.2.jar -d out src\main\java\level3\*.java
java -cp "out;lib\jsoup-1.17.2.jar" level3.WebScraper
```

Each level folder also has a `run.sh` that asks which program you want to start.

## How the tasks were solved

**Task 1 - Number Guessing Game.** The program picks a random number between 1 and 100
and the player has five attempts. Every guess is compared with `if` and `else if`
statements and the game keeps the score, then ends with a win or a game over message.

**Task 2 - Number Pattern Printer.** A menu lets the user pick one of four patterns:
number pyramid, inverted number pyramid, Floyd's triangle and a star diamond. Nested
`for` loops build the rows and the spaces, and the rows count is checked before
printing.

**Task 3 - Task Manager (CRUD).** A `Task` class holds the id, title, description and
status. The `TaskManager` class keeps the tasks in an `ArrayList` and offers create,
read, update and delete through a console menu. The task id is used to find a task
before updating or deleting it.

**Task 4 - Temperature Converter.** The user enters a temperature and chooses the
direction, Celsius to Fahrenheit or Fahrenheit to Celsius. The conversion is done in
a separate method and the result is rounded to two decimal places.

**Task 5 - Task Manager with File Storage.** The Level 2 task manager was extended
with file input and output. Tasks are written to `tasks.txt` with one task per line
in the format `id|title|description|status`, and the file is read back when the
program starts. `try` and `catch` blocks handle the file errors, and a wrong line
in the file is skipped instead of stopping the program.

**Task 6 - Interactive Web Scraper.** The program uses the jsoup library to download
and parse web pages. A menu gives three choices: books with prices from
books.toscrape.com, quotes with the author from quotes.toscrape.com and a custom
website where the user enters any address. The results are printed in a numbered list
and the user decides how many items are shown.

## Notes

- The file `tasks.txt` is created in the folder where the program is started, it is
  the storage for Task 5 and it is listed in `.gitignore`.
- The web scraper needs an internet connection, if the page cannot be reached the
  program prints the reason instead of stopping.
- The scraping targets are public practice sites, they are only used for the demo.

## Sample output

Each level folder has a `sample-output.txt` file that shows a full run of the
programs, the same output that can be shown in the demo video.

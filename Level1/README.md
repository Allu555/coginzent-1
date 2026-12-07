# Level 1 - Beginner Tasks

| Task | Program | Source file |
|---|---|---|
| Task 1 | Number Guessing Game | `src/main/java/level1/NumberGuessingGame.java` |
| Task 2 | Number Pattern Printer | `src/main/java/level1/PatternPrinter.java` |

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
java -jar out/NumberGuessingGame.jar
java -jar out/PatternPrinter.jar
```

or use the helper script:

```bash
./run.sh
```

## Task 1 - Number Guessing Game

The game picks a random number between 1 and 100 and gives five attempts.
Conditional statements check every guess and the program shows whether the number is
higher or lower. When the number is found it prints the number of attempts used,
otherwise it prints the game over message with the correct number.

## Task 2 - Number Pattern Printer

The menu gives four patterns and the program asks for the number of rows.

1. Number pyramid
2. Inverted number pyramid
3. Floyd's triangle
4. Star diamond

Loops are used for the rows, the columns and the spaces in front of the pattern.

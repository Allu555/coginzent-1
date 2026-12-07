#!/usr/bin/env bash

set -e

LEVEL_DIR="$(cd "$(dirname "$0")" && pwd)"
OUT_DIR="$LEVEL_DIR/out"

build_if_needed () {
    if [ -f "$OUT_DIR/NumberGuessingGame.jar" ]; then
        return
    fi

    echo "Building the programs ..."

    if [ -f "$LEVEL_DIR/../build.sh" ]; then
        "$LEVEL_DIR/../build.sh"
        return
    fi

    mkdir -p "$OUT_DIR/classes"
    javac -d "$OUT_DIR/classes" $(find "$LEVEL_DIR/src" -name "*.java")
    jar --create --file "$OUT_DIR/NumberGuessingGame.jar" --main-class "level1.NumberGuessingGame" -C "$OUT_DIR/classes" .
    jar --create --file "$OUT_DIR/PatternPrinter.jar" --main-class "level1.PatternPrinter" -C "$OUT_DIR/classes" .
}

build_if_needed

echo "1. Number Guessing Game"
echo "2. Number Pattern Printer"
echo -n "Choose the program (1 or 2): "
read CHOICE

if [ "$CHOICE" = "1" ]; then
    java -jar "$OUT_DIR/NumberGuessingGame.jar"
elif [ "$CHOICE" = "2" ]; then
    java -jar "$OUT_DIR/PatternPrinter.jar"
else
    echo "Please enter 1 or 2."
fi

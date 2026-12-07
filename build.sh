#!/usr/bin/env bash

set -e

ROOT_DIR="$(cd "$(dirname "$0")" && pwd)"
JSOUP_VERSION="1.17.2"
JSOUP_JAR="$ROOT_DIR/Level3/lib/jsoup-$JSOUP_VERSION.jar"

if [ ! -f "$JSOUP_JAR" ]; then
    mkdir -p "$ROOT_DIR/Level3/lib"
    echo "Downloading jsoup $JSOUP_VERSION ..."
    curl -sSL -o "$JSOUP_JAR" "https://repo1.maven.org/maven2/org/jsoup/jsoup/$JSOUP_VERSION/jsoup-$JSOUP_VERSION.jar"
fi

build_jar () {
    LEVEL_DIR="$1"
    MAIN_CLASS="$2"
    JAR_NAME="$3"
    CLASSPATH="$4"
    WITH_JSOUP="$5"

    CLASSES_DIR="$LEVEL_DIR/out/classes"

    rm -rf "$CLASSES_DIR"
    mkdir -p "$CLASSES_DIR"

    if [ -n "$CLASSPATH" ]; then
        javac -cp "$CLASSPATH" -d "$CLASSES_DIR" $(find "$LEVEL_DIR/src" -name "*.java")
    else
        javac -d "$CLASSES_DIR" $(find "$LEVEL_DIR/src" -name "*.java")
    fi

    if [ "$WITH_JSOUP" = "yes" ]; then
        (cd "$CLASSES_DIR" && jar --extract --file "$JSOUP_JAR")
    fi

    jar --create --file "$LEVEL_DIR/out/$JAR_NAME" --main-class "$MAIN_CLASS" -C "$CLASSES_DIR" .
    rm -rf "$CLASSES_DIR"
    echo "Created $LEVEL_DIR/out/$JAR_NAME"
}

echo "Building Level 1 ..."
build_jar "$ROOT_DIR/Level1" "level1.NumberGuessingGame" "NumberGuessingGame.jar" "" "no"
build_jar "$ROOT_DIR/Level1" "level1.PatternPrinter" "PatternPrinter.jar" "" "no"

echo "Building Level 2 ..."
build_jar "$ROOT_DIR/Level2" "level2.TaskManager" "TaskManager.jar" "" "no"
build_jar "$ROOT_DIR/Level2" "level2.TemperatureConverter" "TemperatureConverter.jar" "" "no"

echo "Building Level 3 ..."
build_jar "$ROOT_DIR/Level3" "level3.PersistentTaskManager" "PersistentTaskManager.jar" "$JSOUP_JAR" "no"
build_jar "$ROOT_DIR/Level3" "level3.WebScraper" "WebScraper.jar" "$JSOUP_JAR" "yes"

echo ""
echo "Build finished. Run a program with:"
echo "  java -jar Level1/out/PatternPrinter.jar"

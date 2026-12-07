#!/usr/bin/env bash

set -e

LEVEL_DIR="$(cd "$(dirname "$0")" && pwd)"
OUT_DIR="$LEVEL_DIR/out"
JSOUP_JAR="$LEVEL_DIR/lib/jsoup-1.17.2.jar"

build_if_needed () {
    if [ -f "$OUT_DIR/WebScraper.jar" ]; then
        return
    fi

    echo "Building the programs ..."

    if [ -f "$LEVEL_DIR/../build.sh" ]; then
        "$LEVEL_DIR/../build.sh"
        return
    fi

    if [ ! -f "$JSOUP_JAR" ]; then
        mkdir -p "$LEVEL_DIR/lib"
        curl -sSL -o "$JSOUP_JAR" "https://repo1.maven.org/maven2/org/jsoup/jsoup/1.17.2/jsoup-1.17.2.jar"
    fi

    mkdir -p "$OUT_DIR/classes"
    javac -cp "$JSOUP_JAR" -d "$OUT_DIR/classes" $(find "$LEVEL_DIR/src" -name "*.java")
    (cd "$OUT_DIR/classes" && jar --extract --file "$JSOUP_JAR")
    jar --create --file "$OUT_DIR/PersistentTaskManager.jar" --main-class "level3.PersistentTaskManager" -C "$OUT_DIR/classes" .
    jar --create --file "$OUT_DIR/WebScraper.jar" --main-class "level3.WebScraper" -C "$OUT_DIR/classes" .
}

build_if_needed

echo "1. Task Manager with File Storage"
echo "2. Web Scraper"
echo -n "Choose the program (1 or 2): "
read CHOICE

if [ "$CHOICE" = "1" ]; then
    java -jar "$OUT_DIR/PersistentTaskManager.jar"
elif [ "$CHOICE" = "2" ]; then
    java -jar "$OUT_DIR/WebScraper.jar"
else
    echo "Please enter 1 or 2."
fi

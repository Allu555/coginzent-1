# Level 3 - Advanced Tasks

| Task | Program | Source file |
|---|---|---|
| Task 5 | Task Manager with File Storage | `src/main/java/level3/PersistentTaskManager.java` |
| Task 6 | Interactive Web Scraper | `src/main/java/level3/WebScraper.java` |

## Build

```bash
cd ..
./build.sh
```

The jsoup library is already in `lib/jsoup-1.17.2.jar`, the build script downloads
it again only if the file is missing. With Maven the dependency is taken from
`pom.xml`:

```bash
mvn clean package
```

## Run

```bash
java -jar out/PersistentTaskManager.jar
java -jar out/WebScraper.jar
```

or use the helper script:

```bash
./run.sh
```

## Task 5 - Task Manager with File Storage

The Level 2 task manager with file input and output added. The menu has two extra
options, save the tasks to the file and the tasks are saved automatically when the
program closes.

The file format is one task per line:

```
1|Finish the internship task|Level 1 and 2 are done|Pending
```

The four parts are the id, the title, the description and the status. When the
program starts it reads the file and puts the tasks back into the list, the id
counter continues after the highest id that was loaded. Errors while reading or
writing the file are handled and shown to the user, a line with a wrong format is
skipped.

## Task 6 - Interactive Web Scraper

The program downloads a web page with jsoup and shows the data in a numbered list.
The menu gives three choices:

1. Book titles, prices and availability from books.toscrape.com
2. Quotes, authors and tags from quotes.toscrape.com
3. Headings and links from any website that the user enters

The user also enters how many items should be shown. The custom website option adds
`https://` automatically when the address is typed without it, and the connection
errors are printed with the reason.

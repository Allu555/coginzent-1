package level3;

import java.io.IOException;
import java.util.Scanner;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class WebScraper {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0;

        System.out.println("===== WEB SCRAPER =====");
        System.out.println("1. Book titles and prices from books.toscrape.com");
        System.out.println("2. Quotes and authors from quotes.toscrape.com");
        System.out.println("3. Headings and links from a custom website");
        System.out.print("Select a website (1-3): ");
        choice = input.nextInt();

        System.out.print("How many items should be shown? ");
        int limit = input.nextInt();

        if (limit < 1) {
            System.out.println("The number of items should be 1 or more.");
            input.close();
            return;
        }

        if (choice == 1) {
            scrapeBooks(limit);
        } else if (choice == 2) {
            scrapeQuotes(limit);
        } else if (choice == 3) {
            scrapeCustomSite(input, limit);
        } else {
            System.out.println("Invalid choice. Please select from 1 to 3.");
        }

        input.close();
    }

    static void scrapeBooks(int limit) {
        String url = "https://books.toscrape.com/";
        System.out.println();
        System.out.println("Fetching book details from " + url);

        try {
            Document document = Jsoup.connect(url).userAgent("Mozilla/5.0").timeout(15000).get();
            Elements books = document.select("article.product_pod");

            System.out.println();
            System.out.println("--- Books Found ---");
            int shown = 0;

            for (int i = 0; i < books.size() && shown < limit; i++) {
                Element book = books.get(i);
                Element bookLink = book.selectFirst("h3 a");
                String title = bookLink.attr("title");

                if (title.length() == 0) {
                    title = bookLink.text();
                }

                String price = book.select("p.price_color").text();
                String availability = book.select("p.instock.availability").text();

                shown = shown + 1;
                System.out.println(shown + ". " + title);
                System.out.println("   Price: " + price);
                System.out.println("   Availability: " + availability);
            }

            System.out.println("Total books available on the site: " + books.size());
            System.out.println("Books shown: " + shown);
        } catch (IOException error) {
            System.out.println("Could not fetch the page. Please check the internet connection.");
            System.out.println("Reason: " + error.getMessage());
        }
    }

    static void scrapeQuotes(int limit) {
        String url = "https://quotes.toscrape.com/";
        System.out.println();
        System.out.println("Fetching quotes from " + url);

        try {
            Document document = Jsoup.connect(url).userAgent("Mozilla/5.0").timeout(15000).get();
            Elements quotes = document.select("div.quote");

            System.out.println();
            System.out.println("--- Quotes Found ---");
            int shown = 0;

            for (int i = 0; i < quotes.size() && shown < limit; i++) {
                Element quote = quotes.get(i);
                String text = quote.select("span.text").text();
                String author = quote.select("small.author").text();
                Elements tagList = quote.select("a.tag");
                StringBuilder tagText = new StringBuilder();

                for (int t = 0; t < tagList.size(); t++) {
                    if (t > 0) {
                        tagText.append(", ");
                    }
                    tagText.append(tagList.get(t).text());
                }

                shown = shown + 1;
                System.out.println(shown + ". " + text);
                System.out.println("   by " + author);
                if (tagText.length() > 0) {
                    System.out.println("   Tags: " + tagText.toString());
                }
            }

            System.out.println("Total quotes found: " + quotes.size());
            System.out.println("Quotes shown: " + shown);
        } catch (IOException error) {
            System.out.println("Could not fetch the page. Please check the internet connection.");
            System.out.println("Reason: " + error.getMessage());
        }
    }

    static void scrapeCustomSite(Scanner input, int limit) {
        input.nextLine();
        System.out.print("Enter the website address: ");
        String url = input.nextLine();

        if (url.startsWith("http") == false) {
            url = "https://" + url;
        }

        System.out.println();
        System.out.println("Fetching content from " + url);

        try {
            Document document = Jsoup.connect(url).userAgent("Mozilla/5.0").timeout(15000).get();
            Elements headings = document.select("h1, h2, h3");
            Elements links = document.select("a[href]");

            System.out.println();
            System.out.println("--- Headings Found ---");
            int shown = 0;

            for (int i = 0; i < headings.size() && shown < limit; i++) {
                shown = shown + 1;
                System.out.println(shown + ". " + headings.get(i).text());
            }

            if (shown == 0) {
                System.out.println("No headings were found on this page.");
            }

            System.out.println();
            System.out.println("--- Links Found ---");
            shown = 0;

            for (int i = 0; i < links.size() && shown < limit; i++) {
                Element link = links.get(i);
                String linkText = link.text();
                String linkAddress = link.attr("href");

                if (linkText.length() == 0) {
                    continue;
                }

                shown = shown + 1;
                System.out.println(shown + ". " + linkText + " -> " + linkAddress);
            }

            if (shown == 0) {
                System.out.println("No links were found on this page.");
            }

            System.out.println("Total headings: " + headings.size());
            System.out.println("Total links: " + links.size());
        } catch (IOException error) {
            System.out.println("Could not fetch the page. Please check the address and the internet connection.");
            System.out.println("Reason: " + error.getMessage());
        }
    }
}

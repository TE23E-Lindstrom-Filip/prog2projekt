package fl;

import java.util.ArrayList;
import java.util.ArrayList;
import java.util.Scanner;
import kong.unirest.Unirest;
import kong.unirest.json.JSONArray;
import kong.unirest.json.JSONObject;
import kong.unirest.HttpResponse;
import kong.unirest.JsonNode;

public class Main {
    private static ArrayList<Books> bookList = new ArrayList<>();
    private static ArrayList<Magazines> magazineList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    private static final String SERVER_URL = "http://10.151.168.5:3134/";

    public static void main(String[] args) {
        System.out.println("=== Välkommen till LibrarySystems! ===");

        boolean running = true;
        while (running) {
            visaMeny();
            int val = lassInVal();
            switch (val) {
                case 1:
                    hamtaBocker();
                    break;
                case 2:
                    hamtaTidningar();
                    break;
                case 3:
                    skrivutPublikationer();
                    break;
                case 4:
                    laggTillBok();
                    break;
                case 5:
                    laggTillTidning();
                    break;
                case 6:
                    System.out.println("!Avslutar librarysystems!");
                    running = false;
                    break;
                default:
                    System.out.println("ogiltigt val. Försök igen!");
            }
        }
        scanner.close();
        Unirest.shutDown();
    }

    private static Void visaMeny() {
        System.out.println(" ---- Huvudmeny ----");
        System.out.println("1. Hämta böcker från server");
        System.out.println("2. Hämta tidningar från server");
        System.out.println("3. Skriv ut böcker och tidningar");
        System.out.println("4. Lägg till bok");
        System.out.println("Lägg till tidning");
        System.out.println("6. Avsluta");
        System.out.println("Välj (1-6):");
    }

    private static int lassInVal() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void hamtaBocker() {
        System.out.println("--- Hämtar böcker från server ---");
        try {
            HttpResponse<JsonNode> response = Unirest.get(SERVER_URL + "/books").asJson();

            if (response.getStatus() != 200) {
                System.out.println("Server svarade med status" + response.getStatus());
                return;
            }

            JSONArray booksArray = response.getBody().getObject().getJSONArray("books");

            bookList.clear();
            for (int i = 0; i < booksArray.length(); i++) {
                JSONObject b = booksArray.getJSONObject(i);
                bookList.add(new Books(
                        b.getString("id"),
                        b.getString("title"),
                        b.getBoolean("isAvailable"),
                        b.getString("author"),
                        b.getString("genre"),
                        b.getInt("pages")));
            }
            System.out.println("Yes" + bookList.size() + "böckerhämtade");

        } catch (Exception e) {
            System.out.println("No " + e.getMessage());
        }
    }

    private static void hamtaTidningar() {
        System.out.println(" --- Hämta tidningar från server ---");
        try {
            HttpResponse<JsonNode> response = Unirest.get(SERVER_URL + "/magazines").asJson();

            if (response.getStatus() != 200) {
                System.out.println("Server svarade med status" + response.getStatus());
                return;
            }

            JSONArray magazinesArray = response.getBody().getObject().getJSONArray("magazines");

            magazineList.clear();
            for (int i = 0; i < magazinesArray.length(); i++) {
                JSONObject m = magazinesArray.getJSONObject(i);
                magazineList.add(new Magazines(
                        m.getString("id"),
                        m.getString("title"),
                        m.getBoolean("isAvailable"),
                        m.getInt("issuenumber"),
                        m.getString("category"),
                        m.getInt("publishedÿear")));
            }
            System.out.println("Yes" + magazineList.size() + "Tidningar hämtade!");

        } catch (Exception e) {
            System.out.println("Fel" + e.getMessage());
        }
    }

    private static void skrivutPublikationer() {
        System.out.println(" --- Böcker --- ");

        if (bookList.isEmpty()) {
            System.out.println("Inga böcker hämtade ännu!");
        } else {
            for (int i = 0; i < bookList.size(); i++) {
                System.out.println((i + 1) + " . " + bookList.get(i));
            }
        }

        System.out.println(" --- Tidningar ---");
        if (magazineList.isEmpty()) {
            System.out.println("Inga tidningar hämtade ännu.");
        } else {
            for (int i = 0; i < magazineList.size(); i++) {
                System.out.println((i + 1) + "." + magazineList.get(i));
            }
        }
    }

    private static void laggTillBok() {
        System.out.println(" --- lägg till ny bok ---");

        System.out.println("Titel: ");
        String title = scanner.nextLine();

        System.out.println("Författare: ");
        String author = scanner.nextLine();

        System.out.println("Genre");
        String genre = scanner.nextLine();

        System.out.println("Antal sidor: ");
        int pages = Integer.parseInt(scanner.nextLine());

        String id = "LOCAL_B" + (bookList.size() + 1);
        Books nyBok = new Books(id, title, true, author, genre, pages);

        bookList.add(nyBok);

        System.out.println("Yes Bok tillagd:" + nyBok);
    }

    private static void laggTillTidning() {
        System.out.println(" --- Lägg till ny Tidning ---");

        System.out.println("Titel: ");
        String title = scanner.nextLine();

        System.out.println("Utgåvenummer: ");
        int issuenumber = Integer.parseInt(scanner.nextLine());

        System.out.println("Kategori: ");
        String category = scanner.nextLine();

        System.out.println("Utgivningsår: ");
        int publishedyear = Integer.parseInt(scanner.nextLine());

        String id = "LOCAL_M" + (magazineList.size() + 1);
        Magazines nyTidning = new Magazines(id, title, true, issuenumber, category, publishedyear);

        magazineList.add(nyTidning);

        System.out.println("Yes Ny tidning tillagd: " + nyTidning);
    }
}
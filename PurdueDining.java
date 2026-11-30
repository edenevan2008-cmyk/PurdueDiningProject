package CS193Project;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class PurdueDining {


    //Connecting the the Purdingdining website in order to get some information of the nutrition facts.
    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    public static void main(String[] args) {

        //Arbitrary
        String location = "Earhart";

        String date = LocalDate.now(ZoneId.of("America/Indiana/Indianapolis"))
                .format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));

        String url = "https://api.hfs.purdue.edu/menus/v2/locations/"
                + location + "/" + date + "/";

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(20))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() == 200) {
                String menu = response.body();
                System.out.println(menu);
            } else {
                System.out.println("HTTP error: " + response.statusCode());
                System.out.println(response.body());
            }
        } catch (IOException e) {
            System.out.println("Could not retrieve menu: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Request interrupted.");
        }

    }

    public String getMenu(String location, String date)
            throws IOException, InterruptedException {
    //Using this command, I replace the URL with the certain location that the USER entered.
        String url = "https://api.hfs.purdue.edu/menus/v2/locations/"
                + location.replace(" ", "%20") + "/" + date + "/";
    //The date is changed as well
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(20))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
    //Fail safe if the server takes too long with one entry.
        if (response.statusCode() != 200) {
            throw new IOException(
                    "Could not get menu. HTTP status: " + response.statusCode()
            );
        }

        return response.body();
    }

    //Method to retrieve Nutritional facts, uses ID since it is the easiest for Computers to recognize
    public static String getItem(String id)
            throws IOException, InterruptedException {

        String url = "https://api.hfs.purdue.edu/menus/v2/items/" + id;
        //Same request building with the URL, this time it adds the ID of the food
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(20))
                .GET()
                .build();

        HttpResponse<String> response = CLIENT.send(
                request, HttpResponse.BodyHandlers.ofString());
        //Fail safe
        if (response.statusCode() != 200) {
            throw new IOException(
                    "Item request failed: " + response.statusCode());
        }
        // the returned string that contains the nutrition facts are in a JSON string within the body of the response.
        return response.body();
    }
}

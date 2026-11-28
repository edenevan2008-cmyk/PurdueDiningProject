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
    public static void main(String[] args) {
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

        String url = "https://api.hfs.purdue.edu/menus/v2/locations/"
                + location.replace(" ", "%20") + "/" + date + "/";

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

        if (response.statusCode() != 200) {
            throw new IOException(
                    "Could not get menu. HTTP status: " + response.statusCode()
            );
        }

        return response.body();
    }
}

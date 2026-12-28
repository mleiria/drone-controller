package pt.mleiria.drone.test.service;

import pt.mleiria.drone.model.Location;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Random;

public class TestRunner {


    public static void main(String[] args) throws InterruptedException {
        double currentAltitude = 0.0;
        //sendFakeCoordinates(currentAltitude);
        while (true) {
            final double updatedAltitude = simulateSmoothAscendingAltitude(currentAltitude);
            sendFakeCoordinates(updatedAltitude);
            currentAltitude = updatedAltitude;
            Thread.sleep(500); // Send coordinates every 5 seconds
        }
    }

    private static void sendFakeCoordinates(final double currentAltitude) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            Random random = new Random();
            double latitude = -90 + 180 * random.nextDouble();
            double longitude = -180 + 360 * random.nextDouble();

            final Location location = new Location(latitude, longitude, currentAltitude, System.currentTimeMillis());

//            String json = String.format("{\"latitude\":%.6f,\"longitude\":%.6f}", latitude, longitude);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/api/telemetry/coords"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(new ObjectMapper().writeValueAsString(location)))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Sent fake coordinates: " + location);
            System.out.println("Response status code: " + response.statusCode());

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static double simulateSmoothAscendingAltitude(final double currentAltitude){
        final Random random = new Random();
        if(random.nextDouble() > 0.3){
            final double newAltitude = Math.max(currentAltitude + 10.0, 0.0);

            return Math.min(newAltitude, 500.0);
        }else {
            return Math.max(currentAltitude - 10.0, 0.0);
        }
    }
}

package observation;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.animation.*;
import javafx.util.Duration;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Pos;
import javafx.stage.Stage;

import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.util.concurrent.*;
import java.util.regex.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OBS15 extends Application {

    private LineChart<Number, Number> chart;
    private XYChart.Series<Number, Number> temp, humid;
    private Timeline timeline;
    private Label status;
    private TextField city;

    private int time = 0;
    private boolean running = false;
    private boolean paused = false;
    private boolean simulateError = false;
    private boolean fetching = false;

    private final int MAX_POINTS = 20;

    private final ExecutorService executor =
        Executors.newSingleThreadExecutor();

    private final HttpClient client = HttpClient.newHttpClient();

    @Override
    public void start(Stage stage) {

        // Student details
        Label name = new Label("");
        Label roll = new Label("");

        name.setStyle("-fx-font-size:18px;-fx-font-weight:bold;");
        roll.setStyle("-fx-font-size:16px;");

        VBox student = new VBox(8, name, roll);
        student.setAlignment(Pos.CENTER);

        // City input
        city = new TextField("Avadi");
        city.setMaxWidth(200);

        // Chart axes
        NumberAxis x = new NumberAxis();
        NumberAxis y = new NumberAxis();

        x.setLabel("Time (Readings)");
        y.setLabel("Sensor Values");

        chart = new LineChart<>(x, y);
        chart.setTitle("Real-Time Temperature and Humidity");
        chart.setAnimated(false);

        temp = new XYChart.Series<>();
        temp.setName("Temperature (°C)");

        humid = new XYChart.Series<>();
        humid.setName("Humidity (%)");

        chart.getData().addAll(temp, humid);

        // Buttons
        Button start = new Button("Start");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");
        Button error = new Button("Simulate Data Error");

        String style =
            "-fx-background-color:#2563eb;" +
            "-fx-text-fill:white;" +
            "-fx-font-weight:bold;" +
            "-fx-padding:10 18;";

        start.setStyle(style);
        pause.setStyle(style);
        stop.setStyle(style);
        error.setStyle(style);

        status = new Label("Status: Ready");

        start.setOnAction(e -> startUpdates());
        pause.setOnAction(e -> pauseUpdates());
        stop.setOnAction(e -> stopUpdates());

        error.setOnAction(e -> {
            simulateError = true;
            status.setText("Status: Data error scheduled");
        });

        // Layout
        HBox location = new HBox(
            10, new Label("Enter City:"), city
        );
        location.setAlignment(Pos.CENTER);

        HBox buttons = new HBox(
            12, start, pause, stop, error
        );
        buttons.setAlignment(Pos.CENTER);

        Label credit = new Label("Weather Data: Open-Meteo API");

        VBox root = new VBox(
            15, student, location, chart, buttons, status, credit
        );

        root.setAlignment(Pos.CENTER);
        root.setStyle(
            "-fx-padding:20;-fx-background-color:#eef2ff;"
        );

        stage.setScene(new Scene(root, 900, 650));
        stage.setTitle("NAME:KAVINRAJA A R,REG_NO:2117250020194");
        stage.show();

        // Update every 5 seconds
        timeline = new Timeline(
            new KeyFrame(
                Duration.seconds(5),
                e -> fetchWeather()
            )
        );

        timeline.setCycleCount(Timeline.INDEFINITE);

        stage.setOnCloseRequest(e -> {
            timeline.stop();
            executor.shutdownNow();
        });
    }

    // Start updates
    private void startUpdates() {

        if (running) return;

        running = true;

        if (paused) {
            paused = false;
            timeline.play();
            fetchWeather();
        } else {
            fetchWeather();
            timeline.playFromStart();
        }
    }

    // Pause updates
    private void pauseUpdates() {

        if (running) {
            timeline.pause();
            running = false;
            paused = true;
            status.setText("Status: Paused");
        }
    }

    // Stop and reset
    private void stopUpdates() {

        timeline.stop();

        running = false;
        paused = false;
        simulateError = false;
        time = 0;

        temp.getData().clear();
        humid.getData().clear();

        status.setText("Status: Stopped");
    }

    // Extract numerical values from JSON
    private double getValue(String json, String key) {

        Pattern p = Pattern.compile(
            "\"" + key + "\"\\s*:\\s*(-?[0-9]+(?:\\.[0-9]+)?)"
        );

        Matcher m = p.matcher(json);

        if (m.find())
            return Double.parseDouble(m.group(1));

        throw new RuntimeException("Missing " + key);
    }

    // Extract text from JSON
    private String getString(String json, String key) {

        Pattern p = Pattern.compile(
            "\"" + key + "\"\\s*:\\s*\"([^\"]+)\""
        );

        Matcher m = p.matcher(json);

        if (m.find()) return m.group(1);

        return "Unknown";
    }

    // Send HTTP request
    private String request(String url)
            throws IOException, InterruptedException {

        HttpRequest req = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .timeout(java.time.Duration.ofSeconds(20))
            .GET()
            .build();

        HttpResponse<String> response = client.send(
            req, HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200)
            throw new IOException(
                "HTTP Error: " + response.statusCode()
            );

        return response.body();
    }

    // Fetch weather data
    private void fetchWeather() {

        String place = city.getText().trim();

        if (place.isEmpty()) {
            status.setText("Enter a city name!");
            return;
        }

        if (simulateError) {
            simulateError = false;
            status.setText("Error: Simulated data failure");
            return;
        }

        if (fetching) return;

        fetching = true;
        status.setText("Status: Fetching weather...");

        executor.submit(() -> {

            try {

                // Find city coordinates
                String encoded = URLEncoder.encode(
                    place, StandardCharsets.UTF_8
                );

                String geoURL =
                    "https://geocoding-api.open-meteo.com/v1/search"
                    + "?name=" + encoded
                    + "&count=1&language=en&format=json";

                String geo = request(geoURL);

                if (!Pattern.compile(
                    "\"results\"\\s*:\\s*\\[\\s*\\{"
                ).matcher(geo).find()) {
                    throw new RuntimeException("City not found");
                }

                double lat = getValue(geo, "latitude");
                double lon = getValue(geo, "longitude");

                // Get current weather
                String weatherURL =
                    "https://api.open-meteo.com/v1/forecast"
                    + "?latitude=" + lat
                    + "&longitude=" + lon
                    + "&current=temperature_2m,relative_humidity_2m"
                    + "&timezone=auto";

                String data = request(weatherURL);

                int a = data.indexOf("\"current\"");
                int b = data.indexOf("}", a);

                if (a < 0 || b < 0)
                    throw new RuntimeException("Invalid API data");

                String current = data.substring(a, b + 1);

                double t = getValue(current, "temperature_2m");
                double h = getValue(current, "relative_humidity_2m");

                // Computer's current time
                String currentTime = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern(
                        "yyyy-MM-dd HH:mm:ss"
                    )
                );

                Platform.runLater(() -> {

                    fetching = false;

                    if (!running) return;

                    time++;

                    temp.getData().add(
                        new XYChart.Data<>(time, t)
                    );

                    humid.getData().add(
                        new XYChart.Data<>(time, h)
                    );

                    // Keep latest 20 readings
                    if (temp.getData().size() > MAX_POINTS) {
                        temp.getData().remove(0);
                        humid.getData().remove(0);
                    }

                    status.setText(String.format(
                        "Status: Running | %s | Temp: %.1f °C"
                        + " | Humidity: %.1f%% | Time: %s",
                        place, t, h, currentTime
                    ));
                });

            } catch (Exception ex) {

                Platform.runLater(() -> {
                    fetching = false;

                    if (running) {
                        status.setText(
                            "Error: " + ex.getMessage()
                        );
                    }
                });
            }
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}
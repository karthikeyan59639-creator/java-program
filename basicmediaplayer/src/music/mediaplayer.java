package music;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.text.Font;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.util.Duration;

import java.awt.MediaTracker;
import java.io.File;

public class mediaplayer extends Application {

    private MediaPlayer mediaPlayer;
    private MediaView mediaView;

    private Button playButton;
    private Button pauseButton;
    private Button stopButton;
    private Button openButton;

    private Slider progressSlider;
    private Label statusLabel;
    private Label timeLabel;
    private Label fileLabel;

    private boolean isSeeking = false;

    @Override
    public void start(Stage stage) {

        // Student details
        Label nameLabel = new Label("FX MEDIA PLAYER");
       

        nameLabel.setFont(new Font(16));
       

        VBox studentDetails = new VBox(5, nameLabel);
        studentDetails.setAlignment(Pos.CENTER_LEFT);

        // Video display
        mediaView = new MediaView();
        mediaView.setPreserveRatio(true);
        mediaView.setFitWidth(850);
        mediaView.setFitHeight(430);

        StackPane videoPane = new StackPane(mediaView);
        videoPane.setStyle("-fx-background-color: black;");
        videoPane.setMinHeight(300);
        videoPane.setPrefHeight(430);

        // File name
        fileLabel = new Label("No media file selected");
        fileLabel.setFont(new Font(14));

        // Progress slider
        progressSlider = new Slider(0, 100, 0);
        progressSlider.setDisable(true);
        progressSlider.setMaxWidth(Double.MAX_VALUE);

        // Time display
        timeLabel = new Label("00:00 / 00:00");

        // Buttons
        openButton = new Button("Open File");
        playButton = new Button("Play");
        pauseButton = new Button("Pause");
        stopButton = new Button("Stop");

        openButton.setPrefWidth(110);
        playButton.setPrefWidth(90);
        pauseButton.setPrefWidth(90);
        stopButton.setPrefWidth(90);

        // Status
        statusLabel = new Label("Status: Ready");
        statusLabel.setFont(new Font(14));

        // Button layout
        HBox buttons = new HBox(
                15, openButton, playButton, pauseButton, stopButton
        );

        buttons.setAlignment(Pos.CENTER);

        // Controls layout
        VBox controls = new VBox(
                10,
                fileLabel,
                progressSlider,
                timeLabel,
                buttons,
                statusLabel
        );

        controls.setPadding(new Insets(15));
        controls.setAlignment(Pos.CENTER);

        // Main layout
        VBox root = new VBox(
                15,
                studentDetails,
                videoPane,
                controls
        );

        root.setPadding(new Insets(15));
        root.setStyle("-fx-background-color: #f4f4f4;");

        // Button actions
        openButton.setOnAction(e -> openMedia(stage));
        playButton.setOnAction(e -> playMedia());
        pauseButton.setOnAction(e -> pauseMedia());
        stopButton.setOnAction(e -> stopMedia());

        // Slider drag handling
        progressSlider.valueChangingProperty().addListener(
                (observable, oldValue, newValue) -> {
                    isSeeking = newValue;
                }
        );

        progressSlider.setOnMouseReleased(e -> seekMedia());

        progressSlider.valueProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (isSeeking) {
                        updateTimeLabelFromSlider();
                    }
                }
        );

        Scene scene = new Scene(root, 900, 700);

        stage.setTitle("name:A karthikeyan , register no:2117250020186");
        stage.setScene(scene);
        stage.show();
    }

    // Open a media file
    private void openMedia(Stage stage) {

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Select Media File");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "All Files", "*.*"
                )
        );

        File file = fileChooser.showOpenDialog(stage);

        if (file != null) {
            loadMedia(file);
        }
    }

    // Load selected media
    private void loadMedia(File file) {

        try {

            // Dispose previous player
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                mediaPlayer.dispose();
                mediaPlayer = null;
            }

            mediaView.setMediaPlayer(null);

            progressSlider.setValue(0);
            progressSlider.setDisable(true);

            timeLabel.setText("00:00 / 00:00");
            fileLabel.setText(file.getName());

            statusLabel.setText("Status: Loading media...");

            isSeeking = false;

            // Create Media object
            Media media = new Media(file.toURI().toString());

            // Handle Media errors
            media.setOnError(() -> {
                Platform.runLater(() -> {
                    statusLabel.setText("Status: Error");
                    progressSlider.setDisable(true);

                    showError(
                            "Error: Unable to load media file.\n"
                            + media.getError()
                    );
                });
            });

            // Create player
            mediaPlayer = new MediaPlayer(media);

            mediaView.setMediaPlayer(mediaPlayer);

            // When media is ready
            mediaPlayer.setOnReady(() -> {

                Duration duration = mediaPlayer.getTotalDuration();

                if (duration != null
                        && !duration.isUnknown()
                        && !duration.isIndefinite()
                        && duration.toMillis() > 0) {

                    progressSlider.setMin(0);
                    progressSlider.setMax(duration.toMillis());
                    progressSlider.setValue(0);
                    progressSlider.setDisable(false);

                    timeLabel.setText(
                            "00:00 / " + formatTime(duration)
                    );
                }

                statusLabel.setText("Status: Ready");
            });

            // Update slider and time while playing
            mediaPlayer.currentTimeProperty().addListener(
                    (observable, oldTime, newTime) -> {

                        if (!isSeeking && newTime != null) {

                            progressSlider.setValue(
                                    newTime.toMillis()
                            );

                            updateTimeLabel(newTime);
                        }
                    }
            );

            // Player error handling
            mediaPlayer.setOnError(() -> {

                Platform.runLater(() -> {

                    statusLabel.setText("Status: Error");

                    String message =
                            "Error: Unable to load media file.";

                    if (mediaPlayer != null
                            && mediaPlayer.getError() != null) {

                        message += "\n"
                                + mediaPlayer.getError().getMessage();
                    }

                    showError(message);
                });
            });

            // When playback finishes
            mediaPlayer.setOnEndOfMedia(() -> {

                mediaPlayer.stop();
                mediaPlayer.seek(Duration.ZERO);

                progressSlider.setValue(0);

                statusLabel.setText("Status: Stopped");

                updateTimeLabel(Duration.ZERO);
            });

        } catch (Exception ex) {

            statusLabel.setText("Status: Error");

            showError(
                    "Error: Unable to load media file.\n"
                    + ex.getMessage()
            );
        }
    }

    // Play media
    private void playMedia() {

        if (mediaPlayer == null) {

            showError("Please load a media file first.");
            return;
        }

        try {

            MediaPlayer.Status currentStatus =
                    mediaPlayer.getStatus();

            // Restart after Stop or after reaching the end
            if (currentStatus == MediaPlayer.Status.STOPPED) {
                mediaPlayer.seek(Duration.ZERO);
            }

            Duration currentTime = mediaPlayer.getCurrentTime();
            Duration totalDuration = mediaPlayer.getTotalDuration();

            if (totalDuration != null
                    && !totalDuration.isUnknown()
                    && currentTime.greaterThanOrEqualTo(totalDuration)) {

                mediaPlayer.seek(Duration.ZERO);
            }

            mediaPlayer.play();

            statusLabel.setText("Status: Playing");

        } catch (Exception ex) {

            statusLabel.setText("Status: Error");

            showError(
                    "Unable to play media.\n"
                    + ex.getMessage()
            );
        }
    }

    // Pause media
    private void pauseMedia() {

        if (mediaPlayer == null) {
            statusLabel.setText("Status: Ready");
            return;
        }

        try {

            if (mediaPlayer.getStatus()
                    == MediaPlayer.Status.PLAYING) {

                mediaPlayer.pause();
                statusLabel.setText("Status: Paused");

            } else if (mediaPlayer.getStatus()
                    == MediaPlayer.Status.PAUSED) {

                statusLabel.setText("Status: Paused");

            } else {

                // Pause before Play
                statusLabel.setText("Status: Ready");
            }

        } catch (Exception ex) {

            showError(
                    "Unable to pause media.\n"
                    + ex.getMessage()
            );
        }
    }

    // Stop media and reset playback position
    private void stopMedia() {

        if (mediaPlayer == null) {
            statusLabel.setText("Status: Ready");
            return;
        }

        try {

            mediaPlayer.stop();
            mediaPlayer.seek(Duration.ZERO);

            progressSlider.setValue(0);

            updateTimeLabel(Duration.ZERO);

            statusLabel.setText("Status: Stopped");

        } catch (Exception ex) {

            showError(
                    "Unable to stop media.\n"
                    + ex.getMessage()
            );
        }
    }

    // Seek to selected position
    private void seekMedia() {

        if (mediaPlayer == null) {
            return;
        }

        try {

            Duration selectedTime =
                    Duration.millis(progressSlider.getValue());

            mediaPlayer.seek(selectedTime);

            updateTimeLabel(selectedTime);

            isSeeking = false;

        } catch (Exception ex) {

            showError("Unable to seek media.");
        }
    }

    // Update time label
    private void updateTimeLabel(Duration currentTime) {

        if (mediaPlayer == null) {
            return;
        }

        Duration totalDuration =
                mediaPlayer.getTotalDuration();

        timeLabel.setText(
                formatTime(currentTime)
                + " / "
                + formatTime(totalDuration)
        );
    }

    // Update time while dragging slider
    private void updateTimeLabelFromSlider() {

    

        Duration selectedTime =
                Duration.millis(progressSlider.getValue());

        Duration totalDuration =
                mediaPlayer.getTotalDuration();

        timeLabel.setText(
                formatTime(selectedTime)
                + " / "
                + formatTime(totalDuration)
        );
    }

    // Convert duration to MM:SS or HH:MM:SS
    private String formatTime(Duration duration) {

        if (duration == null
                || duration.isUnknown()
                || duration.isIndefinite()) {

            return "00:00";
        }

        int seconds = (int) duration.toSeconds();

        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int remainingSeconds = seconds % 60;

        if (hours > 0) {

            return String.format(
                    "%02d:%02d:%02d",
                    hours,
                    minutes,
                    remainingSeconds
            );

        } else {

            return String.format(
                    "%02d:%02d",
                    minutes,
                    remainingSeconds
            );
        }
    }

    // Show error dialog
    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Media Player Error");
        alert.setHeaderText("Media Error");
        alert.setContentText(message);

        alert.show();
    }

    // Cleanup when application closes
    @Override
    public void stop() {

        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }
    }

    // Main method
    public static void main(String[] args) {
        launch(args);
    }
}
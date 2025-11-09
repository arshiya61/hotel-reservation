package gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class HotelApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("🏨 Hotel Reservation System");

        Label title = new Label("Welcome to Hotel Reservation System");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2a4d69;");

        Button addRoomBtn = new Button("Add Room");
        Button viewRoomsBtn = new Button("View Rooms");
        Button bookRoomBtn = new Button("Book Room");
        Button exitBtn = new Button("Exit");

        addRoomBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        viewRoomsBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        bookRoomBtn.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");
        exitBtn.setStyle("-fx-background-color: #F44336; -fx-text-fill: white;");

        VBox layout = new VBox(15, title, addRoomBtn, viewRoomsBtn, bookRoomBtn, exitBtn);
        layout.setStyle("-fx-padding: 20; -fx-alignment: center; -fx-background-color: #f0f4f8;");

        Scene scene = new Scene(layout, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.show();

        // Event handling
        exitBtn.setOnAction(e -> primaryStage.close());
    }

    public static void main(String[] args) {
        launch(args);
    }
}

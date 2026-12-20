/*
Samuel Guizar
12/18/26
Module 11 Assignment
*/

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HBoxVBoxExample extends Application {

    @Override
    public void start(Stage stage) {

        //Create title and controls used in sign in form
        Label title = new Label("Sample Sign-In Form");
        Label usernameLabel = new Label("Username:");
        TextField usernameField = new TextField();

        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();

        Button signInButton = new Button("Sign In");
        Label message = new Label();

        //HBox places username label and text field in horizontal row
        HBox usernameRow = new HBox(10);
        usernameRow.setAlignment(Pos.CENTER_LEFT);
        usernameRow.getChildren().addAll(usernameLabel, usernameField);

        //HBox places password label and password field in another row
        HBox passwordRow = new HBox(10);
        passwordRow.setAlignment(Pos.CENTER_LEFT);
        passwordRow.getChildren().addAll(passwordLabel, passwordField);

        //Display simple message when user clicks button
        signInButton.setOnAction(event -> {
            String username = usernameField.getText();

            if (username.isEmpty() || passwordField.getText().isEmpty()) {
                message.setText("Please enter both fields.");
            } else {
                message.setText("Welcome, " + username + "!");
            }
        });

        //VBox stacks title, both HBox rows, button, and message vertically
        VBox mainLayout = new VBox(15);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setPadding(new Insets(20));
        mainLayout.getChildren().addAll(
                title,
                usernameRow,
                passwordRow,
                signInButton,
                message
        );

        //A Scene displays VBox layout in application window
        Scene scene = new Scene(mainLayout, 400, 250);

        stage.setTitle("JavaFX HBox and VBox Example");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        //Launch starts JavaFX application and calls start method
        launch(args);
    }
}
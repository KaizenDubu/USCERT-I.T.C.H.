package application;

import java.io.IOException;
import java.sql.*;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class loginController {

    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    private Label status;

    @FXML
    private TextField username;

    @FXML
    private PasswordField password;
    
    private DatabaseManager databaseManager;

    @FXML
    public void initialize() {
    	databaseManager = new DatabaseManager("jdbc:mysql://localhost:3306/uscert_itch", "root", "");
    	
        // Add key event listener to detect Enter key press
        password.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                try {
                    performLogin();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });

        username.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                try {
                    performLogin();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @FXML
    public void login(ActionEvent login) throws IOException {
        performLogin();
    }

    private void performLogin() throws IOException {
        String user = username.getText();
        String pass = password.getText();

        try {
            if (user.isEmpty() || pass.isEmpty()) {
                status.setText("FIELDS ARE EMPTY");
                status.setStyle("-fx-text-fill: orange");
                return;
            }

            boolean isAuthenticated = databaseManager.authenticateUser(user, pass);

            if (isAuthenticated) {
                status.setText(null);

                Parent root = FXMLLoader.load(getClass().getResource("people.fxml"));
                stage = (Stage) username.getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.centerOnScreen();
                stage.show();
            } else {
                status.setText("INVALID CREDENTIALS");
                status.setStyle("-fx-text-fill: red");
            }
        } catch (SQLException e) {
            status.setText("DATABASE ERROR");
            status.setStyle("-fx-text-fill: red");
            e.printStackTrace();
        }
    }

}
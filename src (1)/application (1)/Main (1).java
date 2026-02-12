package application;
	
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;


public class Main extends Application {
	@Override
	public void start(Stage stage) {
		try {
			Parent root = FXMLLoader.load(getClass().getResource("loginpage.fxml"));
			Scene scene = new Scene(root);
			
			String css = this.getClass().getResource("loginpage.css").toExternalForm();
			scene.getStylesheets().add(css);
			
			Image icon = new Image("uscert_logo.png");
			stage.getIcons().add(icon);
			stage.setTitle("USCERT ITCH");
			stage.setResizable(true);
			stage.setScene(scene);
			stage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		System.out.println("JavaFX Runtime Version: " + System.getProperty("javafx.runtime.version"));

		launch(args);
	}
}
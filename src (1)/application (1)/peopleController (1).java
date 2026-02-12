package application;

import java.io.IOException;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.cell.PropertyValueFactory;

public class peopleController {

	private Stage stage;
	private Scene scene;
	private Parent root;
	
    @FXML
    private ImageView peopleButton; // Reference to the existing ImageView in the FXML
    @FXML
    private ImageView inventoryButton;
    @FXML
    private ImageView lendButton;
    @FXML
    private ImageView accountButton;
    @FXML
    private TextField id_number_in;
    @FXML
    private TextField last_name_in;
    @FXML
    private TextField first_name_in;
    @FXML
    private TextField phone_number_in;
    @FXML
    private TextField program_in;
    @FXML
    private TextField school_in;
    @FXML
    private TableView<Person> people_table;
    @FXML
    private TableColumn<Person, String> student_id_col;
    @FXML
    private TableColumn<Person, String> last_name_col;
    @FXML
    private TableColumn<Person, String> first_name_col;
    @FXML
    private TableColumn<Person, String> phone_number_col;
    @FXML
    private TableColumn<Person, String> program_col;
    @FXML
    private TableColumn<Person, String> school_col;
    
    
    
  // Load images
    private final Image peoplePressed = new Image("peoplepressed.png");
    private final Image peopleCurrent = new Image("peoplecurrent.png");
    private final Image peopleHover = new Image("peoplehover.png");
    private final Image peopleCurrentHover = new Image("peoplecurrenthover.png");
    private final Image peopleCurrentHoverPressed = new Image("peoplecurrenthoverpressed.png");
    private final Image people = new Image("people.png");
    
    private final Image inventoryPressed = new Image("inventorypressed.png");
    private final Image inventoryCurrent = new Image("inventorycurrent.png");
    private final Image inventoryHover = new Image("inventoryhover.png");
    private final Image inventoryCurrentHover = new Image("inventorycurrenthover.png");
    private final Image inventory = new Image("inventory.png");
    
    private final Image lendPressed = new Image("lendpressed.png");
    private final Image lendCurrent = new Image("lendcurrent.png");
    private final Image lendHover = new Image("lendhover.png");
    private final Image lendCurrentHover = new Image("lendcurrenthover.png");
    private final Image lend = new Image("lend.png");
    
    private final Image accountPressed = new Image("accountpressed.png");
   // private final Image lendcurrent = new Image("lendcurrent.png");
    private final Image accountHover = new Image("accounthover.png");
    private final Image account = new Image("account.png");
    
    private DatabaseManager databaseManager;
    
    public void initialize() {
    	databaseManager = new DatabaseManager("jdbc:mysql://localhost:3306/uscert_itch", "root", "");
    	List<Person> studentList = databaseManager.getAllStudent();
    	
    	ObservableList<Person> observableList = FXCollections.observableArrayList(studentList);

        student_id_col.setCellValueFactory(new PropertyValueFactory<>("id"));
        last_name_col.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        first_name_col.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        phone_number_col.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        program_col.setCellValueFactory(new PropertyValueFactory<>("program"));
        school_col.setCellValueFactory(new PropertyValueFactory<>("school"));

        people_table.setItems(observableList);
        people_table.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                populateFields(newValue);
            }
        });
    	
    	peopleButton.setPickOnBounds(true); // Enable mouse events for transparent areas
    }
    
    public void peoplemousePressed() {
    	peopleButton.setImage(peopleCurrentHoverPressed); // Set the pressed image on the existing ImageView

    }
    
    public void peoplemouseReleased() {
    	peopleButton.setImage(peopleCurrentHover); // Set the original image back on the existing ImageView

    }
    
    public void peoplemouseEntered() {
    	peopleButton.setImage(peopleCurrentHover); // Change to hover image

    }

    public void peoplemouseExited() {
    	peopleButton.setImage(peopleCurrent); // Change back to the default image

    }
    
    /*------------------------------------------------------------------------------------------------------*/
    
    @FXML
    public void inventorymouseReleased(MouseEvent event) throws IOException {
        //inventoryButton.setImage(inventoryCurrentHover); // Set the pressed image on the existing ImageView

        // Load the inventory page
        Parent root = FXMLLoader.load(getClass().getResource("inventory.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }
    
    public void inventorymousePressed() {
    	inventoryButton.setImage(inventoryPressed); // Set the original image back on the existing ImageView

    }
    
    public void inventorymouseEntered() {
    	inventoryButton.setImage(inventoryHover); // Change to hover image

    }

    public void inventorymouseExited() {
    	inventoryButton.setImage(inventory); // Change back to the default image

    }
    
    /*------------------------------------------------------------------------------------------------------*/
    
    @FXML
    public void lendmouseReleased(MouseEvent event) throws IOException {
        //lendButton.setImage(lendPressed); // Set the pressed image on the existing ImageView

        // Load the inventory page
        Parent root = FXMLLoader.load(getClass().getResource("lend.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }
    
    @FXML
	private void handleLogout(ActionEvent event) throws IOException {
    	Parent root = FXMLLoader.load(getClass().getResource("loginpage.fxml"));
    	Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    	Scene scene = new Scene(root);
    	stage.setScene(scene);
    	stage.centerOnScreen();
    	stage.show();
}
    
    public void lendmousePressed() {
    	lendButton.setImage(lendPressed); // Set the original image back on the existing ImageView

    }
    
    public void lendmouseEntered() {
    	lendButton.setImage(lendHover); // Change to hover image

    }

    public void lendmouseExited() {
    	lendButton.setImage(lend); // Change back to the default image

    }
    
    /*------------------------------------------------------------------------------------------------------*/
    
    public void accountPressed() {
    	accountButton.setImage(accountPressed); // Set the pressed image on the existing ImageView

    }
    
    public void accountmouseReleased() {
    	accountButton.setImage(accountHover); // Set the original image back on the existing ImageView

    }
    
    public void accountmouseEntered() {
    	accountButton.setImage(accountHover); // Change to hover image

    }

    public void accountmouseExited() {
    	accountButton.setImage(account); // Change back to the default image

    }
    
    public void handleRowSelect(MouseEvent event) {
        // Get the selected item from the table
        Person selectedPerson = people_table.getSelectionModel().getSelectedItem();
        if (selectedPerson != null) {
            // Populate text fields with the selected person's data
            id_number_in.setText(selectedPerson.getId());
            last_name_in.setText(selectedPerson.getLastName());
            first_name_in.setText(selectedPerson.getFirstName());
            phone_number_in.setText(selectedPerson.getPhoneNumber());
            program_in.setText(selectedPerson.getProgram());
            school_in.setText(selectedPerson.getSchool());
        }
    }
    
    public void addPeople() {
        try {
            String idNumber = id_number_in.getText();
            String lastName = last_name_in.getText();
            String firstName = first_name_in.getText();
            String phoneNumber = phone_number_in.getText();
            String program = program_in.getText();
            String school = school_in.getText();

            if (idNumber.isEmpty() || lastName.isEmpty() || firstName.isEmpty() || phoneNumber.isEmpty() ||
                program.isEmpty() || school.isEmpty()) {
                System.out.println("Please fill in all fields.");
                return;
            }

            databaseManager.insertPersonData(idNumber, lastName, firstName, phoneNumber, program, school);
            System.out.println("Person added successfully!");
            
            refreshTable();

            id_number_in.clear();
            last_name_in.clear();
            first_name_in.clear();
            phone_number_in.clear();
            program_in.clear();
            school_in.clear();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public void updatePeople() {
        try {
            String idNumber = id_number_in.getText();
            String lastName = last_name_in.getText();
            String firstName = first_name_in.getText();
            String phoneNumber = phone_number_in.getText();
            String program = program_in.getText();
            String school = school_in.getText();

            if (idNumber.isEmpty() || lastName.isEmpty() || firstName.isEmpty() || phoneNumber.isEmpty() ||
                program.isEmpty() || school.isEmpty()) {
                System.out.println("Please fill in all fields.");
                return;
            }

            databaseManager.updatePersonData(idNumber, lastName, firstName, phoneNumber, program, school);
            System.out.println("Person updated successfully!");

            refreshTable();

            id_number_in.clear();
            last_name_in.clear();
            first_name_in.clear();
            phone_number_in.clear();
            program_in.clear();
            school_in.clear();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public void deletePeople() {
        Person selectedPerson = people_table.getSelectionModel().getSelectedItem();

        if (selectedPerson == null) {
            System.out.println("No person selected. Please select a person to delete.");
            return;
        }

        try {
            String id = selectedPerson.getId();
            System.out.println("Deleting person with ID: " + id);

            databaseManager.deletePersonData(id);

            refreshTable();

            id_number_in.clear();
            last_name_in.clear();
            first_name_in.clear();
            phone_number_in.clear();
            program_in.clear();
            school_in.clear();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void populateFields(Person person) {
        id_number_in.setText(person.getId());
        last_name_in.setText(person.getLastName());
        first_name_in.setText(person.getFirstName());
        phone_number_in.setText(person.getPhoneNumber());
        program_in.setText(person.getProgram());
        school_in.setText(person.getSchool());
    }
    
    private void refreshTable() {
        List<Person> studentList = databaseManager.getAllStudent();
        ObservableList<Person> observableList = FXCollections.observableArrayList(studentList);

        people_table.setItems(observableList);
    }
}

	
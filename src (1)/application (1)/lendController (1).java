package application;

import java.io.IOException;
import java.time.LocalDate;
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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.input.MouseEvent;

public class lendController {

	private Stage stage;
	private Scene scene;
	private Parent root;
	
    @FXML
    private ImageView peopleButton; 
    @FXML
    private ImageView inventoryButton;
    @FXML
    private ImageView lendButton;
    @FXML
    private ImageView accountButton;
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
    @FXML
    private TableView<Equipment> inventory_table;
    @FXML
    private TableColumn<Equipment, String> item_number_col;
    @FXML
    private TableColumn<Equipment, String> item_name_col;
    @FXML
    private TableColumn<Equipment, String> item_quantity_col;
    @FXML
    private TableView<BorrowingRecord> lend_table;
    @FXML
    private TableColumn<BorrowingRecord, String> item_borrowed_name_col;
    @FXML
    private TableColumn<BorrowingRecord, String> item_borrowed_quantity_col;
    @FXML
    private TextField selected_student_in;
    
  // Load images
    // Load images
    private final Image peoplePressed = new Image("peoplepressed.png");
    private final Image peoplecurrent = new Image("peoplecurrent.png");
    private final Image peopleHover = new Image("peoplehover.png");
    private final Image peopleCurrentHover = new Image("peoplecurrenthover.png");
    private final Image peopleCurrentHoverPressed = new Image("peoplecurrenthoverpressed.png");
    private final Image people = new Image("people.png");
    
    private final Image inventoryPressed = new Image("inventorypressed.png");
    private final Image inventorycurrent = new Image("inventorycurrent.png");
    private final Image inventoryHover = new Image("inventoryhover.png");
    private final Image inventoryCurrentHover = new Image("inventorycurrenthover.png");
    private final Image inventoryCurrentHoverPressed = new Image("inventorycurrenthoverpressed.png");
    private final Image inventory = new Image("inventory.png");
    
    private final Image lendPressed = new Image("lendpressed.png");
    private final Image lendcurrent = new Image("lendcurrent.png");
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
    	List<Equipment> equipmentList = databaseManager.getAllEquipment();
    	
    	
    	ObservableList<Person> observableList1 = FXCollections.observableArrayList(studentList);
    	ObservableList<Equipment> observableList2 = FXCollections.observableArrayList(equipmentList);

        student_id_col.setCellValueFactory(new PropertyValueFactory<>("id"));
        last_name_col.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        first_name_col.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        phone_number_col.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        program_col.setCellValueFactory(new PropertyValueFactory<>("program"));
        school_col.setCellValueFactory(new PropertyValueFactory<>("school"));
        
        item_number_col.setCellValueFactory(new PropertyValueFactory<>("id"));
    	item_name_col.setCellValueFactory(new PropertyValueFactory<>("itemName"));
    	item_quantity_col.setCellValueFactory(new PropertyValueFactory<>("itemQuantity"));
    	
    	item_borrowed_name_col.setCellValueFactory(new PropertyValueFactory<>("itemBorrowedName"));
    	item_borrowed_quantity_col.setCellValueFactory(new PropertyValueFactory<>("itemBorrowedQuantity"));

        people_table.setItems(observableList1);
        inventory_table.setItems(observableList2);
        
        people_table.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                String fullName = newValue.getFirstName() + " " + newValue.getLastName();
                selected_student_in.setText(fullName);
                
                List<BorrowingRecord> borrowingRecordList = databaseManager.getAllBorrowingRecordsByPerson(newValue.getId());
            	ObservableList<BorrowingRecord> observableList3 = FXCollections.observableArrayList(borrowingRecordList);
                lend_table.setItems(observableList3);
            }
        });
        
    	peopleButton.setPickOnBounds(true); // Enable mouse events for transparent areas
    }
    
    @FXML
    public void peoplemouseReleased(MouseEvent event) throws IOException {
        //peopleButton.setImage(peoplePressed); // Set the pressed image on the existing ImageView

        // Load the inventory page
        Parent root = FXMLLoader.load(getClass().getResource("people.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }
    
    public void peoplemousePressed() {
    	peopleButton.setImage(peoplePressed); // Set the original image back on the existing ImageView

    }
    
    public void peoplemouseEntered() {
    	peopleButton.setImage(peopleHover); // Change to hover image

    }

    public void peoplemouseExited() {
    	peopleButton.setImage(people); // Change back to the default image

    }
    
    /*------------------------------------------------------------------------------------------------------*/
    
    @FXML
    public void inventorymouseReleased(MouseEvent event) throws IOException {
        inventoryButton.setImage(inventoryPressed); // Set the pressed image on the existing ImageView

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
    
    public void lendmousePressed() {
    	lendButton.setImage(lendPressed); 

    }
    
    public void lendmouseReleased() {
    	lendButton.setImage(lendHover);
    }
    
    public void lendmouseEntered() {
    	lendButton.setImage(lendCurrentHover);

    }

    public void lendmouseExited() {
    	lendButton.setImage(lendcurrent); 

    }
    
    /*------------------------------------------------------------------------------------------------------*/
    
    public void accountPressed() {
    	accountButton.setImage(accountPressed); 

    }
    
    public void accountmouseReleased() {
    	accountButton.setImage(accountHover);

    }
    
    public void accountmouseEntered() {
    	accountButton.setImage(accountHover); 

    }

    public void accountmouseExited() {
    	accountButton.setImage(account); 

    }
    
    public void lendItem() {
        try {
        	Equipment selectedEquipment = inventory_table.getSelectionModel().getSelectedItem();
        	Person selectedPerson = people_table.getSelectionModel().getSelectedItem();
        	
			String selectedEquipmentId = selectedEquipment != null ? selectedEquipment.getId() : null;
			String selectedPersonId = selectedPerson != null ? selectedPerson.getId() : null;
			LocalDate dateBorrowed = LocalDate.now();

            if (selectedEquipmentId == null || selectedPersonId == null || selectedPersonId.isEmpty()) {
                System.out.println("Please select both an equipment item and a borrower.");
                return;
            }
            
            int currentQuantity = Integer.parseInt(selectedEquipment.getItemQuantity());
            if (currentQuantity <= 0) {
                System.out.println("Selected equipment is out of stock.");
                return;
            }
            
            boolean recordExists = databaseManager.doesBorrowingRecordExist(selectedEquipmentId, selectedPersonId);
            int updatedQuantity = currentQuantity - 1;
            
            if (recordExists) {
                int currentBorrowedQuantity = Integer.parseInt(databaseManager.getBorrowedQuantity(selectedEquipmentId, selectedPersonId));
                int newBorrowedQuantity = currentBorrowedQuantity + 1;
                databaseManager.updateBorrowingRecord(selectedEquipmentId, selectedPersonId, String.valueOf(newBorrowedQuantity));
            } else {
                databaseManager.insertBorrowingRecord(selectedEquipmentId, selectedPersonId, dateBorrowed, selectedEquipment.getItemName(), "1");
            }
            
            databaseManager.updateEquipmentData(selectedEquipmentId, selectedEquipment.getItemName(), String.valueOf(updatedQuantity));
            
            System.out.println("Borrowing record added successfully!");

            refreshTable(selectedPersonId);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public void returnItem() {
        try {
            BorrowingRecord selectedRecord = lend_table.getSelectionModel().getSelectedItem();
            
            if (selectedRecord == null) {
                System.out.println("Please select a record to return.");
                return;
            }
            
            String selectedEquipmentId = selectedRecord.getEquipment().getId();
            String selectedPersonId = selectedRecord.getBorrower().getId();
            
            int borrowedQuantity = Integer.parseInt(selectedRecord.getItemBorrowedQuantity());
            
            if (borrowedQuantity <= 0) {
                System.out.println("Invalid borrowed quantity.");
                return;
            }

            int updatedBorrowedQuantity = borrowedQuantity - 1;
            
            if (updatedBorrowedQuantity == 0) {
                databaseManager.deleteBorrowingRecord(selectedEquipmentId, selectedPersonId);
            } else {
                databaseManager.updateBorrowingRecord(selectedEquipmentId, selectedPersonId, String.valueOf(updatedBorrowedQuantity));
            }

            Equipment selectedEquipment = databaseManager.getEquipmentById(selectedEquipmentId);
            int currentQuantity = Integer.parseInt(selectedEquipment.getItemQuantity());
            int updatedQuantity = currentQuantity + 1;
            databaseManager.updateEquipmentData(selectedEquipmentId, selectedEquipment.getItemName(), String.valueOf(updatedQuantity));

            System.out.println("Equipment inventory updated successfully!");

            refreshTable(selectedPersonId);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void refreshTable(String selectedPersonId) {
    	List<Person> studentList = databaseManager.getAllStudent();
    	List<Equipment> equipmentList = databaseManager.getAllEquipment();
    	List<BorrowingRecord> borrowingRecordList = databaseManager.getAllBorrowingRecordsByPerson(selectedPersonId);
    	
    	ObservableList<Person> observableList1 = FXCollections.observableArrayList(studentList);
    	ObservableList<Equipment> observableList2 = FXCollections.observableArrayList(equipmentList);
    	ObservableList<BorrowingRecord> observableList3 = FXCollections.observableArrayList(borrowingRecordList);

    	people_table.setItems(observableList1);
        inventory_table.setItems(observableList2);
        lend_table.setItems(observableList3);
    }
}
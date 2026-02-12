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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.input.MouseEvent;

public class inventoryController {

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
    private TextField item_number_in;
    @FXML
    private TextField item_name_in;
    @FXML
    private TextField quantity_in;
    @FXML
    private TableView<Equipment> inventory_table;
    @FXML
    private TableColumn<Equipment, String> item_number_col;
    @FXML
    private TableColumn<Equipment, String> item_name_col;
    @FXML
    private TableColumn<Equipment, String> item_quantity_col;
    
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
    private final Image inventoryCurrentHoverPressed = new Image("inventorycurrenthoverpressed.png");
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
    	List<Equipment> equipmentList = databaseManager.getAllEquipment();
    	
    	ObservableList<Equipment> observableList = FXCollections.observableArrayList(equipmentList);

    	item_number_col.setCellValueFactory(new PropertyValueFactory<>("id"));
    	item_name_col.setCellValueFactory(new PropertyValueFactory<>("itemName"));
    	item_quantity_col.setCellValueFactory(new PropertyValueFactory<>("itemQuantity"));

        inventory_table.setItems(observableList);
        inventory_table.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                populateFields(newValue);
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
    
    public void inventorymousePressed() {
    	inventoryButton.setImage(inventoryCurrentHoverPressed); // Set the pressed image on the existing ImageView

    }
    
    public void inventorymouseEntered() {
    	inventoryButton.setImage(inventoryCurrentHover); // Change to hover image

    }

    public void inventorymouseExited() {
    	inventoryButton.setImage(inventoryCurrent); // Change back to the default image

    }
    
    public void inventorymouseReleased() {
    	peopleButton.setImage(inventoryCurrentHoverPressed); // Set the original image back on the existing ImageView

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
        Equipment selectedEquipment = inventory_table.getSelectionModel().getSelectedItem();
        if (selectedEquipment != null) {
            // Populate text fields with the selected person's data
        	item_number_in.setText(selectedEquipment.getId());
        	item_name_in.setText(selectedEquipment.getItemName());
        	quantity_in.setText(selectedEquipment.getItemQuantity());
        }
    }
    
    public void addEquipment() {
        try {
            String idNumber = item_number_in.getText();
            String itemName = item_name_in.getText();
            String quantity = quantity_in.getText();

            if (idNumber.isEmpty() || itemName.isEmpty() || quantity.isEmpty()) {
                System.out.println("Please fill in all fields.");
                return;
            }

            databaseManager.insertEquipmentData(idNumber, itemName, quantity);
            System.out.println("Equipment added successfully!");
            
            refreshTable();

            item_number_in.clear();
            item_name_in.clear();
            quantity_in.clear();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public void updateEquipment() {
        try {
        	String idNumber = item_number_in.getText();
            String itemName = item_name_in.getText();
            String quantity = quantity_in.getText();

            if (idNumber.isEmpty() || itemName.isEmpty() || quantity.isEmpty()) {
                System.out.println("Please fill in all fields.");
                return;
            }

            databaseManager.updateEquipmentData(idNumber, itemName, quantity);
            System.out.println("Equipment updated successfully!");

            refreshTable();

            item_number_in.clear();
            item_name_in.clear();
            quantity_in.clear();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public void deleteEquipment() {
        Equipment selectedEquipment = inventory_table.getSelectionModel().getSelectedItem();

        if (selectedEquipment == null) {
            System.out.println("No equipment selected. Please select a equipment to delete.");
            return;
        }

        try {
            String id = selectedEquipment.getId();
            System.out.println("Deleting equipment with ID: " + id);

            databaseManager.deleteEquipmentData(id);

            refreshTable();

            item_number_in.clear();
            item_name_in.clear();
            quantity_in.clear();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void populateFields(Equipment equipment) {
    	item_number_in.setText(equipment.getId());
    	item_name_in.setText(equipment.getItemName());
    	quantity_in.setText(equipment.getItemQuantity());
    }
    
    private void refreshTable() {
    	List<Equipment> equipmentList = databaseManager.getAllEquipment();
    	ObservableList<Equipment> observableList = FXCollections.observableArrayList(equipmentList);

        inventory_table.setItems(observableList);
    }
}

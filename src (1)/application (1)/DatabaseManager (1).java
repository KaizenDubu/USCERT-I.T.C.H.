package application;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
	private String jdbcUrl;
    private String jdbcUsername;
    private String jdbcPassword;

    /**
     * Constructs a new DatabaseManager with the specified JDBC URL, username, and password.
     * @param jdbcUrl - The JDBC URL of the database.
     * @param jdbcUsername - The username for connecting to the database.
     * @param jdbcPassword - The password for connecting to the database.
     */
    public DatabaseManager(String jdbcUrl, String jdbcUsername, String jdbcPassword) {
        this.jdbcUrl = jdbcUrl;
        this.jdbcUsername = jdbcUsername;
        this.jdbcPassword = jdbcPassword;
    }
    
    /**
     * Authenticates a user by comparing the provided password with the stored password.
     * @param username - The username of the user.
     * @param password - The password to be authenticated.
     * @returns True if authentication is successful; otherwise, false.
     * @throws SQLException if a database access error occurs.
     */
    public boolean authenticateUser(String username, String password) throws SQLException {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            PreparedStatement statement = dbConnection.prepareStatement("SELECT password FROM admin WHERE username = ?");
            
            statement.setString(1, username);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                String storedPassword = resultSet.getString("password");
                
                return storedPassword.equals(password);
            }
        }
        return false;
    }
    
    /**
     * Inserts person data into the database.
     * @param id - The school ID of the person.
     * @param lastName - The last name of the person.
     * @param firstName - The first name of the person.
     * @param phoneNumber - The phone number of the person.
     * @param program - The program of the person.
     * @param school - The school of the person.
     */
    public void insertPersonData(String id, String lastName, String firstName, String phoneNumber, String program, String school) {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "INSERT INTO person (id, last_name, first_name, phone_number, program, school) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);
            
            preparedStatement.setString(1, id);
            preparedStatement.setString(2, lastName);
            preparedStatement.setString(3, firstName);
            preparedStatement.setString(4, phoneNumber);
            preparedStatement.setString(5, program);
            preparedStatement.setString(6, school);
            
            int rowsInserted = preparedStatement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Person added successfully!");
            } else {
                throw new SQLException("Failed to insert person into the database.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Updates person data in the database.
     * 
     * @param id - The school ID of the person to update (used as a reference).
     * @param lastName - The new last name of the person.
     * @param firstName - The new first name of the person.
     * @param phoneNumber - The new phone number of the person.
     * @param program - The new program of the person.
     * @param school - The new school of the person.
     */
    public void updatePersonData(String id, String lastName, String firstName, String phoneNumber, String program, String school) {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "UPDATE person SET last_name = ?, first_name = ?, phone_number = ?, program = ?, school = ? WHERE id = ?";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);

            preparedStatement.setString(1, lastName);
            preparedStatement.setString(2, firstName);
            preparedStatement.setString(3, phoneNumber);
            preparedStatement.setString(4, program);
            preparedStatement.setString(5, school);
            preparedStatement.setString(6, id);

            int rowsUpdated = preparedStatement.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Person updated successfully!");
            } else {
                throw new SQLException("Failed to update person. Ensure the ID exists in the database.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Deletes a person from the database by their ID.
     * @param id - The ID of the person to delete.
     */
    public void deletePersonData(String id) {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "DELETE FROM person WHERE id = ?";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);

            preparedStatement.setString(1, id);

            int rowsDeleted = preparedStatement.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Person deleted successfully!");
            } else {
                throw new SQLException("Failed to delete person. No rows affected.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Retrieves a person from the database based on their ID.
     * 
     * @param personId The ID of the person to retrieve.
     * @return A Person object representing the person with the specified ID.
     */
    public Person getPersonById(String personId) {
        Person person = null;

        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "SELECT * FROM person WHERE id = ?";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);
            
            preparedStatement.setString(1, personId);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                person = new Person(
                    resultSet.getString("id"),
                    resultSet.getString("last_name"),
                    resultSet.getString("first_name"),
                    resultSet.getString("phone_number"),
                    resultSet.getString("program"),
                    resultSet.getString("school")
                );
            } else {
                System.out.println("No person found with ID: " + personId);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching person: " + e.getMessage());
        }

        return person;
    }
    
    /**
     * Retrieves a list of all student from the database.
     * @returns A list of User objects representing all users in the database.
     * @throws if an error occurs during database access.
     */
    public List<Person> getAllStudent() {
        List<Person> persons = new ArrayList<>();

        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            Statement statement = dbConnection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM person");

            while (resultSet.next()) {
                String id = resultSet.getString("id");
                String lastName = resultSet.getString("last_name");
                String firstName = resultSet.getString("first_name");
                String phoneNumber = resultSet.getString("phone_number");
                String program = resultSet.getString("program");
                String school = resultSet.getString("school");
                
                persons.add(new Person(id, lastName, firstName, phoneNumber, program, school));
            }
            resultSet.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return persons;
    }
    
    /**
     * Inserts equipment data into the database.
     * @param id - The unique ID of the equipment.
     * @param name - The name of the equipment.
     * @param quantity - The quantity of the equipment.
     */
    public void insertEquipmentData(String id, String name, String quantity) {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "INSERT INTO equipment (id, name, quantity) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);
            
            preparedStatement.setString(1, id);
            preparedStatement.setString(2, name);
            preparedStatement.setString(3, quantity);
            
            int rowsInserted = preparedStatement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Equipment added successfully!");
            } else {
                throw new SQLException("Failed to insert equipment into the database.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Updates equipment data in the database.
     * 
     * @param id - The unique ID of the equipment to update (used as a reference).
     * @param name - The new name of the equipment.
     * @param quantity - The new quantity of the equipment.
     */
    public void updateEquipmentData(String id, String name, String quantity) {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "UPDATE equipment SET name = ?, quantity = ? WHERE id = ?";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);

            preparedStatement.setString(1, name);
            preparedStatement.setString(2, quantity);
            preparedStatement.setString(3, id);

            int rowsUpdated = preparedStatement.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Equipment updated successfully!");
            } else {
                throw new SQLException("Failed to update equipment. Ensure the ID exists in the database.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Deletes equipment from the database by its ID.
     * 
     * @param id - The ID of the equipment to delete.
     */
    public void deleteEquipmentData(String id) {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "DELETE FROM equipment WHERE id = ?";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);

            preparedStatement.setString(1, id);

            int rowsDeleted = preparedStatement.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Equipment deleted successfully!");
            } else {
                throw new SQLException("Failed to delete equipment. No rows affected.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Retrieves a list of all borrowing records of a certain person from the database.
     * 
     * @return A list of BorrowingRecord objects representing the borrowing records.
     */
    public Equipment getEquipmentById(String equipmentId) {
    	Equipment equipment = null;

        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "SELECT * FROM equipment WHERE id = ?";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);
            
            preparedStatement.setString(1, equipmentId);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                equipment = new Equipment(
                    resultSet.getString("id"),
                    resultSet.getString("name"),
                    resultSet.getString("quantity")
                );
            } else {
                System.out.println("No equipment found with ID: " + equipmentId);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching equipment: " + e.getMessage());
        }

        return equipment;
    }
    
    /**
     * Retrieves a list of all equipment from the database.
     * 
     * @return A list of Equipment objects representing all equipment in the database.
     * @throws RuntimeException if an error occurs during database access.
     */
    public List<Equipment> getAllEquipment() {
        List<Equipment> equipmentList = new ArrayList<>();

        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            Statement statement = dbConnection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM equipment");

            while (resultSet.next()) {
                String id = resultSet.getString("id");
                String itemName = resultSet.getString("name");
                String itemQuantity = resultSet.getString("quantity");

                equipmentList.add(new Equipment(id, itemName, itemQuantity));
            }
            resultSet.close();
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching equipment data: " + e.getMessage(), e);
        }
        return equipmentList;
    }
    
    /**
     * Inserts a borrowing record into the database.
     * 
     * @param equipmentId - The ID of the borrowed equipment.
     * @param personId - The ID of the person borrowing the equipment.
     * @param dateBorrowed - The date the equipment was borrowed.
     */
    public void insertBorrowingRecord(String equipmentId, String personId, LocalDate dateBorrowed, String itemBorrowedName, String itemBorrowedQuantity) {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "INSERT INTO borrowing_record (equipment_id, person_id, date_borrowed, item_name, item_quantity) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);

            preparedStatement.setString(1, equipmentId);
            preparedStatement.setString(2, personId);
            preparedStatement.setDate(3, java.sql.Date.valueOf(dateBorrowed));
            preparedStatement.setString(4, itemBorrowedName);
            preparedStatement.setString(5, itemBorrowedQuantity);

            int rowsInserted = preparedStatement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Borrowing record added successfully!");
            } else {
                throw new SQLException("Failed to insert borrowing record into the database.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Retrieves the quantity of a borrowed item for a specific person.
     * 
     * @param equipmentId - The ID of the borrowed equipment.
     * @param personId - The ID of the person who borrowed the equipment.
     * @return the quantity of the borrowed item.
     */
    public String getBorrowedQuantity(String equipmentId, String personId) {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "SELECT item_quantity FROM borrowing_record WHERE equipment_id = ? AND person_id = ?";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);
            
            preparedStatement.setString(1, equipmentId);
            preparedStatement.setString(2, personId);
            
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getString("item_quantity");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return "0";  // Return 0 if no record is found
    }
    
    /**
     * Updates the borrowing record with a new quantity.
     * 
     * @param equipmentId - The ID of the borrowed equipment.
     * @param personId - The ID of the person borrowing the equipment.
     * @param newQuantity - The new quantity to update the record with.
     */
    public void updateBorrowingRecord(String equipmentId, String personId, String newQuantity) {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "UPDATE borrowing_record SET item_quantity = ? WHERE equipment_id = ? AND person_id = ?";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);
            
            preparedStatement.setString(1, newQuantity);
            preparedStatement.setString(2, equipmentId);
            preparedStatement.setString(3, personId);
            
            int rowsUpdated = preparedStatement.executeUpdate();
            
            if (rowsUpdated > 0) {
                System.out.println("Borrowing record updated successfully!");
            } else {
                throw new SQLException("Failed to update borrowing record.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Deletes a borrowing record from the database by their ID.
     * @param id - The ID of the borrowing record to delete.
     */
    public void deleteBorrowingRecord(String equipmentId, String personId) {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "DELETE FROM borrowing_record WHERE equipment_id = ? AND person_id = ?";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);

            preparedStatement.setString(1, equipmentId);
            preparedStatement.setString(2, personId);

            int rowsDeleted = preparedStatement.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Borrowing Record deleted successfully!");
            } else {
                throw new SQLException("Failed to delete borrowing record. No rows affected.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Checks if a borrowing record exists for the specified equipment and person.
     * 
     * @param equipmentId - The ID of the borrowed equipment.
     * @param personId - The ID of the person borrowing the equipment.
     * @return true if the record exists, false otherwise.
     */
    public boolean doesBorrowingRecordExist(String equipmentId, String personId) {
        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "SELECT COUNT(*) FROM borrowing_record WHERE equipment_id = ? AND person_id = ?";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);
            
            preparedStatement.setString(1, equipmentId);
            preparedStatement.setString(2, personId);
            
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt(1) > 0;  // Returns true if a record exists
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Retrieves a list of all borrowing records of a certain person from the database.
     * 
     * @return A list of BorrowingRecord objects representing the borrowing records.
     */
    public List<BorrowingRecord> getAllBorrowingRecordsByPerson(String personId) {
        List<BorrowingRecord> borrowingRecords = new ArrayList<>();

        try (Connection dbConnection = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)) {
            String query = "SELECT * FROM borrowing_record WHERE person_id = ?";
            PreparedStatement preparedStatement = dbConnection.prepareStatement(query);
            
            preparedStatement.setString(1, personId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String id = resultSet.getString("id");
                String equipmentId = resultSet.getString("equipment_id");
                LocalDate dateBorrowed = resultSet.getDate("date_borrowed").toLocalDate();
                LocalDate dateReturned = resultSet.getDate("date_returned") != null 
                    ? resultSet.getDate("date_returned").toLocalDate() 
                    : null;
                String itemQuantity = resultSet.getString("item_quantity");
                
                Person borrower = getPersonById(personId);
                Equipment equipment = getEquipmentById(equipmentId);

                BorrowingRecord record = new BorrowingRecord(id, borrower, equipment, dateBorrowed, dateReturned, itemQuantity);
                borrowingRecords.add(record);
            }
        } catch (Exception e) {
            System.out.println("Error fetching borrowing records: " + e.getMessage());
        }

        return borrowingRecords;
    }
}
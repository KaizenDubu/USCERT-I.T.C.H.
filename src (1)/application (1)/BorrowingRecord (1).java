package application;

import java.time.LocalDate;

public class BorrowingRecord {
	private String id;
	private Person borrower;
    private Equipment equipment;
    private LocalDate dateBorrowed;
    private LocalDate dateReturned;
    private String itemBorrowedName;
    private String itemBorrowedQuantity;

    public BorrowingRecord(String id, Person borrower, Equipment equipment, LocalDate dateBorrowed, LocalDate dateReturned, String itemBorrowedQuantity) {
        this.id = id;
        this.borrower = borrower;
        this.equipment = equipment;
        this.dateBorrowed = dateBorrowed;
        this.dateReturned = dateReturned;
        this.itemBorrowedName = equipment.getItemName();
        this.itemBorrowedQuantity = itemBorrowedQuantity;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public Person getBorrower() { return borrower; }
    public void setBorrower(Person borrower) { this.borrower = borrower; }

    public Equipment getEquipment() { return equipment; }
    public void setEquipment(Equipment equipment) { this.equipment = equipment; }
    
    public LocalDate getDateBorrowed() { return dateBorrowed; }
    public void setDateBorrowed(LocalDate dateBorrowed) { this.dateBorrowed = dateBorrowed; }
    
    public LocalDate getDateReturned() { return dateReturned; }
    public void setDateReturned(LocalDate dateReturned) { this.dateReturned = dateReturned; }
    
    public String getItemBorrowedName() { return itemBorrowedName; }
    public void setItemBorrowedName(String itemBorrowedName) { this.itemBorrowedName = equipment.getItemName(); }
    
    public String getItemBorrowedQuantity() { return itemBorrowedQuantity; }
    public void setItemBorrowedQuantity(String itemBorrowedQuantity) { this.itemBorrowedQuantity = itemBorrowedQuantity; }
}
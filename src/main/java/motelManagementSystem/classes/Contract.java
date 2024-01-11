package motelManagementSystem.classes;

public class Contract {
    private int contractID;
    private int roomID;
    private String rentalDate;
    private String rentalTime;
    private String expiryDate;
    private int deposit;
    private String status;

    private String clientName;
    public Contract() {
    }

    public Contract(int contractID, int roomID, String rentalDate, String rentalTime, String expiryDate, int deposit, String status) {
        this.contractID = contractID;
        this.roomID = roomID;
        this.rentalDate = rentalDate;
        this.rentalTime = rentalTime;
        this.expiryDate = expiryDate;
        this.deposit = deposit;
        this.status = status;
    }

    public int getContractID() {
        return contractID;
    }

    public void setContractID(int contractID) {
        this.contractID = contractID;
    }

    public int getRoomID() {
        return roomID;
    }

    public void setRoomID(int roomID) {
        this.roomID = roomID;
    }

    public String getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(String rentalDate) {
        this.rentalDate = rentalDate;
    }

    public String getRentalTime() {
        return rentalTime;
    }

    public void setRentalTime(String rentalTime) {
        this.rentalTime = rentalTime;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public int getDeposit() {
        return deposit;
    }

    public void setDeposit(int deposit) {
        this.deposit = deposit;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }
    public void addContract() {

    }

    public void updateContract() {

    }
}

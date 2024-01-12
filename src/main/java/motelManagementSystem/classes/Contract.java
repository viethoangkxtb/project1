package motelManagementSystem.classes;

import motelManagementSystem.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Contract {
    private int contractID;
    private int clientID;
    private String clientName;
    private int roomID;
    private String rentalDate;
    private String rentalTime;
    private String expiryDate;
    private int deposit;

    public Contract() {
    }

    public Contract(int contractID, int clientID, String clientName, int roomID, String rentalDate, String rentalTime, String expiryDate, int deposit) {
        this.contractID = contractID;
        this.clientID = clientID;
        this.clientName = clientName;
        this.rentalDate = rentalDate;
        this.rentalTime = rentalTime;
        this.expiryDate = expiryDate;
        this.deposit = deposit;
        this.roomID = roomID;
    }

    public int getRoomID() {
        return roomID;
    }

    public void setRoomID(int roomID) {
        this.roomID = roomID;
    }

    public int getContractID() {
        return contractID;
    }

    public void setContractID(int contractID) {
        this.contractID = contractID;
    }

    public int getClientID() {
        return clientID;
    }

    public void setClientID(int clientID) {
        this.clientID = clientID;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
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
    public void addContract() throws SQLException{
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String insertQuery = "INSERT INTO Contract(ClientID, RentalDate, RentalTime, ExpiryDate, Deposit) VALUES " +
                "('" + clientID + "', N'" + rentalDate + "', N'" + rentalTime + "', N'" + expiryDate + "', '" + deposit  + "')";

        try {
            Statement statement = connectDB.createStatement();
            statement.executeUpdate(insertQuery);

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    public void updateContract() {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String updateQuery = "UPDATE Contract \n" +
                "SET ClientID = '" + clientID + "', \n" +
                "    RentalDate = '" + rentalDate + "', \n" +
                "    RentalTime = '" + rentalTime + "', \n" +
                "    ExpiryDate = '" + expiryDate + "', \n" +
                "    Deposit = '" + deposit + "' \n" +
                "WHERE ID = " + contractID + ";";

        try {
            Statement statement = connectDB.createStatement();
            statement.executeUpdate(updateQuery);

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }

    }
}

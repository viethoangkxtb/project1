package motelManagementSystem.classes;

import motelManagementSystem.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Client {
    private int clientID;
    private String name;
    private int roomID;
    private String CCCD;
    private String phone;
    private String address;

    public Client() {
    }

    public Client(int clientID, String name, String CCCD, String phone, String address) {
        this.clientID = clientID;
        this.name = name;
        this.CCCD = CCCD;
        this.phone = phone;
        this.address = address;
    }

    public Client(int clientID, String name, int roomID, String CCCD, String phone, String address) {
        this.clientID = clientID;
        this.name = name;
        this.roomID = roomID;
        this.CCCD = CCCD;
        this.phone = phone;
        this.address = address;
    }

    public Client(String name, String CCCD, String phone, String address) {
        this.name = name;
        this.CCCD = CCCD;
        this.phone = phone;
        this.address = address;
    }

    public int getClientID() {
        return clientID;
    }

    public void setClientID(int clientID) {
        this.clientID = clientID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRoomID() {
        return roomID;
    }

    public void setRoomID(int roomID) {
        this.roomID = roomID;
    }

    public String getCCCD() {
        return CCCD;
    }

    public void setCCCD(String CCCD) {
        this.CCCD = CCCD;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }



    public void addClient() {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String insertQuery = "INSERT INTO Client(Name, RoomID, CCCD, Phone, Address) VALUES " +
                "(N'" + name + "', " + roomID + ", '" + CCCD + "', N'" + phone + "', '" + address + "')";

        try {
            Statement statement = connectDB.createStatement();
            statement.executeUpdate(insertQuery);

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    public void deleteClient() {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String deleteQuery = "DELETE FROM Client WHERE ClientID = '" + clientID + "'";

        try {
            Statement statement = connectDB.createStatement();
            statement.executeUpdate(deleteQuery);

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    public void updateClient() {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String updateQuery = "UPDATE Client SET Name = N'" + name + "', RoomID = " + roomID + ", CCCD = '" + CCCD + "', " +
                "Address = N'" + address + "', Phone = '" + phone + "' WHERE ClientID = " + clientID;

        try {
            Statement statement = connectDB.createStatement();
            statement.executeUpdate(updateQuery);


        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }
}

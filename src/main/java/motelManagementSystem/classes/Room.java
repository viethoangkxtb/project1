package motelManagementSystem.classes;

import motelManagementSystem.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Room {
    private int id;
    private String size;
    private String status;
    private int money;
    private int electric;
    private int water;
    private int extra;
    private String description;

    public Room() {
    }

    public Room(int id, String size, String status, int money, int electric, int water, int extra, String description) {
        this.id = id;
        this.size = size;
        this.status = status;
        this.money = money;
        this.electric = electric;
        this.water = water;
        this.extra = extra;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public int getElectric() {
        return electric;
    }

    public void setElectric(int electric) {
        this.electric = electric;
    }

    public int getWater() {
        return water;
    }

    public void setWater(int water) {
        this.water = water;
    }

    public int getExtra() {
        return extra;
    }

    public void setExtra(int extra) {
        this.extra = extra;
    }

    public void addRoom() throws SQLException {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String insertQuery = "INSERT INTO Room(ID, Size, Status, Money, Electric, Water, Extra, Description) VALUES " +
                "(" + id + ", '" + size + "', '" + status + "', " + money + ", " + electric + ", " + water + ", " + extra + ", N'" + description + "')";

        try {
            Statement statement = connectDB.createStatement();
            statement.executeUpdate(insertQuery);

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    public void deleteRoom() throws SQLException {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String deleteQuery = "DELETE FROM Room WHERE ID = '" + id + "'";

        try {
            Statement statement = connectDB.createStatement();
            statement.executeUpdate(deleteQuery);

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    public void updateRoom() {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String updateQuery = "UPDATE Room \n" +
                "SET Size = '" + size + "', \n" +
                "    Status = '" + status + "', \n" +
                "    Money = " + money + ", \n" +
                "    Electric = " + electric + ", \n" +
                "    Water = " + water + ", \n" +
                "    Extra = " + extra + ", \n" +
                "    Description = '" + description + "'\n" +
                "WHERE ID = " + id + ";";

        try {
            Statement statement = connectDB.createStatement();
            statement.executeUpdate(updateQuery);

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }
}

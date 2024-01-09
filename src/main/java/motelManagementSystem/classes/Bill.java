package motelManagementSystem.classes;

import motelManagementSystem.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Bill {
    private int billID;
    private int roomID;
    private String clientName;
    private int kwh;
    private int total;
    private int thang;
    private int nam;
    private String status;
    private String ngayThuTien;

    public Bill() {
    }

    public Bill(int billID, int roomID, int kwh, int thang, int nam, String status, String ngayThuTien) {
        this.billID = billID;
        this.roomID = roomID;
        this.kwh = kwh;
        this.thang = thang;
        this.nam = nam;
        this.status = status;
        this.ngayThuTien = ngayThuTien;
    }

    public int getBillID() {
        return billID;
    }

    public void setBillID(int billID) {
        this.billID = billID;
    }

    public int getRoomID() {
        return roomID;
    }

    public void setRoomID(int roomID) {
        this.roomID = roomID;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public int getKwh() {
        return kwh;
    }

    public void setKwh(int kwh) {
        this.kwh = kwh;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getThang() {
        return thang;
    }

    public void setThang(int thang) {
        this.thang = thang;
    }

    public int getNam() {
        return nam;
    }

    public void setNam(int nam) {
        this.nam = nam;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNgayThuTien() {
        return ngayThuTien;
    }

    public void setNgayThuTien(String ngayThuTien) {
        this.ngayThuTien = ngayThuTien;
    }
    public void addBill() throws SQLException {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String insertQuery = "INSERT INTO Bill(RoomID, Kwh, Total, Thang, Nam, Status, NgayThuTien) VALUES " +
                "('" + roomID + "', '" + kwh + "', " + total + ", " + thang + ", " + nam + ", N'" + status + "', N'" + ngayThuTien + "')";

        try {
            Statement statement = connectDB.createStatement();
            statement.executeUpdate(insertQuery);

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }
    public void updateBill() {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String updateQuery = "UPDATE Bill \n" +
                "SET RoomID = '" + roomID + "', \n" +
                "    Kwh = '" + kwh + "', \n" +
                "    Total = " + total + ", \n" +
                "    Thang = " + thang + ", \n" +
                "    Nam = " + nam + ", \n" +
                "    Status = '" + status + "', \n" +
                "    NgayThuTien = '" + ngayThuTien + "'\n" +
                "WHERE BillID = " + billID + ";";

        try {
            Statement statement = connectDB.createStatement();
            statement.executeUpdate(updateQuery);

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }
}
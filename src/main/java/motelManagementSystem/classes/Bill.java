package motelManagementSystem.classes;

import motelManagementSystem.DatabaseConnection;

import java.sql.*;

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

    // Test
    // Test 2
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
    public String getBill() {
        String text = "null";
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String updateQuery = "SELECT r.* FROM Bill b, Room r WHERE b.RoomID = r.ID AND b.RoomID = " + roomID;
        try (PreparedStatement preparedStatement = connectDB.prepareStatement(updateQuery)) {
            ResultSet resultSet = preparedStatement.executeQuery();

            // Xử lý kết quả
            while (resultSet.next()) {
                String money = null, electric = null, water = null, extra = null;

                money = String.valueOf(resultSet.getInt("Money"));
                electric = String.valueOf(resultSet.getInt("Electric"));
                water = String.valueOf(resultSet.getInt("Water"));
                extra = String.valueOf(resultSet.getInt("Extra"));

                text = "Bill ID: " + String.valueOf(billID) + "\n"
                        + "Room ID: " + String.valueOf(roomID) + "\n"
                        + "Tiền thuê phòng: " + money + "\n"
                        + "Tiền điện (1kWh): " + electric + "\n"
                        + "Số điện đã dùng: " + String.valueOf(kwh) + "\n"
                        + "Tiền nước: " + water + "\n"
                        + "Tiền phụ phí: " + extra + "\n"
                        + "Tổng tiền: " + String.valueOf(total) + "\n"
                        + "Tháng: " + String.valueOf(thang) + "  "
                        + "Năm: " + String.valueOf(nam) + "\n"
                        + "Ngày thu tiền: " + String.valueOf(ngayThuTien) + "\n"
                        + "-----------------------------------";;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println(text);

        return text;
    }
}
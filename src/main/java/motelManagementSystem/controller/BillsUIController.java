package motelManagementSystem.controller;

import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.effect.BoxBlur;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.util.Callback;
import motelManagementSystem.App;
import motelManagementSystem.DatabaseConnection;
import motelManagementSystem.classes.Bill;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;


public class BillsUIController implements Initializable {
    @FXML
    public void switchToHome() throws IOException {
        App.setRoot("homeUI");
    }
    @FXML
    public void switchToContract() throws IOException {
        App.setRoot("contractUI");
    }
    @FXML
    public void switchToRooms() throws IOException {
        App.setRoot("roomsUI");
    }
    @FXML
    public void switchToClients() throws IOException {
        App.setRoot("clientsUI");
    }
    @FXML
    public void switchToBills() throws IOException {
        App.setRoot("billsUI");
    }
    @FXML
    private Button switchTableButton;
    @FXML
    private AnchorPane mainWindow;
    @FXML
    private AnchorPane editWindow;
    @FXML
    private AnchorPane addWindow;
    @FXML
    private TableView<Bill> allTable;
    @FXML
    private TableColumn<Bill, Integer> billIDColumn;
    @FXML
    private TableColumn<Bill, String> nameColumn;
    @FXML
    private TableColumn<Bill, Integer> roomIDColumn;
    @FXML
    private TableColumn<Bill, Integer> totalColumn;
    @FXML
    private TableColumn<Bill, String> statusColumn;
    @FXML
    private TableColumn<Bill, Void> editColumn;
    @FXML
    private TableView<Bill> unPaidTable;
    @FXML
    private TableColumn<Bill, Integer> billIDUnPaidColumn;
    @FXML
    private TableColumn<Bill, String> tenUnPaidColumn;
    @FXML
    private TableColumn<Bill, Integer> roomIDUnPaidColumn;
    @FXML
    private TableColumn<Bill, Integer> totalUnPaidColumn;
    @FXML
    private TableColumn<Bill, String> statusUnPaidColumn;
    @FXML
    private TableColumn<Bill, Void> editUnPaidColumn;
    @FXML
    private TextField billIDAddTextField;
    @FXML
    private TextField nameAddTextField;
    @FXML
    private ComboBox<String> roomIDAddComboBox;
    @FXML
    private TextField moneyAddTextField;
    @FXML
    private TextField electricAddTextField;
    @FXML
    private TextField kwhAddTextField;
    @FXML
    private TextField waterAddTextField;
    @FXML
    private TextField extraAddTextField;
    @FXML
    private TextField totalAddTextField;
    @FXML
    private TextField thangAddTextField;
    @FXML
    private TextField namAddTextField;
    @FXML
    private ComboBox<String> statusAddComboBox;
    @FXML
    private TextField ngayThuTienAddTextField;
    ObservableList<String> list = FXCollections.observableArrayList("UnPaid", "Paid");

    @FXML
    private TextField billIDEditTextField;
    @FXML
    private TextField nameEditTextField;
    @FXML
    private ComboBox<String> roomIDEditComboBox;
    @FXML
    private TextField moneyEditTextField;
    @FXML
    private TextField electricEditTextField;
    @FXML
    private TextField kwhEditTextField;
    @FXML
    private TextField waterEditTextField;
    @FXML
    private TextField extraEditTextField;
    @FXML
    private TextField totalEditTextField;
    @FXML
    private TextField thangEditTextField;
    @FXML
    private TextField namEditTextField;
    @FXML
    private ComboBox<String> statusEditComboBox;
    @FXML
    private TextField ngayThuTienEditTextField;

    @FXML
    private AnchorPane thongKeWindow;
    @FXML
    private TextField allBill;
    @FXML
    private TextField paidBill;
    @FXML
    private TextField unPaidBill;
    @FXML
    private TextField paidMoney;
    @FXML
    private TextField unPaidMoney;
    @FXML
    private VBox vBox;

    private int tatCaMoney;
    private int chuaTraMoney;

    private ObservableList<Bill> allBillList;
    private ObservableList<Bill> unPaidBillList;
    private ObservableList<String> roomList;
    private Bill bill;

    @FXML
    private Button saveButton;

    private static final String FILE_PATH = "bill.txt";


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        allBillList = FXCollections.observableArrayList();
        unPaidBillList = FXCollections.observableArrayList();
        roomList = FXCollections.observableArrayList();

        FXCollections.sort(unPaidBillList, (bill1, bill2) -> Integer.compare(bill1.getBillID(), bill2.getBillID()));
        FXCollections.sort(allBillList, (bill1, bill2) -> Integer.compare(bill1.getBillID(), bill2.getBillID()));


        statusAddComboBox.setItems(list);
        statusEditComboBox.setItems(list);
        try {
            getDataList();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        for (int i = 0; i < allBillList.size(); i++) {
            if (allBillList.get(i).getStatus().equals("UnPaid")) {
                chuaTraMoney = chuaTraMoney + allBillList.get(i).getTotal();
            }
            tatCaMoney = tatCaMoney + allBillList.get(i).getTotal();
        }

        billIDColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("billID"));
        roomIDColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("roomID"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<Bill, String>("clientName"));
        totalColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("total"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<Bill, String>("status"));
        allTable.setItems(allBillList);

        billIDUnPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("billID"));
        roomIDUnPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("roomID"));
        tenUnPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, String>("clientName"));
        totalUnPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("total"));
        statusUnPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, String>("status"));
        unPaidTable.setItems(unPaidBillList);

        roomIDAddComboBox.setItems(roomList);
        roomIDEditComboBox.setItems(roomList);
        //
        // Khóa chỉnh sửa
        billIDAddTextField.setEditable(false);
        nameAddTextField.setEditable(false);
        moneyEditTextField.setEditable(false);
        electricEditTextField.setEditable(false);
        waterEditTextField.setEditable(false);
        extraEditTextField.setEditable(false);
        totalAddTextField.setEditable(false);

        billIDEditTextField.setEditable(false);
        nameEditTextField.setEditable(false);
        moneyEditTextField.setEditable(false);
        electricEditTextField.setEditable(false);
        waterEditTextField.setEditable(false);
        extraEditTextField.setEditable(false);
        totalEditTextField.setEditable(false);

        addButtonToTable(editColumn);
        addButtonToTable(editUnPaidColumn);
        setupAutoCalculationAdd();
        setupAutoCalculationEdit();
    }

    private void setupAutoCalculationAdd() {
        ChangeListener<String> calculateTotalListener = (observable, oldValue, newValue) -> calculateAddTotal();

        moneyAddTextField.textProperty().addListener(calculateTotalListener);
        electricAddTextField.textProperty().addListener(calculateTotalListener);
        kwhAddTextField.textProperty().addListener(calculateTotalListener);
        waterAddTextField.textProperty().addListener(calculateTotalListener);
        extraAddTextField.textProperty().addListener(calculateTotalListener);
    }

    private void calculateAddTotal() {
        try {
            int money = Integer.parseInt(moneyAddTextField.getText());
            int electric = Integer.parseInt(electricAddTextField.getText());
            int kwh = Integer.parseInt(kwhAddTextField.getText());
            int water = Integer.parseInt(waterAddTextField.getText());
            int extra = Integer.parseInt(extraAddTextField.getText());

            int total = money + electric * kwh + water + extra;
            totalAddTextField.setText(String.valueOf(total));

        } catch (NumberFormatException e) {
            totalAddTextField.clear();
        }
    }

    private void setupAutoCalculationEdit() {
        ChangeListener<String> calculateTotalListener = (observable, oldValue, newValue) -> calculateEditTotal();

        moneyEditTextField.textProperty().addListener(calculateTotalListener);
        electricEditTextField.textProperty().addListener(calculateTotalListener);
        kwhEditTextField.textProperty().addListener(calculateTotalListener);
        waterEditTextField.textProperty().addListener(calculateTotalListener);
        extraEditTextField.textProperty().addListener(calculateTotalListener);
    }

    private void calculateEditTotal() {
        try {

            int money = Integer.parseInt(moneyEditTextField.getText());
            int electric = Integer.parseInt(electricEditTextField.getText());
            int kwh = Integer.parseInt(kwhEditTextField.getText());
            int water = Integer.parseInt(waterEditTextField.getText());
            int extra = Integer.parseInt(extraEditTextField.getText());

            int total = money + electric * kwh + water + extra;
            totalEditTextField.setText(String.valueOf(total));

        } catch (NumberFormatException e) {
            totalEditTextField.clear();
        }
    }

    // Lấy dữ liệu từ database
    private void getDataList() throws SQLException {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectAllData = "SELECT b.*, c.Name FROM Bill b, Room r, Client c " +
                "WHERE b.RoomID = r.ID AND r.ID = c.RoomID";

        PreparedStatement statement = connectDB.prepareStatement(selectAllData);
        ResultSet rs = statement.executeQuery();

        while (rs.next()) {
            Bill newBill = new Bill();
            newBill.setBillID(rs.getInt("BillID"));
            newBill.setRoomID(rs.getInt("RoomID"));
            newBill.setClientName(rs.getNString("Name"));
            newBill.setKwh(rs.getInt("Kwh"));
            newBill.setTotal(rs.getInt("Total"));
            newBill.setThang(rs.getInt("Thang"));
            newBill.setNam(rs.getInt("Nam"));
            newBill.setStatus(rs.getString("Status"));
            newBill.setNgayThuTien(rs.getString("NgayThuTien"));
            allBillList.add(newBill);
            if (newBill.getStatus().equals("UnPaid"))
                unPaidBillList.add(newBill);
        }

        selectAllData = "SELECT ID FROM Room WHERE Status = 'Used'";
        statement = connectDB.prepareStatement(selectAllData);
        rs = statement.executeQuery();

        while (rs.next()) {
            String roomID = String.valueOf(rs.getInt("ID"));
            roomList.add(roomID);
        }
    }

    public void addComboBoxChange(ActionEvent event) {
        int roomID = Integer.parseInt(roomIDAddComboBox.getValue());

        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectQuery = "SELECT c.Name, Money, Electric, Water, Extra FROM Client c, Room r WHERE r.ID = c.RoomID AND r.ID = " + roomID;

        try {
            PreparedStatement statement = connectDB.prepareStatement(selectQuery);
            ResultSet rs = statement.executeQuery();
            rs.next();

            nameAddTextField.setText(rs.getNString("Name"));
            moneyAddTextField.setText(String.valueOf(rs.getInt("Money")));
            electricAddTextField.setText(String.valueOf(rs.getInt("Electric")));
            waterAddTextField.setText(String.valueOf(rs.getInt("Water")));
            extraAddTextField.setText(String.valueOf(rs.getInt("Extra")));

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    public void editComboBoxChange(ActionEvent event) {
        int roomID = Integer.parseInt(roomIDEditComboBox.getValue());

        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectQuery = "SELECT c.Name, Money, Electric, Water, Extra FROM Client c, Room r WHERE r.ID = c.RoomID AND r.ID = " + roomID;

        try {
            PreparedStatement statement = connectDB.prepareStatement(selectQuery);
            ResultSet rs = statement.executeQuery();
            rs.next();

            nameEditTextField.setText(rs.getNString("Name"));
            moneyEditTextField.setText(String.valueOf(rs.getInt("Money")));
            electricEditTextField.setText(String.valueOf(rs.getInt("Electric")));
            waterEditTextField.setText(String.valueOf(rs.getInt("Water")));
            extraEditTextField.setText(String.valueOf(rs.getInt("Extra")));

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    private void addButtonToTable(TableColumn<Bill, Void> editColumn) {
        Callback<TableColumn<Bill, Void>, TableCell<Bill, Void>> cellFactory = new Callback<TableColumn<Bill, Void>, TableCell<Bill, Void>>() {
            @Override
            public TableCell<Bill, Void> call(final TableColumn<Bill, Void> billsVoidTableColumn) {
                final TableCell<Bill, Void> cell= new TableCell<Bill, Void>() {
                    final Button btn = new Button("Edit");
                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            //Chuyển sang giao diện giống add nhưng có sẵn thông tin của bills cần sửa
                            btn.setOnAction(e -> {
                                TableRow<Bill> row = getTableRow();
                                if (row != null) {
                                    bill = row.getItem();
                                    openEditWindow();
                                }
                            });
                            setGraphic(btn);
                            setAlignment(Pos.CENTER);
                        }
                    }
                };
                return cell;
            }
        };
        editColumn.setCellFactory(cellFactory);
    }
    //Mở của sổ để thêm bill
    @FXML
    public void openAddWindow() {
        mainWindow.setDisable(true);
        addWindow.setVisible(true);
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainWindow.setEffect(blur);
        billIDAddTextField.setText(null);
        nameAddTextField.setText(null);
        roomIDAddComboBox.setValue(null);
        moneyAddTextField.setText(null);
        electricAddTextField.setText(null);
        kwhAddTextField.setText(null);
        waterAddTextField.setText(null);
        extraAddTextField.setText(null);
        totalAddTextField.setText(null);
        thangAddTextField.setText(null);
        namAddTextField.setText(null);
        statusAddComboBox.setValue("UnPaid");
        ngayThuTienAddTextField.setText(null);
    }

    //Mở của sổ chỉnh sửa phòng
    @FXML
    private void openEditWindow() {
        mainWindow.setDisable(true);
        editWindow.setVisible(true);
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainWindow.setEffect(blur);
        billIDEditTextField.setText(String.valueOf(bill.getBillID()));
        nameEditTextField.setText(String.valueOf(bill.getClientName()));
        roomIDEditComboBox.setValue(String.valueOf(bill.getRoomID()));
        kwhEditTextField.setText(String.valueOf(bill.getKwh()));
        totalEditTextField.setText(String.valueOf(bill.getTotal()));
        thangEditTextField.setText(String.valueOf(bill.getThang()));
        namEditTextField.setText(String.valueOf(bill.getNam()));
        statusEditComboBox.setValue(String.valueOf(bill.getStatus()));
        ngayThuTienEditTextField.setText(bill.getNgayThuTien());
    }
    //Đóng Popup window
    @FXML
    public void closePopup() {
        addWindow.setVisible(false);
        editWindow.setVisible(false);
        mainWindow.setDisable(false);
        thongKeWindow.setVisible(false);
        mainWindow.setEffect(null);
    }

    //TODO Với các phần thêm, xóa, sửa thì phải cập nhật lên database
    public void addBill (ActionEvent event) throws SQLException {
        Bill newBill = new Bill();
        newBill.setRoomID(Integer.parseInt(roomIDAddComboBox.getValue()));
        newBill.setClientName(nameAddTextField.getText());
        newBill.setKwh(Integer.parseInt(kwhAddTextField.getText()));
        newBill.setTotal(Integer.parseInt(totalAddTextField.getText()));
        newBill.setThang(Integer.parseInt(thangAddTextField.getText()));
        newBill.setStatus(statusAddComboBox.getValue());
        newBill.setNam(Integer.parseInt(namAddTextField.getText()));
        newBill.setNgayThuTien(ngayThuTienAddTextField.getText());
        allBillList.add(newBill);

        if (statusAddComboBox.getValue().equals("UnPaid")) {
            unPaidBillList.add(newBill);
        }
        newBill.addBill();

        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectAllData = "SELECT BillID FROM Bill WHERE RoomID = " + newBill.getRoomID();

        PreparedStatement statement = connectDB.prepareStatement(selectAllData);
        ResultSet rs = statement.executeQuery();
        rs.next();
        newBill.setBillID(rs.getInt("BillID"));

        closePopup();
    }
    //Lưu lại thay đổi Bill
    @FXML
    public void applyChanges (ActionEvent event) {
        Bill updateBill = new Bill();
        updateBill.setBillID(Integer.parseInt(billIDEditTextField.getText()));
        updateBill.setRoomID(Integer.parseInt(roomIDEditComboBox.getValue()));
        updateBill.setClientName(nameEditTextField.getText());
        updateBill.setKwh(Integer.parseInt(kwhEditTextField.getText()));
        updateBill.setTotal(Integer.parseInt(totalEditTextField.getText()));
        updateBill.setThang(Integer.parseInt(thangEditTextField.getText()));
        updateBill.setNam(Integer.parseInt(namEditTextField.getText()));
        updateBill.setNgayThuTien(ngayThuTienEditTextField.getText());
        updateBill.setStatus(statusEditComboBox.getValue());
        for (int i = 0; i < allBillList.size(); i++) {
            if (allBillList.get(i).equals(bill)) {
                allBillList.set(i, updateBill);
                updateBill.updateBill();
            }
        }

        if (updateBill.getStatus().equals("Paid")) {
            unPaidBillList.remove(bill);
        }
        else {
            boolean check = false;
            for (int i = 0; i < unPaidBillList.size(); i++) {
                if(unPaidBillList.get(i).equals(bill)) {
                    unPaidBillList.set(i, updateBill);
                    check = true;
                }
            }
            if (!check) {
                unPaidBillList.add(updateBill);
            }
        }

        closePopup();
    }

    // Button chuyển sang bảng UnPaid Bill
    @FXML
    private void switchAllTable (ActionEvent event) {
        if (unPaidTable.isVisible()) {
            unPaidTable.setVisible(false);
            allTable.setVisible(true);
        }
    }
    @FXML
    private void switchUnPaidTable(ActionEvent event) {
        if (allTable.isVisible()) {
            unPaidTable.setVisible(true);
            allTable.setVisible(false);
        }
    }
    // Button chuyển sang bảng Paid Bill
    @FXML
    public void openThongKeWindow() {
        mainWindow.setDisable(true);
        thongKeWindow.setVisible(true);
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainWindow.setEffect(blur);
        allBill.setText(String.valueOf(allBillList.size()));
        paidBill.setText(String.valueOf(allBillList.size() - unPaidBillList.size()));
        unPaidBill.setText(String.valueOf(unPaidBillList.size()));
        paidMoney.setText(String.valueOf(tatCaMoney - chuaTraMoney));
        unPaidMoney.setText(String.valueOf(chuaTraMoney));

        allBill.setEditable(false);
        paidBill.setEditable(false);
        unPaidBill.setEditable(false);
        paidMoney.setEditable(false);
        unPaidMoney.setEditable(false);
    }

    @FXML
    public void xuatHoaDon() {
        String txt = bill.getBill();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("bill.txt"))) {
            writer.write(txt);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
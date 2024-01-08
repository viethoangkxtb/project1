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
import javafx.util.Callback;
import motelManagementSystem.App;
import motelManagementSystem.DatabaseConnection;
import motelManagementSystem.classes.Bill;
import motelManagementSystem.classes.Client;
import motelManagementSystem.classes.Room;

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
    private AnchorPane mainWindow;
    @FXML
    private AnchorPane editWindow;
    @FXML
    private AnchorPane addWindow;
    @FXML
    private TableView<Bill> paidTable;
    @FXML
    private TableView<Bill> unPaidTable;
    @FXML
    private TableColumn<Bill, Integer> billIDPaidColumn;
    @FXML
    private TableColumn<Bill, String> tenPaidColumn;
    @FXML
    private TableColumn<Bill, Integer> roomIDPaidColumn;
    @FXML
    private TableColumn<Bill, Integer> totalPaidColumn;
    @FXML
    private TableColumn<Bill, String> statusPaidColumn;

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
    private TableColumn<Bill, Void> editPaidColumn;
    @FXML
    private TableColumn<Bill, Void> editUnPaidColumn;
    @FXML
    private TextField billIDAddTextField;
    @FXML
    private TextField nameAddTextField;
    @FXML
    private TextField roomIDAddTextField;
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
    private TextField roomIDEditTextField;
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
    private ObservableList<Bill> allBillList;
    private ObservableList<Bill> paidBillList;
    private ObservableList<Bill> unPaidBillList;
    private Bill bill;
    private Room room;
    private Client client;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        allBillList = FXCollections.observableArrayList();
        unPaidBillList = FXCollections.observableArrayList();
        paidBillList = FXCollections.observableArrayList();

        statusAddComboBox.setItems(list);
        statusEditComboBox.setItems(list);
        getDataList();

        billIDPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("billID"));
        roomIDPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("roomID"));
        tenPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, String>("name"));
        totalPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("total"));
        statusPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, String>("status"));
        paidTable.setItems(paidBillList);

        billIDUnPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("billID"));
        roomIDUnPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("roomID"));
        tenUnPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, String>("name"));
        totalUnPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, Integer>("total"));
        statusUnPaidColumn.setCellValueFactory(new PropertyValueFactory<Bill, String>("status"));
        unPaidTable.setItems(unPaidBillList);
        //
        // Khóa chỉnh sửa
        totalAddTextField.setEditable(false);
        totalEditTextField.setEditable(false);

        addButtonToTable(editPaidColumn);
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
    private void getDataList() {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectAllData ="SELECT b.*, r.*, c.Name FROM Bill b, Room r, Client c " +
                "WHERE b.RoomID = r.ID AND r.ID = c.RoomID";
        try {
            PreparedStatement statement = connectDB.prepareStatement(selectAllData);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Bill newBill = new Bill();
                newBill.setBillID(rs.getInt("BillID"));
                newBill.setRoomID(rs.getInt("ID"));
                newBill.setKwh(rs.getInt("Kwh"));
                newBill.setTotal(rs.getInt("Total"));
                newBill.setThang(rs.getInt("Thang"));
                newBill.setNam(rs.getInt("Nam"));
                newBill.setStatus(rs.getString("Status"));
                newBill.setNgayThuTien(rs.getNString("NgayThuTien"));
                allBillList.add(newBill);
                if (newBill.getStatus().equals("Paid")) {
                    paidBillList.add(newBill);
                }
                else {
                    unPaidBillList.add(newBill);
                }
            }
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
        roomIDAddTextField.setText(null);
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
        nameEditTextField.setText(String.valueOf(bill.getBillID()));
        roomIDEditTextField.setText(String.valueOf(bill.getRoomID()));
        // Truy vấn
        //electricEditTextField.setText();
        moneyEditTextField.setText(String.valueOf(bill.getRoomID()));
        kwhEditTextField.setText(String.valueOf(bill.getKwh()));
        waterEditTextField.setText(String.valueOf(bill.getKwh()));
        extraEditTextField.setText(String.valueOf(bill.getKwh()));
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
        mainWindow.setEffect(null);
    }

    //TODO Với các phần thêm, xóa, sửa thì phải cập nhật lên database
    public void addBill (ActionEvent event) throws SQLException {
        Bill newBill = new Bill();
        newBill.setBillID(Integer.parseInt(billIDAddTextField.getText()));
        newBill.setRoomID(Integer.parseInt(roomIDAddTextField.getText()));
        newBill.setKwh(Integer.parseInt(kwhAddTextField.getText()));
        newBill.setTotal(Integer.parseInt(totalAddTextField.getText()));
        newBill.setThang(Integer.parseInt(thangAddTextField.getText()));
        newBill.setStatus(statusAddComboBox.getValue());
        newBill.setNam(Integer.parseInt(namAddTextField.getText()));
        newBill.setNgayThuTien(ngayThuTienAddTextField.getText());
        allBillList.add(newBill);

        if (statusAddComboBox.getValue().equals("Paid")) {
            paidBillList.add(newBill);
        }
        else {
            unPaidBillList.add(newBill);
        }
        newBill.addBill();
        closePopup();
    }
    //Lưu lại thay đổi Bill
    @FXML
    public void applyChanges (ActionEvent event) {
        Bill updateBill = new Bill();
        updateBill.setBillID(Integer.parseInt(billIDEditTextField.getText()));
        updateBill.setRoomID(Integer.parseInt(roomIDEditTextField.getText()));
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
        if (statusEditComboBox.getValue().equals("Paid")) {
            boolean check = false;
            for (int i = 0; i < paidBillList.size(); i++) {
                if (paidBillList.get(i).equals(bill)) {
                    check = true;
                    paidBillList.set(i,updateBill);
                }
            }
            if (!check) {
                unPaidBillList.remove(bill);
                paidBillList.add(updateBill);
            }
        }
        else {
            boolean check = false;
            for (int i = 0; i < unPaidBillList.size(); i++) {
                if (unPaidBillList.get(i).equals(bill)) {
                    check = true;
                    unPaidBillList.set(i, updateBill);
                }
            }
            if (!check) {
                unPaidBillList.add(updateBill);
                paidBillList.remove(bill);
            }
        }
        closePopup();
    }

    // Button chuyển sang bảng UnPaid Bill
    @FXML
    private void switchUnPaidTable (ActionEvent event) {
        if (unPaidTable.isVisible()) {
        }
        else {
            unPaidTable.setVisible(true);
            paidTable.setVisible(false);
        }
    }
    // Button chuyển sang bảng Paid Bill
    @FXML
    private void switchPaidTable (ActionEvent event) {
        if (paidTable.isVisible()) {
        }
        else {
            paidTable.setVisible(true);
            unPaidTable.setVisible(false);
        }
    }

}
package motelManagementSystem.controller;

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
import motelManagementSystem.classes.Contract;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ContractUIController implements Initializable {
    @FXML
    public void switchToHome() throws IOException {
        App.setRoot("homeUI");
    }
    @FXML
    public void switchToContract() throws IOException {
        App.setRoot("ContractUI");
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
    private TableView<Contract> allContractTable;
    @FXML
    private TableColumn<Contract, Integer> contractIDAllColumn;
    @FXML
    private TableColumn<Contract, String> nameAllColumn;
    @FXML
    private TableColumn<Contract, String> rentalDateAllColumn;
    @FXML
    private TableColumn<Contract, String> rentalTimeAllColumn;
    @FXML
    private TableColumn<Contract, String> expiryDateAllColumn;
    @FXML
    private TableColumn<Contract, Integer> depositAllColumn;
    @FXML
    private TableColumn<Contract, String> statusAllColumn;
    @FXML
    private TableColumn<Contract, Void> editAllColumn;
    @FXML
    private TableView<Contract> validContractTable;
    @FXML
    private TableColumn<Contract, Integer> contractIDValidColumn;
    @FXML
    private TableColumn<Contract, String> nameValidColumn;
    @FXML
    private TableColumn<Contract, String> rentalDateValidColumn;
    @FXML
    private TableColumn<Contract, String> rentalTimeValidColumn;
    @FXML
    private TableColumn<Contract, String> expiryDateValidColumn;
    @FXML
    private TableColumn<Contract, Integer> depositValidColumn;
    @FXML
    private TableColumn<Contract, String> statusValidColumn;
    @FXML
    private TableColumn<Contract, Void> editValidColumn;

    @FXML
    private TextField contractIDAddTextField;
    @FXML
    private TextField clientNameAddTextField;
    @FXML
    private ComboBox<String > roomIDAddComboBox;
    @FXML
    private TextField rentalDateAddTextField;
    @FXML
    private TextField rentalTimeAddTextField;
    @FXML
    private TextField expiryDateAddTextField;
    @FXML
    private TextField depositAddTextField;
    @FXML
    private ComboBox<String> statusAddComboBox;

    @FXML
    private TextField contractIDEditTextField;
    @FXML
    private TextField clientNameEditTextField;
    @FXML
    private ComboBox<String> roomIDEditComboBox;
    @FXML
    private TextField rentalDateEditTextField;
    @FXML
    private TextField rentalTimeEditTextField;
    @FXML
    private TextField expiryDateEditTextField;
    @FXML
    private TextField depositEditTextField;
    @FXML
    private ComboBox<String> statusEditComboBox;
    ObservableList<String> list = FXCollections.observableArrayList("Valid", "InValid");

    private ObservableList<Contract> allContractList;
    private ObservableList<Contract> validContractList;
    private ObservableList<String> roomList;
    private Contract contract;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        allContractList = FXCollections.observableArrayList();
        validContractList = FXCollections.observableArrayList();
        roomList = FXCollections.observableArrayList();

        FXCollections.sort(validContractList, (contract1, contract2) -> Integer.compare(contract1.getContractID(), contract2.getContractID()));

        statusAddComboBox.setItems(list);
        statusEditComboBox.setItems(list);
        try {
            getDataList();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        contractIDAllColumn.setCellValueFactory(new PropertyValueFactory<Contract, Integer>("contractID"));
        nameAllColumn.setCellValueFactory(new PropertyValueFactory<Contract, String>("clientName"));
        rentalDateAllColumn.setCellValueFactory(new PropertyValueFactory<Contract, String>("rentalDate"));
        rentalTimeAllColumn.setCellValueFactory(new PropertyValueFactory<Contract, String>("rentalTime"));
        expiryDateAllColumn.setCellValueFactory(new PropertyValueFactory<Contract, String>("expiryDate"));
        depositAllColumn.setCellValueFactory(new PropertyValueFactory<Contract, Integer>("deposite"));
        statusAllColumn.setCellValueFactory(new PropertyValueFactory<Contract, String>("status"));
        allContractTable.setItems(allContractList);

        contractIDValidColumn.setCellValueFactory(new PropertyValueFactory<Contract, Integer>("contractID"));
        nameValidColumn.setCellValueFactory(new PropertyValueFactory<Contract, String>("clientName"));
        rentalDateValidColumn.setCellValueFactory(new PropertyValueFactory<Contract, String>("rentalDate"));
        rentalTimeValidColumn.setCellValueFactory(new PropertyValueFactory<Contract, String>("rentalTime"));
        expiryDateValidColumn.setCellValueFactory(new PropertyValueFactory<Contract, String>("expiryDate"));
        depositValidColumn.setCellValueFactory(new PropertyValueFactory<Contract, Integer>("deposite"));
        statusValidColumn.setCellValueFactory(new PropertyValueFactory<Contract, String>("status"));
        validContractTable.setItems(validContractList);

        roomIDAddComboBox.setItems(roomList);
        roomIDEditComboBox.setItems(roomList);

        // Khóa chỉnh sửa

        addButtonToTable(editAllColumn);
        addButtonToTable(editValidColumn);
    }

    // Lấy dữ liệu từ database
    private void getDataList() throws SQLException{
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectAllData ="SELECT ct.*, cl.Name FROM Contract ct, Client cl , Room r" +
                "Where ct.RoomID = r.ID AND r.ID = cl.RoomID";
        try {
            PreparedStatement statement = connectDB.prepareStatement(selectAllData);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Contract newContract = new Contract();
                newContract.setContractID(rs.getInt("ID"));
                newContract.setRoomID(rs.getInt("RoomID"));
                newContract.setRentalDate(rs.getString("RentalDate"));
                newContract.setRentalTime(rs.getString("RentalTime"));
                newContract.setExpiryDate(rs.getString("ExpiryDate"));
                newContract.setDeposit(rs.getInt("Deposite"));
                newContract.setStatus(rs.getString("Status"));
                allContractList.add(newContract);

                if (newContract.getStatus().equals("Valid")) {
                    validContractList.add(newContract);
                }
            }

            selectAllData = "SELECT ID FROM Room Where Status = 'Used'";
            statement = connectDB.prepareStatement(selectAllData);
            rs = statement.executeQuery();

            while (rs.next()) {
                String clientName = String.valueOf(rs.getInt("ID"));
                roomList.add(clientName);
            }

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    public void addComboBoxChange(ActionEvent event) {
        int roomID = Integer.parseInt(roomIDAddComboBox.getValue());

        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectQuery = "Select c.ClientID, c.Name From Client c, Room r Where r.ID = c.RoomID AND r.ID = " + roomID;
        try {
            PreparedStatement statement = connectDB.prepareStatement(selectQuery);
            ResultSet rs = statement.executeQuery();
            rs.next();

            clientNameAddTextField.setText(String.valueOf(rs.getString("Name")));

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    public void editComboBoxChange(ActionEvent event) {
        int roomID = Integer.parseInt(roomIDEditComboBox.getValue());

        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectQuery = "Select c., c.Name From Client c, Room r Where r.ID = c.RoomID AND r.ID = " + roomID;
        try {
            PreparedStatement statement = connectDB.prepareStatement(selectQuery);
            ResultSet rs = statement.executeQuery();
            rs.next();

            clientNameAddTextField.setText(String.valueOf(rs.getString("ClientID")));

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    private void addButtonToTable(TableColumn<Contract, Void> editColumn) {
        Callback<TableColumn<Contract, Void>, TableCell<Contract, Void>> cellFactory = new Callback<TableColumn<Contract, Void>, TableCell<Contract, Void>>() {
            @Override
            public TableCell<Contract, Void> call(final TableColumn<Contract, Void> contractsVoidTableColumn) {
                final TableCell<Contract, Void> cell= new TableCell<Contract, Void>() {
                    final Button btn = new Button("Edit");
                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            //Chuyển sang giao diện giống add nhưng có sẵn thông tin của contracts cần sửa
                            btn.setOnAction(e -> {
                                TableRow<Contract> row = getTableRow();
                                if (row != null) {
                                    contract = row.getItem();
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

    //Mở của sổ để thêm contract
    @FXML
    public void openAddWindow() {
        mainWindow.setDisable(true);
        addWindow.setVisible(true);
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainWindow.setEffect(blur);
        contractIDAddTextField.setText(null);
        clientNameAddTextField.setText(null);
        roomIDAddComboBox.setValue("Chọn phòng");
        rentalDateAddTextField.setText(null);
        rentalTimeAddTextField.setText(null);
        expiryDateAddTextField.setText(null);
        depositAddTextField.setText(null);
        statusAddComboBox.setValue("UnPaid");
    }

    //Mở của sổ chỉnh sửa hợp đồng
    @FXML
    private void openEditWindow() {
        mainWindow.setDisable(true);
        editWindow.setVisible(true);
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainWindow.setEffect(blur);
        contractIDEditTextField.setText(String.valueOf(contract.getContractID()));
        clientNameEditTextField.setText(String.valueOf(contract.getClientName()));
        roomIDEditComboBox.setValue(String.valueOf(contract.getRoomID()));
        rentalDateEditTextField.setText(String.valueOf(contract.getRentalDate()));
        rentalTimeEditTextField.setText(String.valueOf(contract.getRentalTime()));
        expiryDateEditTextField.setText(String.valueOf(contract.getExpiryDate()));
        depositEditTextField.setText(String.valueOf(contract.getDeposit()));
        statusEditComboBox.setValue(String.valueOf(contract.getStatus()));

    }
    //Đóng Popup window
    @FXML
    public void closePopup() {
        addWindow.setVisible(false);
        editWindow.setVisible(false);
        mainWindow.setDisable(false);
        mainWindow.setEffect(null);
    }

    public void addContract (ActionEvent event) throws SQLException {
        Contract newContract = new Contract();

        newContract.setContractID(Integer.parseInt(contractIDAddTextField.getText()));
        newContract.setClientName(clientNameAddTextField.getText());
        newContract.setRoomID(Integer.parseInt(roomIDAddComboBox.getValue()));
        newContract.setRentalDate(rentalDateAddTextField.getText());
        newContract.setRentalTime(rentalTimeAddTextField.getText());
        newContract.setExpiryDate(expiryDateAddTextField.getText());
        newContract.setDeposit(Integer.parseInt(depositAddTextField.getText()));
        newContract.setStatus(statusAddComboBox.getValue());

        allContractList.add(newContract);

        if (statusAddComboBox.getValue().equals("Valid")) {
            validContractList.add(newContract);
        }
        newContract.addContract();

        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectAllData = "SELECT ID FROM Contract Where ClientID = " + newContract.getRoomID();

        PreparedStatement statement = connectDB.prepareStatement(selectAllData);
        ResultSet rs = statement.executeQuery();
        rs.next();
        newContract.setContractID(rs.getInt("ID"));

        closePopup();
    }

    //Lưu lại thay đổi Bill
    @FXML
    public void applyChanges (ActionEvent event) {
        Contract updateContract = new Contract();
        updateContract.setContractID(Integer.parseInt(contractIDEditTextField.getText()));
        updateContract.setClientName(clientNameEditTextField.getText());
        updateContract.setRoomID(Integer.parseInt(roomIDEditComboBox.getValue()));
        updateContract.setRentalDate(rentalDateEditTextField.getText());
        updateContract.setRentalTime(rentalTimeEditTextField.getText());
        updateContract.setExpiryDate(expiryDateEditTextField.getText());
        updateContract.setDeposit(Integer.parseInt(depositEditTextField.getText()));
        updateContract.setStatus(statusEditComboBox.getValue());
        for (int i = 0; i < allContractList.size(); i++) {
            if (allContractList.get(i).equals(contract)) {
                allContractList.set(i, updateContract);
                updateContract.updateContract();
            }
        }

        if (updateContract.getStatus().equals("InValid")) {
            validContractList.remove(contract);
        }
        else {
            boolean check = false;
            for (int i = 0; i < validContractList.size(); i++) {
                if(validContractList.get(i).equals(contract)) {
                    validContractList.set(i, updateContract);
                    check = true;
                }
            }
            if (!check) {
                validContractList.add(updateContract);
            }
        }

        closePopup();
    }

    // Button chuyển sang bảng All Contract
    @FXML
    private void switchAllTable (ActionEvent event) {
        if (validContractTable.isVisible()) {
            validContractTable.setVisible(false);
            allContractTable.setVisible(true);
        }
    }
    @FXML
    private void switchValidTable (ActionEvent event) {
        if (allContractTable.isVisible()) {
            validContractTable.setVisible(true);
            allContractTable.setVisible(false);
        }
    }



}

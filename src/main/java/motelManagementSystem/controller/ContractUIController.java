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
    private TableColumn<Contract, Void> editAllColumn;

    @FXML
    private TextField contractIDAddTextField;
    @FXML
    private ComboBox<String> clientIDAddComboBox;
    @FXML
    private TextField clientNameAddTextField;
    @FXML
    private TextField roomIDAddTextField;
    @FXML
    private TextField rentalDateAddTextField;
    @FXML
    private TextField rentalTimeAddTextField;
    @FXML
    private TextField expiryDateAddTextField;
    @FXML
    private TextField depositAddTextField;


    @FXML
    private TextField contractIDEditTextField;
    @FXML
    private ComboBox<String> clientIDEditComboBox;
    @FXML
    private TextField clientNameEditTextField;
    @FXML
    private TextField roomIDEditTextField;
    @FXML
    private TextField rentalDateEditTextField;
    @FXML
    private TextField rentalTimeEditTextField;
    @FXML
    private TextField expiryDateEditTextField;
    @FXML
    private TextField depositEditTextField;


    private ObservableList<Contract> allContractList;

    private ObservableList<String> clientIDList;
    private Contract contract;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        allContractList = FXCollections.observableArrayList();
        clientIDList = FXCollections.observableArrayList();

        FXCollections.sort(allContractList, (contract1, contract2) -> Integer.compare(contract1.getContractID(), contract2.getContractID()));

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
        depositAllColumn.setCellValueFactory(new PropertyValueFactory<Contract, Integer>("deposit"));
        allContractTable.setItems(allContractList);

        clientIDAddComboBox.setItems(clientIDList);
        clientIDEditComboBox.setItems(clientIDList);

        // Khóa chỉnh sửa
        clientNameEditTextField.setEditable(false);
        roomIDEditTextField.setEditable(false);
        clientNameAddTextField.setEditable(false);
        roomIDAddTextField.setEditable(false);
        contractIDAddTextField.setEditable(false);
        contractIDEditTextField.setEditable(false);


        addButtonToTable(editAllColumn);

    }

    // Lấy dữ liệu từ database
    private void getDataList() throws SQLException{
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectAllData ="SELECT ct.*, cl.Name, cl.RoomID FROM Contract ct, Client cl " +
                "Where ct.ClientID = cl.ClientID";
        try {
            PreparedStatement statement = connectDB.prepareStatement(selectAllData);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Contract newContract = new Contract();
                newContract.setContractID(rs.getInt("ID"));
                newContract.setClientID(rs.getInt("ClientID"));
                newContract.setClientName(rs.getString("Name"));
                newContract.setRoomID(rs.getInt("RoomID"));
                newContract.setRentalDate(rs.getString("RentalDate"));
                newContract.setRentalTime(rs.getString("RentalTime"));
                newContract.setExpiryDate(rs.getString("ExpiryDate"));
                newContract.setDeposit(rs.getInt("Deposit"));

                allContractList.add(newContract);
            }

            selectAllData = "SELECT ClientID FROM Client";
            statement = connectDB.prepareStatement(selectAllData);
            rs = statement.executeQuery();

            while (rs.next()) {
                String clientID = String.valueOf(rs.getInt("ClientID"));
                clientIDList.add(clientID);
            }

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    public void addComboBoxChange(ActionEvent event) {
        int clientID = Integer.parseInt(clientIDAddComboBox.getValue());

        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectQuery = "Select c.Name, c.RoomID, r.Money From Client c, Room r Where c.RoomID = r.ID AND c.ClientID = " + clientID;
        try {
            PreparedStatement statement = connectDB.prepareStatement(selectQuery);
            ResultSet rs = statement.executeQuery();
            rs.next();

            clientNameAddTextField.setText(String.valueOf(rs.getString("Name")));
            roomIDAddTextField.setText(String.valueOf(rs.getString("RoomID")));
            depositAddTextField.setText(String.valueOf(rs.getString("Money")));

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    public void editComboBoxChange(ActionEvent event) {
        int clientID = Integer.parseInt(clientIDEditComboBox.getValue());

        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectQuery = "Select c.Name, c.RoomID, r.Money From Client c, Room r Where c.RoomID = r.ID AND c.ClientID = " + clientID;
        try {
            PreparedStatement statement = connectDB.prepareStatement(selectQuery);
            ResultSet rs = statement.executeQuery();
            rs.next();

            clientNameEditTextField.setText(String.valueOf(rs.getString("Name")));
            roomIDEditTextField.setText(String.valueOf(rs.getString("RoomID")));
            depositEditTextField.setText(String.valueOf(rs.getString("Money")));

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
        clientIDAddComboBox.setValue(null);
        clientIDAddComboBox.setPromptText("Chọn Khách");
        clientNameAddTextField.setText(null);
        roomIDAddTextField.setText(null);
        rentalDateAddTextField.setText(null);
        rentalTimeAddTextField.setText(null);
        expiryDateAddTextField.setText(null);
        depositAddTextField.setText(null);

    }

    //Mở của sổ chỉnh sửa hợp đồng
    @FXML
    private void openEditWindow() {
        mainWindow.setDisable(true);
        editWindow.setVisible(true);
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainWindow.setEffect(blur);
        contractIDEditTextField.setText(String.valueOf(contract.getContractID()));
        clientIDEditComboBox.setValue(String.valueOf(contract.getClientID()));
        clientNameEditTextField.setText(String.valueOf(contract.getClientName()));
        roomIDEditTextField.setText(String.valueOf(contract.getRoomID()));
        rentalDateEditTextField.setText(String.valueOf(contract.getRentalDate()));
        rentalTimeEditTextField.setText(String.valueOf(contract.getRentalTime()));
        expiryDateEditTextField.setText(String.valueOf(contract.getExpiryDate()));
        depositEditTextField.setText(String.valueOf(contract.getDeposit()));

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

        newContract.setClientID(Integer.parseInt(clientIDAddComboBox.getValue()));
        newContract.setClientName(clientNameAddTextField.getText());
        newContract.setRoomID(Integer.parseInt(roomIDAddTextField.getText()));
        newContract.setRentalDate(rentalDateAddTextField.getText());
        newContract.setRentalTime(rentalTimeAddTextField.getText());
        newContract.setExpiryDate(expiryDateAddTextField.getText());
        newContract.setDeposit(Integer.parseInt(depositAddTextField.getText()));


        allContractList.add(newContract);

        newContract.addContract();

        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectAllData = "SELECT ID FROM Contract Where ClientID = " + newContract.getClientID();
        PreparedStatement statement = connectDB.prepareStatement(selectAllData);
        ResultSet rs = statement.executeQuery();
        rs.next();
        newContract.setContractID(rs.getInt("ID"));

        closePopup();
    }

    //Lưu lại thay đổi Contract
    @FXML
    public void applyChanges (ActionEvent event) {
        Contract updateContract = new Contract();
        updateContract.setContractID(Integer.parseInt(contractIDEditTextField.getText()));
        updateContract.setClientName(clientNameEditTextField.getText());
        updateContract.setClientID(Integer.parseInt(clientIDEditComboBox.getValue()));
        updateContract.setRoomID(Integer.parseInt(roomIDEditTextField.getText()));
        updateContract.setRentalDate(rentalDateEditTextField.getText());
        updateContract.setRentalTime(rentalTimeEditTextField.getText());
        updateContract.setExpiryDate(expiryDateEditTextField.getText());
        updateContract.setDeposit(Integer.parseInt(depositEditTextField.getText()));
        for (int i = 0; i < allContractList.size(); i++) {
            if (allContractList.get(i).equals(contract)) {
                allContractList.set(i, updateContract);
                updateContract.updateContract();
            }
        }

        closePopup();
    }
    }

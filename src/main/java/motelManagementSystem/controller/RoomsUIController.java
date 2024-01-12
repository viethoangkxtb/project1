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
import motelManagementSystem.classes.Room;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class RoomsUIController implements Initializable {

    @FXML
    private AnchorPane mainWindow;
    @FXML
    private AnchorPane editWindow;
    @FXML
    private AnchorPane addWindow;
    @FXML
    private AnchorPane thongKeWindow;
    @FXML
    private TableView<Room> allRoomsTable;
    @FXML
    private TableView<Room> usedRoomsTable;
    @FXML
    private TableView<Room> availableRoomsTable;
    @FXML
    private TableColumn<Room, Integer> idColumn;
    @FXML
    private TableColumn<Room, String> sizeColumn;
    @FXML
    private TableColumn<Room, Integer> moneyColumn;
    @FXML
    private TableColumn<Room, Integer> electricColumn;
    @FXML
    private TableColumn<Room, Integer> waterColumn;
    @FXML
    private TableColumn<Room, Integer> extraColumn;
    @FXML
    private TableColumn<Room, String> descriptionColumn;
    @FXML
    private TableColumn<Room, String> statusColumn;
    @FXML
    private TableColumn<Room, Integer> idUsedColumn;

    @FXML
    private TableColumn<Room, String> sizeUsedColumn;
    @FXML
    private TableColumn<Room, Integer> moneyUsedColumn;
    @FXML
    private TableColumn<Room, Integer> electricUsedColumn;
    @FXML
    private TableColumn<Room, Integer> waterUsedColumn;
    @FXML
    private TableColumn<Room, Integer> extraUsedColumn;
    @FXML
    private TableColumn<Room, String> descriptionUsedColumn;
    @FXML
    private TableColumn<Room, String> statusUsedColumn;

    @FXML
    private TableColumn<Room, Integer> idAvailabelColumn;
    @FXML
    private TableColumn<Room, String> sizeAvailabelColumn;
    @FXML
    private TableColumn<Room, Integer> moneyAvailabelColumn;
    @FXML
    private TableColumn<Room, Integer> electricAvailabelColumn;
    @FXML
    private TableColumn<Room, Integer> waterAvailabelColumn;
    @FXML
    private TableColumn<Room, Integer> extraAvailabelColumn;
    @FXML
    private TableColumn<Room, String> descriptionAvailabelColumn;
    @FXML
    private TableColumn<Room, String> statusAvailabelColumn;
    @FXML
    private TableColumn<Room, Void> editColumn;
    @FXML
    private TableColumn<Room, Void> editUsedColumn;
    @FXML
    private TableColumn<Room, Void> editAvailableColumn;
    @FXML
    private TextField idTextField;
    @FXML
    private TextField sizeTextField;
    @FXML
    private TextField moneyTextField;
    @FXML
    private TextField electricTextField;
    @FXML
    private TextField waterTextField;
    @FXML
    private TextField extraTextField;
    @FXML
    private TextField descriptionTextField;
    @FXML
    private ComboBox<String> statusComboBox;
    ObservableList<String> list = FXCollections.observableArrayList("Available", "Used");
    @FXML
    private TextField idEditTextField;
    @FXML
    private TextField sizeEditTextField;
    @FXML
    private TextField moneyEditTextField;
    @FXML
    private TextField electricEditTextField;
    @FXML
    private TextField waterEditTextField;
    @FXML
    private TextField extraEditTextField;
    @FXML
    private TextField descriptionEditTextField;
    @FXML
    private TextField statusEditTextField;
    private ObservableList<Room> allRoomList;
    private ObservableList<Room> usedRoomList;
    private ObservableList<Room> availableRoomList;
    private Room room;

    @FXML
    private TextField allRoom;
    @FXML
    private TextField usedRoom;
    @FXML
    private TextField availableRoom;

    public RoomsUIController() {
    }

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

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        allRoomList = FXCollections.observableArrayList();
        usedRoomList = FXCollections.observableArrayList();
        availableRoomList = FXCollections.observableArrayList();

        FXCollections.sort(allRoomList, (room1, room2) -> Integer.compare(room1.getId(), room2.getId()));
        FXCollections.sort(usedRoomList, (room1, room2) -> Integer.compare(room1.getId(), room2.getId()));
        FXCollections.sort(availableRoomList, (room1, room2) -> Integer.compare(room1.getId(), room2.getId()));

        statusComboBox.setItems(list);
        getDataList();

        idColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("id"));
        //nameColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("name"));
        sizeColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("size"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("status"));
        moneyColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("money"));
        waterColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("water"));
        electricColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("electric"));
        extraColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("extra"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("description"));
        allRoomsTable.setItems(allRoomList);

        idUsedColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("id"));
        //nameUsedColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("name"));
        sizeUsedColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("size"));
        statusUsedColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("status"));
        moneyUsedColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("money"));
        waterUsedColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("water"));
        electricUsedColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("electric"));
        extraUsedColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("extra"));
        descriptionUsedColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("description"));
        usedRoomsTable.setItems(usedRoomList);

        idAvailabelColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("id"));
        //nameAvailabelColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("name"));
        sizeAvailabelColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("size"));
        statusAvailabelColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("status"));
        moneyAvailabelColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("money"));
        waterAvailabelColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("water"));
        electricAvailabelColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("electric"));
        extraAvailabelColumn.setCellValueFactory(new PropertyValueFactory<Room, Integer>("extra"));
        descriptionAvailabelColumn.setCellValueFactory(new PropertyValueFactory<Room, String>("description"));
        availableRoomsTable.setItems(availableRoomList);

        addButtonToTable(editColumn);
        addButtonToTable(editUsedColumn);
        addButtonToTable(editAvailableColumn);
    }
    // Lấy dữ liệu từ database
    private void getDataList() {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectAllData ="SELECT * FROM Room";
        try {
            PreparedStatement statement = connectDB.prepareStatement(selectAllData);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Room newRoom = new Room();
                newRoom.setId(rs.getInt("ID"));
                newRoom.setSize(rs.getString("Size"));
                newRoom.setStatus(rs.getString("Status"));
                newRoom.setMoney(rs.getInt("Money"));
                newRoom.setElectric(rs.getInt("Electric"));
                newRoom.setWater(rs.getInt("Water"));
                newRoom.setExtra(rs.getInt("Extra"));
                newRoom.setDescription(rs.getNString("Description"));
                allRoomList.add(newRoom);
                if (newRoom.getStatus().equals("Available")) {
                    availableRoomList.add(newRoom);
                }
                else {
                    usedRoomList.add(newRoom);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    //Thêm các nút edit vào các hàng
    private void addButtonToTable(TableColumn<Room, Void> editColumn) {
        Callback<TableColumn<Room, Void>, TableCell<Room, Void>> cellFactory = new Callback<TableColumn<Room, Void>, TableCell<Room, Void>>() {
            @Override
            public TableCell<Room, Void> call(final TableColumn<Room, Void> roomsVoidTableColumn) {
                final TableCell<Room, Void> cell= new TableCell<Room, Void>() {
                    final Button btn = new Button("Edit");
                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            //Chuyển sang giao diện giống add nhưng có sẵn thông tin của phòng cần sửa
                            btn.setOnAction(e -> {
                                TableRow<Room> row = getTableRow();
                                if (row != null) {
                                    room = row.getItem();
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

    //Mở của sổ để thêm phòng
    @FXML
    public void openAddWindow() {
        mainWindow.setDisable(true);
        addWindow.setVisible(true);
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainWindow.setEffect(blur);
        idTextField.setText(null);
        sizeTextField.setText(null);
        moneyTextField.setText(null);
        electricTextField.setText(null);
        waterTextField.setText(null);
        extraTextField.setText(null);
        statusComboBox.setValue("Available");
        descriptionTextField.setText(null);
    }

    //Mở của sổ chỉnh sửa phòng
    @FXML
    private void openEditWindow() {
        mainWindow.setDisable(true);
        editWindow.setVisible(true);
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainWindow.setEffect(blur);
        idEditTextField.setText(String.valueOf(room.getId()));
        sizeEditTextField.setText(room.getSize());
        statusEditTextField.setText(room.getStatus());
        moneyEditTextField.setText(String.valueOf(room.getMoney()));
        waterEditTextField.setText(String.valueOf(room.getWater()));
        electricEditTextField.setText(String.valueOf(room.getElectric()));
        extraEditTextField.setText(String.valueOf(room.getExtra()));
        descriptionEditTextField.setText(room.getDescription());

    }
    //Đóng Popup window
    @FXML
    public void closePopup() {
        addWindow.setVisible(false);
        editWindow.setVisible(false);
        thongKeWindow.setVisible(false);
        mainWindow.setDisable(false);
        mainWindow.setEffect(null);
    }

    //TODO Với các phần thêm, xóa, sửa thì phải cập nhật lên database
    public void addRoom (ActionEvent event) throws SQLException {
        Room newRoom = new Room();
        newRoom.setId(Integer.parseInt(idTextField.getText()));
        newRoom.setSize(sizeTextField.getText());
        newRoom.setMoney(Integer.parseInt(moneyTextField.getText()));
        newRoom.setElectric(Integer.parseInt(electricTextField.getText()));
        newRoom.setWater(Integer.parseInt(waterTextField.getText()));
        newRoom.setStatus(statusComboBox.getValue());
        newRoom.setExtra(Integer.parseInt(extraTextField.getText()));
        newRoom.setDescription(descriptionTextField.getText());
        allRoomList.add(newRoom);
        if (statusComboBox.getValue().equals("Available")) {
            availableRoomList.add(newRoom);
        }
        else {
            usedRoomList.add(newRoom);
        }
        newRoom.addRoom();
        closePopup();
    }

    public void deleteRoom(ActionEvent event) throws SQLException {
        allRoomList.remove(room);
        usedRoomList.remove(room);
        availableRoomList.remove(room);
        room.deleteRoom();
        closePopup();
    }

    //Lưu lại thay đổi thiết bị
    @FXML
    public void applyChanges (ActionEvent event) {
        Room updateRoom = new Room();
        updateRoom.setId(Integer.parseInt(idEditTextField.getText()));
        updateRoom.setSize(sizeEditTextField.getText());
        updateRoom.setMoney(Integer.parseInt(moneyEditTextField.getText()));
        updateRoom.setElectric(Integer.parseInt(electricEditTextField.getText()));
        updateRoom.setWater(Integer.parseInt(waterEditTextField.getText()));
        updateRoom.setDescription(descriptionEditTextField.getText());
        updateRoom.setExtra(Integer.parseInt(extraEditTextField.getText()));
        updateRoom.setStatus(statusEditTextField.getText());
        for (int i = 0; i < allRoomList.size(); i++) {
            if (allRoomList.get(i).equals(room)) {
                allRoomList.set(i, updateRoom);
                updateRoom.updateRoom();
            }
        }
        if (statusEditTextField.getText().equals("Available")) {
            boolean check = false;
            for (int i = 0; i < availableRoomList.size(); i++) {
                if (availableRoomList.get(i).equals(room)) {
                    check = true;
                    availableRoomList.set(i,updateRoom);
                }
            }
            if (!check) {
                usedRoomList.remove(room);
                availableRoomList.add(updateRoom);
            }
        }
        else {
            boolean check = false;
            for (int i = 0; i < usedRoomList.size(); i++) {
                if (usedRoomList.get(i).equals(room)) {
                    check = true;
                    usedRoomList.set(i, updateRoom);
                }
            }
            if (!check) {
                usedRoomList.add(updateRoom);
                availableRoomList.remove(room);
            }
        }
        closePopup();
    }
    // Button chuyển sang bảng All Rooms
    @FXML
    private void switchAllRoomTable (ActionEvent event) {
        if (allRoomsTable.isVisible()) {
        }
        else {
            allRoomsTable.setVisible(true);
            usedRoomsTable.setVisible(false);
            availableRoomsTable.setVisible(false);
        }
    }
    // Button chuyển sang bảng Used Rooms
    @FXML
    private void switchUsedRoomTable (ActionEvent event) {
        if (usedRoomsTable.isVisible()) {
        }
        else {
            allRoomsTable.setVisible(false);
            usedRoomsTable.setVisible(true);
            availableRoomsTable.setVisible(false);
        }
    }
    // Button chuyển sang bảng Available Rooms
    @FXML
    private void switchAvailableRoomTable (ActionEvent event) {
        if (availableRoomsTable.isVisible()) {
        }
        else {
            allRoomsTable.setVisible(false);
            usedRoomsTable.setVisible(false);
            availableRoomsTable.setVisible(true);
        }
    }

    @FXML
    private void thongKe (ActionEvent event) {
        mainWindow.setDisable(true);
        thongKeWindow.setVisible(true);
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainWindow.setEffect(blur);
        allRoom.setEditable(false);
        allRoom.setText(String.valueOf(allRoomList.size()));
        usedRoom.setEditable(false);
        usedRoom.setText(String.valueOf(usedRoomList.size()));
        availableRoom.setEditable(false);
        availableRoom.setText(String.valueOf(availableRoomList.size()));
    }
}

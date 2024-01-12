package motelManagementSystem.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.BoxBlur;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import motelManagementSystem.App;
import motelManagementSystem.DatabaseConnection;
import motelManagementSystem.classes.Client;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ClientsUIController implements Initializable {
    private ObservableList<Client> clientList;
    private List<AnchorPane> frameList = new ArrayList<>();
    private List<HBox> tripleFrameList = new ArrayList<>();
    private Client client;
    @FXML
    private AnchorPane mainWindow;
    @FXML
    private AnchorPane editWindow;
    @FXML
    private TextField nameTextField;
    @FXML
    private ComboBox <String> roomIDComboBox;
    @FXML
    private TextField CCCDTextField;
    @FXML
    private TextField phoneTextField;
    @FXML
    private TextField addressTextField;
    @FXML
    private AnchorPane addWindow;
    @FXML
    private TextField nameAddTextField;
    @FXML
    private TextField cccdAddTextField;
    @FXML
    private TextField phoneAddTextField;
    @FXML
    private TextField addressAddTextField;
    @FXML
    private ComboBox <String> roomIDAddComboBox;
    @FXML
    private Label thongKe;
    private ObservableList<String> roomList;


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
    private FlowPane flowPane;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        clientList = FXCollections.observableArrayList();
        roomList = FXCollections.observableArrayList();
        FXCollections.sort(roomList);
        getDataList();

        for(Client x : clientList) {
            AnchorPane pane = createPane(x);
            flowPane.getChildren().add(pane);
        }

        roomIDComboBox.setItems(roomList);
        roomIDAddComboBox.setItems(roomList);
        thongKe.setText("Số khách hàng: " + String.valueOf(clientList.size()));
    }

    private void getDataList() {
        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String selectAllData ="SELECT * FROM Client";
        try {
            PreparedStatement statement = connectDB.prepareStatement(selectAllData);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Client newClient = new Client();
                newClient.setClientID(rs.getInt("ClientID"));
                newClient.setName(rs.getNString("Name"));
                newClient.setRoomID(rs.getInt("RoomID"));
                newClient.setCCCD(rs.getString("CCCD"));
                newClient.setPhone(rs.getString("Phone"));
                newClient.setAddress(rs.getNString("Address"));
                clientList.add(newClient);
            }

            selectAllData = "SELECT ID FROM Room WHERE Status = 'Available'";
            statement = connectDB.prepareStatement(selectAllData);
            rs = statement.executeQuery();

            while (rs.next()) {
                String roomID = String.valueOf(rs.getInt("ID"));
                roomList.add(roomID);
            }
        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    private void addFrame(Client client) {
        int i = frameList.size();
        if (i % 3 == 0) {
            HBox hBox = new HBox();
            hBox.setPrefHeight(270.4);
            hBox.setSpacing(46);

            tripleFrameList.add(hBox);
        }

        AnchorPane pane = createPane(client);

        int j = tripleFrameList.size() - 1;
        tripleFrameList.get(j).getChildren().add(pane);
        frameList.add(pane);
    }

    private AnchorPane createPane(Client client) {
        AnchorPane pane = new AnchorPane();
        pane.setPrefWidth(316);
        pane.setPrefHeight(270.4);

        Label nameLabel = new Label(client.getName());
        nameLabel.setPrefSize(224, 27.2);
        nameLabel.setFont(Font.font(24));
        nameLabel.setTextFill(Paint.valueOf("black"));
        nameLabel.setPadding(new Insets(-10, 0, -10, 0));

        Label roomLabel = new Label("Room: " + client.getRoomID());
        roomLabel.setPrefSize(161.6, 21.6);
        roomLabel.setFont(Font.font(20));
        roomLabel.setTextFill(Paint.valueOf("black"));
        roomLabel.setPadding(new Insets(-10, 0, -10, 0));

        Label phoneLabel = new Label("" + client.getPhone());
        phoneLabel.setPrefSize(161.6, 21.6);
        phoneLabel.setFont(Font.font(20));
        phoneLabel.setTextFill(Paint.valueOf("black"));
        phoneLabel.setPadding(new Insets(-10, 0, -10, 0));

        Button btn = new Button("Edit Client Profile");
        btn.setPrefSize(194.4, 30.4);
        btn.setFont(Font.font(14));
        btn.setTextFill(Paint.valueOf("black"));
        btn.setStyle("-fx-background-color: #CCCCCC;-fx-background-radius: 10; -fx-border-radius: 10;");
        btn.setOnAction(e -> {
            this.client = client;
            openEditWindow();
        });

        pane.getChildren().addAll(nameLabel, roomLabel,phoneLabel, btn);
        AnchorPane.setTopAnchor(nameLabel, 114.0);
        AnchorPane.setLeftAnchor(nameLabel, 27.0);
        AnchorPane.setTopAnchor(roomLabel, 154.0);
        AnchorPane.setLeftAnchor(roomLabel, 27.0);
        AnchorPane.setTopAnchor(phoneLabel, 184.0);
        AnchorPane.setLeftAnchor(phoneLabel, 27.0);
        AnchorPane.setTopAnchor(btn, 225.0);
        AnchorPane.setLeftAnchor(btn, 60.8);
        pane.setStyle("-fx-background-color: #F0F0F0;-fx-background-radius: 20; -fx-border-radius: 20;");

        return pane;
    }

    @FXML
    private void openAddWindow() {
        mainWindow.setDisable(true);
        addWindow.setVisible(true);
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainWindow.setEffect(blur);
        nameAddTextField.setText(null);
        cccdAddTextField.setText(null);
        phoneAddTextField.setText(null);
        addressAddTextField.setText(null);
        roomIDAddComboBox.setPromptText(null);
        roomIDAddComboBox.setPromptText("Chọn phòng");
    }

    @FXML
    private void openEditWindow() {
        mainWindow.setDisable(true);
        editWindow.setVisible(true);
        BoxBlur blur = new BoxBlur(5, 5, 3);
        mainWindow.setEffect(blur);
        nameTextField.setText(client.getName());
        roomIDComboBox.setValue(String.valueOf(client.getRoomID()));
        roomIDComboBox.setPromptText(String.valueOf(client.getRoomID()));
        CCCDTextField.setText(client.getCCCD());
        phoneTextField.setText(client.getPhone());
        addressTextField.setText(client.getAddress());
    }
    @FXML
    private void closePopup() {
        addWindow.setVisible(false);
        editWindow.setVisible(false);
        mainWindow.setDisable(false);
        mainWindow.setEffect(null);
    }

    @FXML
    private void addClient() throws SQLException {
        Client newClient = new Client();
        newClient.setName(nameAddTextField.getText());
        newClient.setRoomID(Integer.parseInt(roomIDAddComboBox.getValue()));
        newClient.setCCCD(cccdAddTextField.getText());
        newClient.setPhone(phoneAddTextField.getText());
        newClient.setAddress(addressAddTextField.getText());
        clientList.add(newClient);
        newClient.addClient();

        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String updateQuery = "UPDATE Room SET Status = 'Used' WHERE ID = " + newClient.getRoomID() + "";

        Statement statement = connectDB.createStatement();
        statement.executeUpdate(updateQuery);
        roomList.remove(String.valueOf(newClient.getRoomID()));

        AnchorPane pane = createPane(newClient);
        flowPane.getChildren().add(pane);

        addFrame(newClient);
        closePopup();
    }
    @FXML
    private void saveChanges() throws SQLException {
        Client updateClient = new Client();
        updateClient.setClientID(client.getClientID());
        updateClient.setRoomID(Integer.parseInt(roomIDComboBox.getValue()));
        updateClient.setName(nameTextField.getText());
        updateClient.setCCCD(CCCDTextField.getText());
        updateClient.setPhone(phoneTextField.getText());
        updateClient.setAddress(addressTextField.getText());

        if (updateClient.getRoomID() != client.getRoomID()) {
            DatabaseConnection catConn = new DatabaseConnection();
            Connection connectDB = catConn.getConnection();

            String updateQuery = "UPDATE Room SET Status = 'Available' WHERE ID = " + client.getRoomID() + "";

            Statement statement = connectDB.createStatement();
            statement.executeUpdate(updateQuery);
            updateQuery = "UPDATE Room SET Status = 'Used' WHERE ID = " + updateClient.getRoomID() + "";
            statement.executeUpdate(updateQuery);
        }

        for (int i = 0; i < clientList.size(); i++) {
            if (clientList.get(i).equals(client)) {
                clientList.set(i, updateClient);
                updateClient.updateClient();

                // Có vấn đề
                AnchorPane pane = createPane(updateClient);
                flowPane.getChildren().set(i, pane);

                break;
            }
        }

        closePopup();
    }

    @FXML
    public void deleteClient() throws SQLException {
        client.deleteClient();
        for (int i = 0; i < clientList.size(); i++) {
            if (clientList.get(i).equals(client)) {
                clientList.remove(client);
                flowPane.getChildren().remove(i);
                break;
            }
        }

        DatabaseConnection catConn = new DatabaseConnection();
        Connection connectDB = catConn.getConnection();

        String updateQuery = "UPDATE Room SET Status = 'Available' WHERE ID = " + client.getRoomID() + "";

        Statement statement = connectDB.createStatement();
        statement.executeUpdate(updateQuery);

        closePopup();
    }

}
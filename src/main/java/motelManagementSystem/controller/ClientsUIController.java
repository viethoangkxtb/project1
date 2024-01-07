package motelManagementSystem.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.BoxBlur;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import motelManagementSystem.App;
import motelManagementSystem.classes.Client;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ClientsUIController implements Initializable {
    private ObservableList<Client> clientList;
    private ObservableList<String> roomList;
    private List<AnchorPane> frameList = new ArrayList<>();
    @FXML
    private VBox allClientsBox;
    private List<HBox> tripleFrameList = new ArrayList<>();
    private Client client;
    private String room;
    @FXML
    private AnchorPane mainWindow;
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
    private TextField roomIDTextField;

    @FXML
    public void switchToHome() throws IOException {
        App.setRoot("homeUI");
    }
    @FXML
    public void switchToManage() throws IOException {
        App.setRoot("manageUI");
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
        clientList = FXCollections.observableArrayList();
        roomList = FXCollections.observableArrayList();

        //getDataList();

        for (int i = 0; i < clientList.size(); i++) {
            addFrame(clientList.get(i), roomList.get(i));
        }
    }

    /*private void getDataList() {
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
                newClient.setEmail(rs.getString("Email"));
                newClient.setPhoneNumber(rs.getString("PhoneNumber"));
                newClient.setDepartment(rs.getNString("Department"));
                clientList.add(newClient);
            }
        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }*/

    private void addFrame(Client client, String room) {
        int i = frameList.size();
        if (i % 3 == 0) {
            HBox hBox = new HBox();
            hBox.setPrefHeight(270.4);
            hBox.setSpacing(46);
            allClientsBox.getChildren().add(hBox);
            tripleFrameList.add(hBox);
        }

        AnchorPane pane = createPane(client, room);

        int j = tripleFrameList.size() - 1;
        tripleFrameList.get(j).getChildren().add(pane);
        frameList.add(pane);
    }

    private AnchorPane createPane(Client client, String room) {
        AnchorPane pane = new AnchorPane();
        pane.setPrefWidth(316);
        pane.setPrefHeight(270.4);

        Label nameLabel = new Label(client.getName());
        nameLabel.setPrefSize(224, 27.2);
        nameLabel.setFont(Font.font(24));
        nameLabel.setTextFill(Paint.valueOf("black"));
        nameLabel.setPadding(new Insets(-10, 0, -10, 0));

        Label roomLabel = new Label(room);
        roomLabel.setPrefSize(161.6, 21.6);
        roomLabel.setFont(Font.font(20));
        roomLabel.setTextFill(Paint.valueOf("black"));
        roomLabel.setPadding(new Insets(-10, 0, -10, 0));

        Button btn = new Button("Edit Client Profile");
        btn.setPrefSize(194.4, 30.4);
        btn.setFont(Font.font(14));
        btn.setTextFill(Paint.valueOf("black"));
        btn.setStyle("-fx-background-color: #CCCCCC;-fx-background-radius: 10; -fx-border-radius: 10;");
        btn.setOnAction(e -> {
            this.client = client;
            this.room = room;
            //openEditWindow();
        });

        pane.getChildren().addAll(nameLabel, roomLabel, btn);
        AnchorPane.setTopAnchor(nameLabel, 145.0);
        AnchorPane.setLeftAnchor(nameLabel, 27.0);
        AnchorPane.setTopAnchor(roomLabel, 184.0);
        AnchorPane.setLeftAnchor(roomLabel, 27.0);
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
        roomIDTextField.setText(null);
    }

    @FXML
    private void closePopup() {
        addWindow.setVisible(false);
        //editWindow.setVisible(false);
        mainWindow.setDisable(false);
        mainWindow.setEffect(null);
    }

    @FXML
    private void addClient() throws SQLException {
        Client newClient = new Client();
        String roomID = roomIDTextField.getText();
        newClient.setName(nameAddTextField.getText());
        newClient.setCCCD(cccdAddTextField.getText());
        newClient.setPhone(phoneAddTextField.getText());
        newClient.setAddress(addressAddTextField.getText());
        clientList.add(newClient);
        roomList.add(roomID);
        //newClient.addClient();
        addFrame(newClient, roomID);
        closePopup();
    }
}

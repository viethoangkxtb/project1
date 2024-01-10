package motelManagementSystem.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import motelManagementSystem.App;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class HomeUIController implements Initializable {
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
    private ScrollPane scrollPane;
    @FXML
    private Button saveButton;
    @FXML
    TextArea textArea = new TextArea();
    private static final String FILE_PATH = "saved_text.txt";

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        textArea.setText(loadTextFromFile());
        textArea.setStyle("-fx-font-size: 16;");
        textArea.setWrapText(true);
        saveButton.setOnAction(event -> saveTextToFile(textArea.getText()));
        scrollPane.setContent(textArea);
    }

    private String loadTextFromFile() {
        // Đọc nội dung từ tệp và trả về
        try {
            File file = new File(FILE_PATH);
            if (file.exists()) {
                return new String(java.nio.file.Files.readAllBytes(file.toPath()));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    private void saveTextToFile(String text) {
        // Ghi đoạn văn bản vào tệp
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write(text);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}

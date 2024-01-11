package motelManagementSystem.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import motelManagementSystem.App;

import java.io.IOException;

public class LoginUIController {
    @FXML
    private TextField accField;
    @FXML
    private PasswordField pwField;
    @FXML
    private Button signinButton;
    @FXML
    public void switchToHome() throws IOException {
        accField.getText();
        pwField.getText();
        App.setRoot("homeUI");
    }
//    @FXML
//    public void switchToHome() throws IOException {
//        String username = accField.getText();
//        String password = pwField.getText();
//
//        // Logic kiểm tra đăng nhập
//        if (isValidLogin(username, password)) {
//            App.setRoot("homeUI");
//        } else {
//            // Hiển thị thông báo lỗi nếu đăng nhập không thành công
//            showErrorAlert("Tên đăng nhập hoặc mật khẩu không đúng!");
//        }
//    }
//    // Phương thức kiểm tra đăng nhập
//    private boolean isValidLogin(String username, String password) {
//        if (!username.equals("Hoang.NV215384")) {
//            return false;
//        }
//        if (!password.equals("Project1")) {
//            return false;
//        }
//        return true;
//    }
//    // Phương thức hiển thị thông báo lỗi
//    private void showErrorAlert(String message) {
//        Alert alert = new Alert(Alert.AlertType.ERROR);
//        alert.setTitle("Lỗi Đăng nhập");
//        alert.setHeaderText(null);
//        alert.setContentText(message);
//        alert.showAndWait();
//    }
}

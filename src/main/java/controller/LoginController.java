package controller;

import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import c.model.Operator;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import s.service.OperatorService;

import java.sql.SQLException;

public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label messageLabel;

    private final OperatorService service = new OperatorService();

    @FXML
    private void handleLogin() {

        Operator loginRequest = new Operator(
                usernameField.getText().trim(),
                passwordField.getText()
        );
        try {
            Operator loggedInOperator = service.login(loginRequest);
            if (loggedInOperator != null) {
                messageLabel.setText("Login successful; welcome to the system! " + loggedInOperator.getUsername());

                passwordField.clear();

                //space for scene nav
            } else  {
                messageLabel.setText("Login failed; username or password is incorrect.");
                passwordField.clear();
            }
        }catch (SQLException e) {
            messageLabel.setText("Database error");
            e.printStackTrace();

            //scene nav
        }
    }
    @FXML
    private void handleRegistry() {
        messageLabel.setText("Open register page");

    }
}

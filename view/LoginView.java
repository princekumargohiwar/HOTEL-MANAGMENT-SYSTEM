package view;

import controller.LoginController;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {

    private VBox root;
    private LoginController controller = new LoginController();

    public LoginView(Stage stage) {
        root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding:40; -fx-background-color:white;");

        Label title = new Label("Login");
        title.setStyle("-fx-font-size:26px; -fx-font-weight:bold;");

        TextField username = new TextField();
        username.setPromptText("Username");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Label status = new Label();

        Button loginBtn = new Button("Login");

        Styles.styleTextField(username);
        Styles.stylePasswordField(password);
        Styles.styleButton(loginBtn);

        loginBtn.setOnAction(e -> {
            String result = controller.validateLogin(username.getText(), password.getText());
            if (result.equals("SUCCESS")) {
                status.setText("Login successful");
                DashboardView dashboard = new DashboardView(stage);
                stage.setScene(new Scene(dashboard.getView(), 1100, 700));
            } else {
                status.setText(result);
            }
        });

        root.getChildren().addAll(title, username, password, loginBtn, status);
    }

    public Parent getView() {
        return root;
    }
}
package view;

import controller.DashboardController;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class DashboardView {

    private BorderPane root;
    private DashboardController controller = new DashboardController();

    public DashboardView(javafx.stage.Stage stage) {
        root = new BorderPane();

        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color:#f4f4f4;");

        Label title = new Label("Admin Dashboard");
        title.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        Label contentTitle = new Label("Welcome");
        contentTitle.setStyle("-fx-font-size:24px;");

        VBox content = new VBox(20, contentTitle);
        content.setPadding(new Insets(30));

        Button customers = new Button("Customers");
        Button rooms = new Button("Rooms");
        Button reservations = new Button("Reservations");
        Button billing = new Button("Billing");
        Button logout = new Button("Logout");

        Styles.styleSidebar(customers);
        Styles.styleSidebar(rooms);
        Styles.styleSidebar(reservations);
        Styles.styleSidebar(billing);
        Styles.styleSidebar(logout);

        customers.setOnAction(e -> contentTitle.setText(controller.getSectionTitle("Customer Management")));
        rooms.setOnAction(e -> contentTitle.setText(controller.getSectionTitle("Room Management")));
        reservations.setOnAction(e -> contentTitle.setText(controller.getSectionTitle("Reservations")));
        billing.setOnAction(e -> contentTitle.setText(controller.getSectionTitle("Billing System")));
        logout.setOnAction(e -> {
            LoginView login = new LoginView(stage);
            stage.setScene(new javafx.scene.Scene(login.getView(), 900, 600));
        });

        sidebar.getChildren().addAll(title, customers, rooms, reservations, billing, logout);

        root.setLeft(sidebar);
        root.setCenter(content);
    }

    public Parent getView() {
        return root;
    }
}

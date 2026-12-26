import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CafeView {
    private VBox view;
    private CafeController controller;
    private CafeManager model;

    private Label messageLabel;
    
    // Feature: A dynamic list to hold standard services AND any future custom services!
    private ObservableList<String> dynamicServiceTypes;

    public CafeView(CafeController controller, CafeManager model) {
        this.controller = controller;
        this.model = model;
        
        // Initialize with standard types
        dynamicServiceTypes = FXCollections.observableArrayList(
            "GAMING", "BROWSING", "SCANNING", "PRINTING_BW", "PRINTING_COLOR", "FOOD"
        );

        createMainMenu();

        // Feature: "Pop 'welcome' first" when the app loads
        Platform.runLater(() -> {
            Alert welcomeAlert = new Alert(Alert.AlertType.INFORMATION);
            welcomeAlert.setTitle("Welcome");
            welcomeAlert.setHeaderText("TechZone Cafe System");
            welcomeAlert.setContentText("Welcome to the TechZone Cafe Management System!\n\nPlease select an option from the main menu.");
            welcomeAlert.showAndWait();
        });
    }

    public Parent asParent() {
        return view;
    }

    // Feature: The "Queue" of menu options
    private void createMainMenu() {
        Label title = new Label("TECHZONE CAFE - MAIN MENU");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button btnNewCategory = new Button("1. New Service Category");
        Button btnAddService = new Button("2. Add Service (Customer)");
        Button btnViewDetails = new Button("3. View Details");
        Button btnCheckout = new Button("4. Checkout Customer");
        Button btnExit = new Button("5. Exit System");

        // Make buttons uniform to look like a clean list/queue
        double btnWidth = 250;
        btnNewCategory.setPrefWidth(btnWidth);
        btnAddService.setPrefWidth(btnWidth);
        btnViewDetails.setPrefWidth(btnWidth);
        btnCheckout.setPrefWidth(btnWidth);
        btnExit.setPrefWidth(btnWidth);

        messageLabel = new Label();
        messageLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");

        // Link buttons to their new popup windows
        btnNewCategory.setOnAction(e -> showAddCategoryDialog());
        btnAddService.setOnAction(e -> showAddServiceWindow());
        
        // View Details opens the table without the checkout button
        btnViewDetails.setOnAction(e -> showDashboardWindow(false));
        
        // Checkout opens the table WITH the checkout button enabled
        btnCheckout.setOnAction(e -> showDashboardWindow(true)); 

        btnExit.setOnAction(e -> {
            // Feature: "Exit then some valid msg"
            Alert exitAlert = new Alert(Alert.AlertType.INFORMATION);
            exitAlert.setTitle("Exit");
            exitAlert.setHeaderText(null);
            exitAlert.setContentText("Thank you for using TechZone Cafe System. Goodbye!");
            exitAlert.showAndWait();
            System.exit(0);
        });

        view = new VBox(20, title, btnNewCategory, btnAddService, btnViewDetails, btnCheckout, btnExit, messageLabel);
        view.setPadding(new Insets(40));
        view.setAlignment(Pos.CENTER);
    }

    // Feature: Add a new service type for the future
    private void showAddCategoryDialog() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("New Service Category");
        dialog.setHeaderText("Add a custom service type for future use");
        dialog.setContentText("Enter category name (e.g., VR GAMING):");

        dialog.showAndWait().ifPresent(name -> {
            if (!name.trim().isEmpty()) {
                // Adds it to the dropdown dynamically!
                dynamicServiceTypes.add(name.toUpperCase().trim());
                messageLabel.setStyle("-fx-text-fill: green;");
                messageLabel.setText("Success: '" + name.toUpperCase() + "' added to available services!");
            }
        });
    }

    // Combines View Details and Checkout into one smart window
    private void showDashboardWindow(boolean isCheckoutMode) {
        Stage dashboardStage = new Stage();
        dashboardStage.setTitle(isCheckoutMode ? "Checkout Customer" : "Active Customers Details");

        TableView<CafeService> table = new TableView<>();
        
        TableColumn<CafeService, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("serviceID"));
        idCol.setPrefWidth(70); 

        TableColumn<CafeService, String> nameCol = new TableColumn<>("Customer");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        nameCol.setPrefWidth(130); 

        TableColumn<CafeService, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeCol.setPrefWidth(120); 

        TableColumn<CafeService, String> summaryCol = new TableColumn<>("Details");
        summaryCol.setCellValueFactory(new PropertyValueFactory<>("summary"));
        summaryCol.setPrefWidth(240); 

        table.getColumns().addAll(idCol, nameCol, typeCol, summaryCol);
        table.setItems(model.getServices());

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().add(table);

        if (isCheckoutMode) {
            Button btnProcessCheckout = new Button("Process Checkout for Selected");
            btnProcessCheckout.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold;");
            
            Label checkoutMsg = new Label();
            
            btnProcessCheckout.setOnAction(e -> {
                CafeService selected = table.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    showReceiptWindow(selected);
                    dashboardStage.close(); 
                } else {
                    checkoutMsg.setStyle("-fx-text-fill: red;");
                    checkoutMsg.setText("Please select a customer from the table first!");
                }
            });
            layout.getChildren().addAll(btnProcessCheckout, checkoutMsg);
        } else {
            Button btnClose = new Button("Close View");
            btnClose.setOnAction(e -> dashboardStage.close());
            layout.getChildren().add(btnClose);
        }

        Scene scene = new Scene(layout, 600, 400);
        dashboardStage.setScene(scene);
        dashboardStage.show();
    }

    private void showReceiptWindow(CafeService selected) {
        Stage receiptStage = new Stage();
        receiptStage.setTitle("Customer Receipt");

        Label header = new Label("TECHZONE CAFE\nOfficial Receipt");
        header.setStyle("-fx-font-weight: bold; -fx-text-alignment: center; -fx-font-size: 16px;");
        header.setAlignment(Pos.CENTER);

        String receiptString = String.format(
            "------------------------------------\n" +
            "%-15s %s\n" +
            "%-15s %s\n" +
            "%-15s %s\n" +
            "%-15s %s\n" +
            "------------------------------------\n" +
            "%-15s $%.2f\n" +
            "------------------------------------\n" +
            "      Thank you for visiting!       ",
            "Service ID:", selected.getServiceID(),
            "Customer:", selected.getCustomerName(),
            "Service:", selected.getType(),
            "Details:", selected.getSummary(),
            "TOTAL DUE:", selected.calculateCost()
        );

        Label receiptDetails = new Label(receiptString);
        receiptDetails.setStyle("-fx-font-family: monospace; -fx-font-size: 14px;");
        receiptDetails.setWrapText(true); 

        Button confirmBtn = new Button("Complete Checkout & Close");
        confirmBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        
        confirmBtn.setOnAction(e -> {
            try {
                controller.checkoutService(selected.getServiceID());
                messageLabel.setStyle("-fx-text-fill: green;");
                messageLabel.setText("Checkout complete for: " + selected.getCustomerName());
                receiptStage.close();
            } catch (Exception ex) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText(ex.getMessage());
                receiptStage.close();
            }
        });

        VBox layout = new VBox(15, header, receiptDetails, confirmBtn);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 2px;");

        Scene scene = new Scene(layout, 360, 420);
        receiptStage.setScene(scene);
        receiptStage.show();
    }

    private void showAddServiceWindow() {
        Stage popup = new Stage();
        popup.setTitle("Add New Service");

        Label header = new Label("Enter Service Details");
        header.setStyle("-fx-font-weight: bold;");

        // The Dropdown now reads from our dynamic list!
        ComboBox<String> typeBox = new ComboBox<>(dynamicServiceTypes);
        typeBox.setPromptText("Select Type");

        TextField idField = new TextField();
        idField.setPromptText("Service ID");

        TextField nameField = new TextField();
        nameField.setPromptText("Customer Name");

        TextField qtyField = new TextField();
        qtyField.setPromptText("Mins / Scans / Pages / Food Name");

        TextField priceField = new TextField();
        priceField.setPromptText("Food Price (Leave blank if not food)");

        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");

        Button submitBtn = new Button("Submit");
        Button cancelBtn = new Button("Cancel");

        submitBtn.setOnAction(e -> {
            try {
                if (typeBox.getValue() == null) {
                    throw new IllegalArgumentException("Please select a service type!");
                }
                
                String selectedType = typeBox.getValue();
                String customerName = nameField.getText();
                
                if (selectedType.equals("SCANNING")) {
                    controller.addScanningJob(idField.getText(), customerName, qtyField.getText());
                } else if (selectedType.equals("PRINTING_BW")) {
                    controller.addPrintJob(idField.getText(), customerName, qtyField.getText(), false);
                } else if (selectedType.equals("PRINTING_COLOR")) {
                    controller.addPrintJob(idField.getText(), customerName, qtyField.getText(), true);
                } else if (selectedType.equals("FOOD")) {
                    controller.addFoodOrder(idField.getText(), customerName, qtyField.getText(), priceField.getText());
                } else if (selectedType.equals("GAMING") || selectedType.equals("BROWSING")) {
                    controller.addComputerSession(idField.getText(), customerName, selectedType, qtyField.getText());
                } else {
                    // Feature: Fallback for custom future services! Maps them safely so it doesn't crash the system.
                    controller.addComputerSession(idField.getText(), customerName + " [" + selectedType + "]", "BROWSING", qtyField.getText());
                }
                
                messageLabel.setText("Successfully added " + customerName + " to the system!");
                popup.close();
            } catch (Exception ex) {
                errorLabel.setText(ex.getMessage());
            }
        });

        cancelBtn.setOnAction(e -> popup.close());

        HBox formButtons = new HBox(10, submitBtn, cancelBtn);
        formButtons.setAlignment(Pos.CENTER);

        VBox popupLayout = new VBox(15, header, typeBox, idField, nameField, qtyField, priceField, formButtons, errorLabel);
        popupLayout.setPadding(new Insets(20));
        popupLayout.setAlignment(Pos.CENTER);

        Scene popupScene = new Scene(popupLayout, 300, 400);
        popup.setScene(popupScene);
        popup.show();
    }
}
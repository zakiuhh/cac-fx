/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package cashandcarrygui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
import java.util.List;

/**
 *
 * @author Ufaq-009, Mojiz-044, Zaki-048
 */

public class CashAndCarryGUI extends Application {
    private Stage primaryStage;
    private String currentUsername = "";
    private String currentRole = "";
    private List<Product> inventory = new java.util.ArrayList<>();
    private List<CartItem> cart = new java.util.ArrayList<>();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        // Initialize inventory with some products
        inventory.add(new Product("P101", "Sugar (1kg)", 150.0, 10));
        inventory.add(new Product("P102", "Flour (10kg)", 1100.0, 5));
        inventory.add(new Product("P103", "Cooking Oil (1L)", 550.0, 0));
        showLoginScreen();
    }

    private void showLoginScreen() {
        Label welcomeLabel = new Label("Welcome to Punjab Cash & Carry");
        Label roleLabel = new Label("Select Role:");
        Button adminButton = new Button("Admin");
        Button cashierButton = new Button("Cashier");
        Label usernameLabel = new Label("Enter Username:");
        TextField usernameField = new TextField();
        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");

        adminButton.setOnAction(e -> {
            String uname = usernameField.getText().trim();
            if (uname.isEmpty()) {
                errorLabel.setText("Username required!");
                return;
            }
            currentUsername = uname;
            currentRole = "Admin";
            showAdminMenu();
        });
        cashierButton.setOnAction(e -> {
            String uname = usernameField.getText().trim();
            if (uname.isEmpty()) {
                errorLabel.setText("Username required!");
                return;
            }
            currentUsername = uname;
            currentRole = "Cashier";
            showCashierMenu();
        });

        HBox roleButtons = new HBox(10, adminButton, cashierButton);roleButtons.setStyle("-fx-alignment: center;");VBox vbox = new VBox(10, welcomeLabel, usernameLabel, usernameField, roleLabel, roleButtons, errorLabel);
        vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
        Scene scene = new Scene(vbox, 350, 320);
        primaryStage.setTitle("Punjab Cash & Carry");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showAdminMenu() {
        Label label = new Label("Admin Menu");
        Button viewInventoryBtn = new Button("View Inventory");
        Button restockBtn = new Button("Restock Product");
        Button addProductBtn = new Button("Add New Product");
        Button deleteProductBtn = new Button("Delete Product");
        Button logoutBtn = new Button("Logout");

        viewInventoryBtn.setOnAction(e -> showInventoryScreen(true));
        restockBtn.setOnAction(e -> showRestockScreen());
        addProductBtn.setOnAction(e -> showAddProductScreen());
        deleteProductBtn.setOnAction(e -> showDeleteProductScreen());
        logoutBtn.setOnAction(e -> showLoginScreen());

        VBox vbox = new VBox(10, label, viewInventoryBtn, restockBtn, addProductBtn, deleteProductBtn, logoutBtn);
        vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
        Scene scene = new Scene(vbox, 350, 300);
        primaryStage.setScene(scene);
    }

    private void showInventoryScreen(boolean backToAdmin) {
        Label label = new Label("--- Current Store Inventory & Stock Details ---");
        javafx.scene.control.ListView<String> listView = new javafx.scene.control.ListView<>();
        for (Product p : inventory) {
            String stockStatus = (p.getStockQuantity() > 0) ? (p.getStockQuantity() + " units") : "[OUT OF STOCK]";
            listView.getItems().add("ID: " + p.getProductId() + " | Name: " + p.getName() + " | Price: Rs. " + p.getPrice() + " | Stock: " + stockStatus);
        }
        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> {
            if (backToAdmin) showAdminMenu(); else showCashierMenu();
        });
        VBox vbox = new VBox(10, label, listView, backBtn);
        vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
        Scene scene = new Scene(vbox, 500, 350);
        primaryStage.setScene(scene);
    }

    private void showRestockScreen() {
        Label label = new Label("Restock Product");
        Label idLabel = new Label("Enter Product ID to Restock:");
        TextField idField = new TextField();
        Label qtyLabel = new Label("Enter quantity to add:");
        TextField qtyField = new TextField();
        Label msgLabel = new Label();
        Button restockBtn = new Button("Restock");
        Button backBtn = new Button("Back");
        restockBtn.setOnAction(e -> {
            String id = idField.getText().trim();
            String qtyStr = qtyField.getText().trim();
            try {
                int qty = Integer.parseInt(qtyStr);
                boolean found = false;
                for (Product p : inventory) {
                    if (p.getProductId().equalsIgnoreCase(id)) {
                        found = true;
                        if (qty < 0) {
                            msgLabel.setText("Quantity cannot be negative!");
                            return;
                        }
                        p.setStockQuantity(p.getStockQuantity() + qty);
                        msgLabel.setText("Stock successfully re-entered! New Quantity: " + p.getStockQuantity());
                        return;
                    }
                }
                if (!found) msgLabel.setText("Product ID not found in inventory.");
            } catch (NumberFormatException ex) {
                msgLabel.setText("Invalid quantity!");
            }
        });
        backBtn.setOnAction(e -> showAdminMenu());
        VBox vbox = new VBox(10, label, idLabel, idField, qtyLabel, qtyField, restockBtn, msgLabel, backBtn);
        vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
        Scene scene = new Scene(vbox, 400, 350);
        primaryStage.setScene(scene);
    }

    private void showAddProductScreen() {
        Label label = new Label("Add New Product");
        Label idLabel = new Label("Enter New Product ID (e.g., P104):");
        TextField idField = new TextField();
        Label nameLabel = new Label("Enter Product Name:");
        TextField nameField = new TextField();
        Label priceLabel = new Label("Enter Price (Rs.):");
        TextField priceField = new TextField();
        Label qtyLabel = new Label("Enter Initial Stock Quantity:");
        TextField qtyField = new TextField();
        Label msgLabel = new Label();
        Button addBtn = new Button("Add Product");
        Button backBtn = new Button("Back");
        addBtn.setOnAction(e -> {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String priceStr = priceField.getText().trim();
            String qtyStr = qtyField.getText().trim();
            if (id.isEmpty() || name.isEmpty() || priceStr.isEmpty() || qtyStr.isEmpty()) {
                msgLabel.setText("All fields required!");
                return;
            }
            for (Product p : inventory) {
                if (p.getProductId().equalsIgnoreCase(id)) {
                    msgLabel.setText("Product ID already exists! Cannot add duplicate.");
                    return;
                }
            }
            try {
                double price = Double.parseDouble(priceStr);
                int qty = Integer.parseInt(qtyStr);
                if (price < 0 || qty < 0) {
                    msgLabel.setText("Price and quantity cannot be negative!");
                    return;
                }
                inventory.add(new Product(id, name, price, qty));
                msgLabel.setText("Product successfully added to store inventory!");
            } catch (NumberFormatException ex) {
                msgLabel.setText("Invalid price or quantity!");
            }
        });
        backBtn.setOnAction(e -> showAdminMenu());
        VBox vbox = new VBox(10, label, idLabel, idField, nameLabel, nameField, priceLabel, priceField, qtyLabel, qtyField, addBtn, msgLabel, backBtn);
        vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
        Scene scene = new Scene(vbox, 400, 500);
        primaryStage.setScene(scene);
    }

    private void showDeleteProductScreen() {
        Label label = new Label("Delete Product");

        javafx.scene.control.ListView<String> listView = new javafx.scene.control.ListView<>();
        for (Product p : inventory) {
            String stockStatus = (p.getStockQuantity() > 0) ? (p.getStockQuantity() + " units") : "[OUT OF STOCK]";
            listView.getItems().add("ID: " + p.getProductId() + " | Name: " + p.getName() + " | Price: Rs. " + p.getPrice() + " | Stock: " + stockStatus);
        }

        Label idLabel = new Label("Enter Product ID to delete from store:");
        TextField idField = new TextField();
        Label msgLabel = new Label();
        Button deleteBtn = new Button("Delete Product");
        Button backBtn = new Button("Back");

        deleteBtn.setOnAction(e -> {
            String id = idField.getText().trim();
            boolean removed = false;
            for (int i = 0; i < inventory.size(); i++) {
                Product p = inventory.get(i);
                if (p.getProductId().equalsIgnoreCase(id)) {
                    inventory.remove(i);
                    removed = true;
                    break;
                }
            }
            if (removed) {
                msgLabel.setText("Product successfully deleted from inventory.");
                // Also update the list view
                listView.getItems().clear();
                for (Product p : inventory) {
                    String stockStatus = (p.getStockQuantity() > 0) ? (p.getStockQuantity() + " units") : "[OUT OF STOCK]";
                    listView.getItems().add("ID: " + p.getProductId() + " | Name: " + p.getName() + " | Price: Rs. " + p.getPrice() + " | Stock: " + stockStatus);
                }
            } else {
                msgLabel.setText("Product ID not found.");
            }
        });

        backBtn.setOnAction(e -> showAdminMenu());

        VBox vbox = new VBox(10, label, listView, idLabel, idField, deleteBtn, msgLabel, backBtn);
        vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
        Scene scene = new Scene(vbox, 500, 400);
        primaryStage.setScene(scene);
    }


    private void showCashierMenu() {
        Label label = new Label("Cashier Menu");
        Button viewInventoryBtn = new Button("View Inventory");
        Button billingBtn = new Button("Process Billing");
        Button logoutBtn = new Button("Logout");

        viewInventoryBtn.setOnAction(e -> showInventoryScreen(false));
        billingBtn.setOnAction(e -> showBillingScreen());
        logoutBtn.setOnAction(e -> showLoginScreen());

        VBox vbox = new VBox(10, label, viewInventoryBtn, billingBtn, logoutBtn);
        vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
        Scene scene = new Scene(vbox, 350, 220);
        primaryStage.setScene(scene);
    }

    private void showBillingScreen() {
        cart.clear();
        Label label = new Label("--- Billing Counter ---");
        javafx.scene.control.ListView<String> listView = new javafx.scene.control.ListView<>();
        for (Product p : inventory) {
            String stockStatus = (p.getStockQuantity() > 0) ? (p.getStockQuantity() + " units") : "[OUT OF STOCK]";
            listView.getItems().add("ID: " + p.getProductId() + " | Name: " + p.getName() + " | Price: Rs. " + p.getPrice() + " | Stock: " + stockStatus);
        }
        Label idLabel = new Label("Enter Product ID to buy (or type 'done' to checkout):");
        TextField idField = new TextField();
        Label qtyLabel = new Label("Enter required quantity:");
        TextField qtyField = new TextField();
        Label msgLabel = new Label();
        Button addBtn = new Button("Add to Cart");
        Button checkoutBtn = new Button("Checkout");
        Button backBtn = new Button("Back");
        javafx.scene.control.ListView<String> cartView = new javafx.scene.control.ListView<>();
        addBtn.setOnAction(e -> {
            String id = idField.getText().trim();
            String qtyStr = qtyField.getText().trim();
            if (id.equalsIgnoreCase("done")) {
                showReceiptScreen();
                return;
            }
            Product selectedProduct = null;
            for (Product p : inventory) {
                if (p.getProductId().equalsIgnoreCase(id)) {
                    selectedProduct = p;
                    break;
                }
            }
            if (selectedProduct == null) {
                msgLabel.setText("Invalid Product ID. Try again.");
                return;
            }
            int alreadyInCart = 0;
            CartItem existingCartItem = null;
            for (CartItem item : cart) {
                if (item.getProduct().getProductId().equalsIgnoreCase(selectedProduct.getProductId())) {
                    alreadyInCart = item.getQuantity();
                    existingCartItem = item;
                    break;
                }
            }
            if (selectedProduct.getStockQuantity() - alreadyInCart <= 0) {
                msgLabel.setText("Item is OUT OF STOCK! Cannot purchase.");
                return;
            }
            try {
                int qty = Integer.parseInt(qtyStr);
                if (qty <= 0) {
                    msgLabel.setText("Quantity must be greater than zero!");
                    return;
                }
                if (qty + alreadyInCart > selectedProduct.getStockQuantity()) {
                    msgLabel.setText("Not enough stock! Only " + (selectedProduct.getStockQuantity() - alreadyInCart) + " left.");
                    return;
                }
                if (existingCartItem != null) {
                    existingCartItem.setQuantity(existingCartItem.getQuantity() + qty);
                } else {
                    cart.add(new CartItem(selectedProduct, qty));
                }
                double currentSubtotal = selectedProduct.getPrice() * qty;
                msgLabel.setText("Added to cart --> " + selectedProduct.getName() + " (Qty: " + qty + ") = Rs. " + currentSubtotal);
                // Update cart view
                cartView.getItems().clear();
                for (CartItem item : cart) {
                    cartView.getItems().add(item.getProduct().getName() + " (Qty: " + item.getQuantity() + ") = Rs. " + item.getSubtotal());
                }
            } catch (NumberFormatException ex) {
                msgLabel.setText("Invalid quantity!");
            }
        });
        checkoutBtn.setOnAction(e -> showReceiptScreen());
        backBtn.setOnAction(e -> showCashierMenu());
        VBox vbox = new VBox(10, label, listView, idLabel, idField, qtyLabel, qtyField, addBtn, msgLabel, new Label("Cart Items:"), cartView, checkoutBtn, backBtn);
        vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
        Scene scene = new Scene(vbox, 500, 600);
        primaryStage.setScene(scene);
    }

    private void showReceiptScreen() {
        if (cart.isEmpty()) {
            showCashierMenu();
            return;
        }
        double grandTotal = 0.0;
        java.util.List<String> receiptLines = new java.util.ArrayList<>();
        for (CartItem item : cart) {
            Product p = item.getProduct();
            int qtyBought = item.getQuantity();
            // Deduct stock
            p.setStockQuantity(p.getStockQuantity() - qtyBought);
            double subtotal = item.getSubtotal();
            grandTotal += subtotal;
            String line = p.getName() + " (Qty: " + qtyBought + ") = Rs. " + subtotal;
            receiptLines.add(line);
        }
        Label label = new Label("PUNJAB CASH & CARRY RECEIPT");
        Label dateLabel = new Label("Date/Time: " + java.time.LocalDateTime.now());
        javafx.scene.control.ListView<String> receiptView = new javafx.scene.control.ListView<>();
        for (String line : receiptLines) {
            receiptView.getItems().add("* " + line);
        }
        Label totalLabel = new Label("GRAND TOTAL AMOUNT: Rs. " + grandTotal);
        Label savedLabel = new Label("[System]: Receipt successfully saved to da-receipt.txt");
        Button doneBtn = new Button("Done");
        doneBtn.setOnAction(e -> showCashierMenu());
        VBox vbox = new VBox(10, label, dateLabel, receiptView, totalLabel, savedLabel, doneBtn);
        vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
        Scene scene = new Scene(vbox, 500, 400);
        primaryStage.setScene(scene);
    }
}

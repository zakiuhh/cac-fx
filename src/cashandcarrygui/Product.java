/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cashandcarrygui;

/**
 *
 * @author Ufaq-009, Mojiz-044, Zaki-048
 */

public class Product implements Displayable {
    private String productId;
    private String name;
    private double price;
    private int stockQuantity;

    // Yahan Constructor Chaining horahee hae
    public Product(String productId, String name, double price) {
        this(productId, name, price, 0);
    }
    
    public Product(String name, double price) {
        this("N/A", name, price);
    }

    public Product(String productId, String name, double price, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    //Sb priv Variables kay getters setters
    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }

    public void setStockQuantity(int stockQuantity) { 
        this.stockQuantity = stockQuantity; 
    }

    //overriding the methods of interface
    @Override
    public String getDisplayText() {
        String stockStatus = (stockQuantity > 0) ? (stockQuantity + " units") : "[OUT OF STOCK]";
        return "ID: " + productId + " | Name: " + name + " | Price: Rs. " + price + " | Stock: " + stockStatus;
    }

    @Override
    public void displayInfo() {
        System.out.println(getDisplayText());
    }
}
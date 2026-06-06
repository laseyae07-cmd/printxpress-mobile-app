package com.st20338788.printxpress.models;

public class Order {
    private int id;
    private String productName;
    private int quantity;
    private String size;
    private String paperType;
    private String deliveryOption;
    private String status;
    private double totalAmount;

    public Order(int id, String productName, int quantity, String size, String paperType,
                 String deliveryOption, String status, double totalAmount) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.size = size;
        this.paperType = paperType;
        this.deliveryOption = deliveryOption;
        this.status = status;
        this.totalAmount = totalAmount;
    }

    public int getId() { return id; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public String getSize() { return size; }
    public String getPaperType() { return paperType; }
    public String getDeliveryOption() { return deliveryOption; }
    public String getStatus() { return status; }
    public double getTotalAmount() { return totalAmount; }
}

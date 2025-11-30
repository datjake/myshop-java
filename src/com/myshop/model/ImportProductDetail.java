package com.myshop.model;

public class ImportProductDetail {
    private String id;
    private Product product;
    private int quantity;
    private float importPrice;

    public ImportProductDetail(String id, Product product, int quantity, float importPrice) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
        this.importPrice = importPrice;
    }

    public ImportProductDetail(Product product, int quantity, float importPrice) {
        this.product = product;
        this.quantity = quantity;
        this.importPrice = importPrice;
    }

    // Constructor dùng trong GUI
    public ImportProductDetail(ImportBill bill, Product product, float price, int qty) {
        this.product = product;
        this.quantity = qty;
        this.importPrice = price;
        this.id = "IPD" + System.currentTimeMillis(); // tạo id tạm
    }

    public String getId() { return id; }
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public float getImportPrice() { return importPrice; }

    public float getTotal() { return importPrice * quantity; }
}

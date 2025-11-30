package com.myshop.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;

public class ImportBill {
    private int id;
    private Supplier supplier;
    private User employee;
    private Date date;
    private List<ImportProductDetail> importProductDetail;
    private float total;

    public ImportBill(int id, Supplier supplier, User employee) {
        this.id = id;
        this.supplier = supplier;
        this.employee = employee;
        this.date = new Date();
        this.importProductDetail = new ArrayList<>();
        this.total = 0f;
    }

    public ImportBill() {
        this.importProductDetail = new ArrayList<>();
        this.date = new Date();
        this.total = 0f;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Supplier getSupplier() { return supplier; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }

    public User getEmployee() { return employee; }
    public void setEmployee(User employee) { this.employee = employee; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public List<ImportProductDetail> getImportProductDetail() { return importProductDetail; }
    public void setImportProductDetail(List<ImportProductDetail> importProductDetail) {
        this.importProductDetail = importProductDetail;
    }

    public void addImportProductDetail(ImportProductDetail d) {
        importProductDetail.add(d);
        calculateTotal();
    }

    public float getTotalPrice() { return total; }

    public void calculateTotal() {
        total = 0f;
        for (ImportProductDetail d : importProductDetail) {
            total += d.getTotal();
        }
    }

    public String toPrintableString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        StringBuilder sb = new StringBuilder();
        sb.append("Import Bill: ").append(id).append("\n");
        sb.append("Date: ").append(sdf.format(date)).append("\n");
        sb.append("Supplier: ").append(supplier.getName()).append("\n");
        sb.append("Employee: ").append(employee.getUsername()).append("\n\n");
        sb.append(String.format("%-4s %-25s %-8s %-6s %-10s\n", "No", "Product", "Price", "Qty", "Total"));
        int i = 1;
        for (ImportProductDetail d : importProductDetail) {
            sb.append(String.format("%-4d %-25s %-8.2f %-6d %-10.2f\n",
                    i++, d.getProduct().getName(), d.getImportPrice(), d.getQuantity(), d.getTotal()));
        }
        sb.append("\nTotal: ").append(String.format("%.2f", total)).append("\n");
        return sb.toString();
    }

    public User getUser() { return employee; }
    public Iterable<ImportProductDetail> getDetails() { return importProductDetail; }
    public void setUser(User currentUser) { this.employee = currentUser; }

    
}

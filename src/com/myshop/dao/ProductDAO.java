package com.myshop.dao;

import com.myshop.model.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ProductDAO {
    private List<Product> products = new ArrayList<>();

    public ProductDAO() {
        products.add(new Product("P001", "Gạo", 10000f));
        products.add(new Product("P002", "Nước ngọt", 8000f));
        products.add(new Product("P003", "Bột giặt", 50000f));
    }

    public List<Product> searchProductByName(String namePart) {
        List<Product> res = new ArrayList<>();
        String q = namePart == null ? "" : namePart.toLowerCase();
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(q)) res.add(p);
        }
        return res;
    }

    public Product addProduct(String name, float price) {
        String id = "P" + UUID.randomUUID().toString().substring(0,4).toUpperCase();
        Product p = new Product(id, name, price);
        products.add(p);
        return p;
    }

    public List<Product> getAll() { return products; }
}

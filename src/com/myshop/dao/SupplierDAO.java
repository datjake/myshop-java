package com.myshop.dao;

import com.myshop.model.Supplier;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SupplierDAO {
    private List<Supplier> suppliers = new ArrayList<>();

    public SupplierDAO() {
        suppliers.add(new Supplier("S001", "Công ty Vân Nam", "HN", "0123", "abc@x", "Gian hàng A"));
        suppliers.add(new Supplier("S002", "Công ty Hải Anh", "HCM", "0987", "ncc@x", "Phân phối"));
    }

    public List<Supplier> searchSupplierByName(String namePart) {
        List<Supplier> res = new ArrayList<>();
        String q = namePart == null ? "" : namePart.toLowerCase();
        for (Supplier s : suppliers) {
            if (s.getName().toLowerCase().contains(q)) res.add(s);
        }
        return res;
    }

    public Supplier addSupplier(String name, String address, String phone, String email, String desc) {
        String id = "S" + UUID.randomUUID().toString().substring(0,4).toUpperCase();
        Supplier s = new Supplier(id, name, address, phone, email, desc);
        suppliers.add(s);
        return s;
    }

    public List<Supplier> getAll() { return suppliers; }
}

package com.myshop.model;

public class Supplier {
    private String id;
    private String name;
    private String address;
    private String phone;
    private String email;
    private String description;

    public Supplier(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public Supplier(String id, String name, String address, String phone, String email, String description) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return name + " (ID:" + id + ")";
    }
}

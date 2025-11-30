package com.myshop.view;

import com.myshop.dao.SupplierDAO;
import com.myshop.model.Supplier;
import javax.swing.*;
import java.util.List;

public class SearchSupplierByNameFrm {
    private SupplierDAO supplierDAO = new SupplierDAO();

    public Supplier search(String keyword) {
        List<Supplier> found = supplierDAO.searchSupplierByName(keyword);
        if (found.isEmpty()) return null;
        Supplier sel = (Supplier) JOptionPane.showInputDialog(null,
                "Chọn 1 NCC:", "Kết quả", JOptionPane.PLAIN_MESSAGE, null,
                found.toArray(), found.get(0));
        return sel;
    }
}

package com.myshop.view;

import com.myshop.dao.SupplierDAO;
import com.myshop.model.Supplier;
import javax.swing.*;

public class AddSupplierFrm {
    private SupplierDAO dao = new SupplierDAO();

    public Supplier showDialog() {
        JTextField fName = new JTextField();
        JTextField fAddr = new JTextField();
        JTextField fPhone = new JTextField();
        JTextField fEmail = new JTextField();
        JTextField fDesc = new JTextField();
        Object[] msg = {
            "Tên NCC:", fName,
            "Địa chỉ:", fAddr,
            "Điện thoại:", fPhone,
            "Email:", fEmail,
            "Ghi chú:", fDesc
        };

        int ok = JOptionPane.showConfirmDialog(null, msg, "Thêm NCC", JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) {
            if (fName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Tên NCC rỗng");
                return null;
            }
            return dao.addSupplier(
                fName.getText().trim(),
                fAddr.getText().trim(),
                fPhone.getText().trim(),
                fEmail.getText().trim(),
                fDesc.getText().trim()
            );
        }
        return null;
    }

    // Xóa UnsupportedOperationException
    void setVisible(boolean b) {
        // Không cần làm gì vì showDialog() đã hiển thị JOptionPane
    }
}

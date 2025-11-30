package com.myshop.view;

import com.myshop.dao.ProductDAO;
import com.myshop.model.Product;
import javax.swing.*;

public class AddProductFrm {
    private ProductDAO dao = new ProductDAO();

    public Product showDialog() {
        JTextField fName = new JTextField();
        JTextField fPrice = new JTextField();
        Object[] msg = {"Tên MH:", fName, "Giá bán (tham khảo):", fPrice};
        int ok = JOptionPane.showConfirmDialog(null, msg, "Thêm MH", JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) {
            if (fName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Tên rỗng");
                return null;
            }
            float price = 0f;
            try {
                price = Float.parseFloat(fPrice.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Giá không hợp lệ, mặc định là 0");
            }
            return dao.addProduct(fName.getText().trim(), price);
        }
        return null;
    }

    // Xóa UnsupportedOperationException, chỉ cần để trống nếu muốn
    void setVisible(boolean b) {
        // Không cần làm gì, vì showDialog() đã hiển thị JOptionPane
    }
}

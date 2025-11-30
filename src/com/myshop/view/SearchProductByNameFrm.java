package com.myshop.view;

import com.myshop.dao.ProductDAO;
import com.myshop.model.Product;
import javax.swing.*;
import java.util.List;

public class SearchProductByNameFrm {
    private ProductDAO dao = new ProductDAO();

    public Product search(String keyword) {
        List<Product> found = dao.searchProductByName(keyword);
        if (found.isEmpty()) return null;
        Product sel = (Product) JOptionPane.showInputDialog(null,
                "Chọn 1 MH:", "Kết quả", JOptionPane.PLAIN_MESSAGE, null,
                found.toArray(), found.get(0));
        return sel;
    }
}

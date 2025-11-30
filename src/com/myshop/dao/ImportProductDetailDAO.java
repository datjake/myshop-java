package com.myshop.dao;

import com.myshop.model.ImportProductDetail;
import java.util.ArrayList;
import java.util.List;

public class ImportProductDetailDAO {
    private List<ImportProductDetail> details = new ArrayList<>();

    // Thêm chi tiết sản phẩm vào danh sách
    public boolean addImportProductDetail(ImportProductDetail d) {
        return details.add(d);
    }

    // Lấy tất cả chi tiết
    public List<ImportProductDetail> getAll() {
        return details;
    }

    // GUI sẽ gọi phương thức này để lưu chi tiết
    public void addDetail(ImportProductDetail d) {
        details.add(d);
    }
}

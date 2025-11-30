package com.myshop.dao;

import com.myshop.model.ImportBill;
import com.myshop.model.Supplier;
import com.myshop.model.User;
import java.util.ArrayList;
import java.util.List;

public class ImportBillDAO {
    private List<ImportBill> bills = new ArrayList<>();
    private int nextId = 1; // ID tăng dần

    // Thêm hóa đơn vào danh sách
    public boolean addImportBill(ImportBill bill) {
        return bills.add(bill);
    }

    // Lấy tất cả hóa đơn
    public List<ImportBill> getAllBills() {
        return bills;
    }

    // Tạo hóa đơn mới
    public ImportBill createBill(User currentUser, Supplier selectedSupplier) {
        ImportBill bill = new ImportBill();
        bill.setId(nextId++); // tạo ID tự động
        bill.setUser(currentUser);
        bill.setSupplier(selectedSupplier);
      //  bill.setTotal(0); // ban đầu chưa có sản phẩm
        bills.add(bill); // lưu tạm vào danh sách
        return bill;
    }

    // Cập nhật hóa đơn (tạm thời chỉ cập nhật trong list)
    public void updateBill(ImportBill currentBill) {
        for (int i = 0; i < bills.size(); i++) {
            if (bills.get(i).getId() == currentBill.getId()) {
                bills.set(i, currentBill);
                return;
            }
        }
        // Nếu chưa có trong danh sách, thêm mới
        bills.add(currentBill);
    }
}

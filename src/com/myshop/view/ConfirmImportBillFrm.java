package com.myshop.view;

import com.myshop.model.ImportBill;
import javax.swing.*;

public class ConfirmImportBillFrm {

    private ImportBill bill;

    public ConfirmImportBillFrm(ImportBill currentBill) {
        this.bill = currentBill;
        showDialog();
    }

    private void showDialog() {
        JTextArea ta = new JTextArea(bill.toPrintableString());
        ta.setEditable(false);
        ta.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 12));
        JScrollPane sp = new JScrollPane(ta);
        sp.setPreferredSize(new java.awt.Dimension(600, 400));

        int ok = JOptionPane.showConfirmDialog(null, sp, "Xác nhận Hóa đơn: " + bill.getId(),
                JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) {
            JOptionPane.showMessageDialog(null, "Hóa đơn đã được xác nhận!");
        }
    }

    // Xóa UnsupportedOperationException
    void setVisible(boolean b) {
        // Không cần làm gì, showDialog() tự hiển thị JOptionPane
    }
}

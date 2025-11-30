package com.myshop.view;

import com.myshop.dao.*;
import com.myshop.model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ImportProductFrm extends JFrame {

    private SupplierDAO supplierDAO = new SupplierDAO();
    private ProductDAO productDAO = new ProductDAO();
    private ImportBillDAO importBillDAO = new ImportBillDAO();
    private ImportProductDetailDAO detailDAO = new ImportProductDetailDAO();
    private UserDAO userDAO = new UserDAO();

    private Supplier selectedSupplier = null;
    private ImportBill currentBill = null;
    private User currentUser = null;

    private JTextField txtSupplierSearch = new JTextField(20);
    private JLabel lblSupplier = new JLabel("Chưa chọn NCC");
    private JButton btnSearchSupplier = new JButton("Tìm NCC");
    private JButton btnAddSupplier = new JButton("Thêm NCC");

    private JTextField txtProductSearch = new JTextField(15);
    private JButton btnSearchProduct = new JButton("Tìm MH");
    private JButton btnAddProduct = new JButton("Thêm MH");

    private JTextField txtImportPrice = new JTextField(8);
    private JTextField txtQuantity = new JTextField(5);
    private JButton btnAddToList = new JButton("Thêm vào hóa đơn");

    private DefaultTableModel tableModel;
    private JTable table;

    private JButton btnCreateBill = new JButton("Tạo hóa đơn");
    private JButton btnSubmit = new JButton("Lưu hóa đơn");
    private JButton btnPrint = new JButton("In hóa đơn");
    private JButton btnReset = new JButton("Trở về");


    private List<ImportProductDetail> tmpDetails = new ArrayList<>();

    public ImportProductFrm() {
        super("Nhập hàng");
        currentUser = userDAO.checkLogin("nv1");
        initGUI();
        attachEvents();
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
    private void resetForm() {
    selectedSupplier = null;
    currentBill = null;
    tmpDetails.clear();

    lblSupplier.setText("Chưa chọn NCC");
    txtSupplierSearch.setText("");
    txtProductSearch.setText("");
    txtImportPrice.setText("");
    txtQuantity.setText("");
    tableModel.setRowCount(0);

    JOptionPane.showMessageDialog(this, "Đã trở về trạng thái ban đầu!");
}


    private void initGUI() {
        JPanel pSupplier = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pSupplier.setBorder(BorderFactory.createTitledBorder("Nhà cung cấp"));
        pSupplier.add(new JLabel("Tên NCC:"));
        pSupplier.add(txtSupplierSearch);
        pSupplier.add(btnSearchSupplier);
        pSupplier.add(btnAddSupplier);
        pSupplier.add(new JLabel("Đã chọn:"));
        pSupplier.add(lblSupplier);
        pSupplier.add(btnCreateBill);

        JPanel pProduct = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pProduct.setBorder(BorderFactory.createTitledBorder("Sản phẩm"));
        pProduct.add(new JLabel("Tên MH:"));
        pProduct.add(txtProductSearch);
        pProduct.add(btnSearchProduct);
        pProduct.add(btnAddProduct);
        pProduct.add(new JLabel("Đơn giá:"));
        pProduct.add(txtImportPrice);
        pProduct.add(new JLabel("SL:"));
        pProduct.add(txtQuantity);
        pProduct.add(btnAddToList);

        String[] cols = {"ID MH", "Tên MH", "Đơn giá nhập", "Số lượng", "Thành tiền"};
        tableModel = new DefaultTableModel(cols, 0);
        table = new JTable(tableModel);
        JScrollPane sp = new JScrollPane(table);

        JPanel pBottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pBottom.add(btnSubmit);
        pBottom.add(btnPrint);
        pBottom.add(btnReset);


        setLayout(new BorderLayout(5, 5));
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(pSupplier, BorderLayout.NORTH);
        topPanel.add(pProduct, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(sp, BorderLayout.CENTER);
        add(pBottom, BorderLayout.SOUTH);
    }

    private void attachEvents() {
        btnReset.addActionListener(e -> resetForm());


        btnSearchSupplier.addActionListener(e -> {
            SearchSupplierByNameFrm frm = new SearchSupplierByNameFrm();
            Supplier s = frm.search(txtSupplierSearch.getText().trim());
            if (s != null) {
                selectedSupplier = s;
                lblSupplier.setText(s.getName());
            }
        });

        btnAddSupplier.addActionListener(e -> {
            AddSupplierFrm frm = new AddSupplierFrm();
            Supplier s = frm.showDialog();
            if (s != null) {
                selectedSupplier = s;
                lblSupplier.setText(s.getName());
            }
        });

        btnCreateBill.addActionListener(e -> {
            if (selectedSupplier == null) {
                JOptionPane.showMessageDialog(this, "Chưa chọn NCC!");
                return;
            }
            currentBill = importBillDAO.createBill(currentUser, selectedSupplier);
            JOptionPane.showMessageDialog(this, "Đã tạo hóa đơn: " + currentBill.getId());
        });

        btnSearchProduct.addActionListener(e -> {
            SearchProductByNameFrm frm = new SearchProductByNameFrm();
            Product p = frm.search(txtProductSearch.getText().trim());
            if (p != null) txtProductSearch.setText(p.getName());
        });

        btnAddProduct.addActionListener(e -> {
            AddProductFrm frm = new AddProductFrm();
            Product p = frm.showDialog();
            if (p != null) txtProductSearch.setText(p.getName());
        });

        btnAddToList.addActionListener(e -> {
            if (currentBill == null) {
                JOptionPane.showMessageDialog(this, "Bạn phải tạo hóa đơn trước!");
                return;
            }

            Product p = productDAO.searchProductByName(txtProductSearch.getText().trim()).stream()
                    .findFirst().orElse(null);
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy sản phẩm!");
                return;
            }

            float price;
            int qty;
            try {
                price = Float.parseFloat(txtImportPrice.getText().trim());
                qty = Integer.parseInt(txtQuantity.getText().trim());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Số liệu không hợp lệ!");
                return;
            }

            ImportProductDetail d = new ImportProductDetail(currentBill, p, price, qty);
            currentBill.addImportProductDetail(d);
      
            tableModel.addRow(new Object[]{p.getId(), p.getName(), price, qty, d.getTotal()});
            JOptionPane.showMessageDialog(this, "Đã thêm vào danh sách!");
        });

        btnSubmit.addActionListener(e -> {
            if (currentBill == null) {
                JOptionPane.showMessageDialog(this, "Chưa có hóa đơn");
                return;
            }
            if (tmpDetails.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Danh sách mặt hàng trống!");
                return;
            }

            for (ImportProductDetail d : tmpDetails) {
                currentBill.addImportProductDetail(d);
                detailDAO.addDetail(d);
            }

            currentBill.calculateTotal();
            importBillDAO.updateBill(currentBill);
            tmpDetails.clear();
            tableModel.setRowCount(0);

            JOptionPane.showMessageDialog(this, "Lưu hóa đơn thành công!\nTổng tiền: " 
                                          + String.format("%.2f", currentBill.getTotalPrice()));
        });

        btnPrint.addActionListener(e -> {
            if (currentBill == null) {
                JOptionPane.showMessageDialog(this, "Chưa có hóa đơn");
                return;
            }
            JOptionPane.showMessageDialog(this, currentBill.toPrintableString());
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ImportProductFrm frm = new ImportProductFrm();
            frm.setVisible(true);
        });
    }
}

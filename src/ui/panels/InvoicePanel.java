/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.panels;

import dao.InvoiceDao;
import dao.PayoutDao;
import model.Invoice;
import model.Payout;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Date;
import java.util.List;

/**
 *
 * @author AhmajiST
 */
public class InvoicePanel extends JPanel {
    
    private JTable table;
    private DefaultTableModel model;
    private JComboBox<Payout> cbPayout;
    private JTextField txtNoInvoice;
    private JTextField txtSearch;
    private JTextArea txtNotes;
    private JLabel labelTotal;

    private int selectedId = -1;

    private final InvoiceDao invoiceDao = new InvoiceDao();
    private final PayoutDao payoutDao = new PayoutDao();
    
    
    public InvoicePanel(){

        initUI();
        loadPayout();
        loadInvoice();
        loadStatistic();

        
    }      
    // INIT UI
     private void initUI(){

        setBackground(new Color(30, 30, 30));

        setLayout(new MigLayout("wrap 1, fill, insets 20", "[grow]", "[]15[]15[grow]"));

        add(createCards(), "growx");
        add(createTopPanel(), "growx");
        add(createTablePanel(), "grow");
    }

    //CARDS
    private JPanel createCards(){

        JPanel panel = new JPanel(new GridLayout(1,3,15,15));

        panel.setOpaque(false);

        labelTotal = createCardLabel();

        panel.add(card("Total Invoice", labelTotal));

        return panel;
    }
    
    //Label
     private JLabel createCardLabel(){

        JLabel label = new JLabel("0");

        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD,26));

        return label;
    }
     
     //panel card
     private JPanel card(String title,JLabel value){

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(new Color(42,42,42));
        panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        JLabel labelTitle = new JLabel(title);
        labelTitle.setForeground(Color.GRAY);
        panel.add(labelTitle, BorderLayout.NORTH);
        panel.add(value, BorderLayout.CENTER);

        return panel;
    }
     
     // TOP PANEL
     private JPanel createTopPanel(){

        JPanel panel = new JPanel(new MigLayout("fillx, insets 0","[grow, fill]10[pref!]","[]"));

        panel.setOpaque(false);

        panel.add(createFormPanel(), "grow");
        panel.add(createSearchPanel(), "growy");

        return panel;
    }
     
     //Form Panel
     private JPanel createFormPanel(){

        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx, insets 15", "[120!][grow]",
                        "[]10[]10[]10[]20[]"));

        panel.setBackground(new Color(42,42,42));

        panel.setBorder(BorderFactory.createTitledBorder("Invoice Management"));

        cbPayout = new JComboBox<>();

        txtNoInvoice = new JTextField();
        txtNotes = new JTextArea(4, 20);
        
        JScrollPane scrollNotes = new JScrollPane(txtNotes);

        panel.add(new JLabel("Payout"));
        panel.add(cbPayout, "growx");

        panel.add(new JLabel("No Invoice"));
        panel.add(txtNoInvoice, "growx");

        panel.add(new JLabel("Notes"));
        panel.add(scrollNotes, "growx");

        JButton btnSave = createButton("Simpan", new Color(0, 120, 215));
        JButton btnUpdate = createButton("Update", new Color(255, 140, 0));
        JButton btnDelete = createButton("Delete", new Color(220, 53, 69));
        JButton btnClear = createButton("Clear", new Color(0, 100, 0));
        

        btnSave.addActionListener(e -> saveInvoice());
        btnUpdate.addActionListener(e -> updateInvoice());
        btnDelete.addActionListener(e -> deleteInvoice());
        btnClear.addActionListener(e -> clearForm());
        
        panel.add(btnSave, "split 4, growx");
        panel.add(btnUpdate, "growx");
        panel.add(btnDelete, "growx");
        panel.add(btnClear, "growx");

        return panel;
    }
     
     //Create Button
     private JButton createButton(String text,Color color) {

        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(100, 35));
        btn.setFont(new Font("Segoe UI",Font.BOLD,13));

        return btn;
    }

     //Search Panel
    private JPanel createSearchPanel(){

        JPanel panel = new JPanel(new MigLayout("wrap 1, fill"));

        panel.setBackground(new Color(42,42,42));
        panel.setBorder(BorderFactory.createTitledBorder("Pencarian"));

        txtSearch = new JTextField();

        txtSearch.addKeyListener(new java.awt.event.KeyAdapter(){
                    public void keyReleased(java.awt.event.KeyEvent e){
                        searchInvoice();
                    }
                }
        );

        panel.add(new JLabel("Cari Invoice"));
        panel.add(txtSearch, "growx");

        return panel;
    }
    
    // TABLE
    private JScrollPane createTablePanel(){

        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "No Invoice",
                        "Payout ID",
                        "Tanggal",
                        "Notes"
                },0
        );

        table = new JTable(model);

        table.setRowHeight(30);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable table,
                            Object value,
                            boolean isSelected,
                            boolean hasFocus,
                            int row,
                            int column
                    ){

                        Component compo =
                                super.getTableCellRendererComponent(
                                        table,
                                        value,
                                        isSelected,
                                        hasFocus,
                                        row,
                                        column
                                );

                        compo.setBackground(row % 2 == 0? new Color(45,45,45): new Color(35,35,35));

                        compo.setForeground(Color.WHITE);

                        return compo;
                    }
                }
        );
        
        table.getSelectionModel().addListSelectionListener(e -> {

                    int row = table.getSelectedRow();

                    if(row >= 0) {

                        selectedId = Integer.parseInt(model.getValueAt(row,0).toString());
                        txtNoInvoice.setText(model.getValueAt(row,1).toString());
                        txtNotes.setText(model.getValueAt(row,4).toString()
                        );
                    }
                });
        
        return new JScrollPane(table);
    }
    
    //Simpan Invoice
    private void saveInvoice() {

        try {

            Invoice invoice = new Invoice();

            invoice.setPayout((Payout) cbPayout.getSelectedItem());

            invoice.setNoInvoice(txtNoInvoice.getText());

            invoice.setInvoiceDate(new Date());

            invoice.setNotes(txtNotes.getText());

            boolean success = invoiceDao.simpanInvoice(invoice);

            if(success) {

                JOptionPane.showMessageDialog(this, "Invoice berhasil disimpan");

                loadInvoice();
                loadStatistic();
                clearForm();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    
    //Update Invoice
    private void updateInvoice() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu");

            return;
        }

        try {

            Invoice invoice = new Invoice();

            invoice.setId(selectedId);

            invoice.setPayout((Payout) cbPayout.getSelectedItem());

            invoice.setNoInvoice(txtNoInvoice.getText());

            invoice.setInvoiceDate(new Date());

            invoice.setNotes(txtNotes.getText());

            boolean success = invoiceDao.updateInvoice(invoice);

            if(success) {
                
                JOptionPane.showMessageDialog(this,"Invoice berhasil diupdate");

                loadInvoice();
                loadStatistic();
                clearForm();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    
    //Delete Invoice
    private void deleteInvoice() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu");

            return;
        }

        int confirm =JOptionPane.showConfirmDialog(this, "Yakin hapus invoice?", "Konfirmasi", JOptionPane.YES_NO_OPTION);

        if(confirm == JOptionPane.YES_OPTION) {

            boolean success = invoiceDao.deleteInvoice(selectedId);

            if(success) {

                JOptionPane.showMessageDialog(this, "Invoice berhasil dihapus");

                loadInvoice();
                loadStatistic();
                clearForm();
            }
        }
    }
    
    //Load Invoice
     private void loadInvoice() {

        model.setRowCount(0);

        List<Invoice> list = invoiceDao.getAll();

        for(Invoice invoice : list) {

            model.addRow(new Object[]{
                    invoice.getId(),
                    invoice.getNoInvoice(),
                    invoice.getPayout().getId(),
                    invoice.getInvoiceDate(),
                    invoice.getNotes()
            });
        }
    }
     
     //Load Payout
      private void loadPayout() {

        cbPayout.removeAllItems();

        List<Payout> list = payoutDao.getAll();

        for(Payout payout : list) {
            cbPayout.addItem(payout);
        }
    }
      
    //Search Invoice
       private void searchInvoice() {

        model.setRowCount(0);

        List<Invoice> list = invoiceDao.searchInvoice(txtSearch.getText());

        for(Invoice invoice : list) {
            model.addRow(new Object[]{
                    invoice.getId(),
                    invoice.getNoInvoice(),
                    invoice.getPayout().getId(),
                    invoice.getInvoiceDate(),
                    invoice.getNotes()
            });
        }
    }
       
    //Load Statistic
      private void loadStatistic() {
        labelTotal.setText(String.valueOf(invoiceDao.getTotalInvoice()));
    }
    
    //clear Form
      private void clearForm() {

        selectedId = -1;
        
        txtNoInvoice.setText(generateInvoiceNumber());
        txtNotes.setText("");

        cbPayout.setSelectedIndex(0);
    }
      
    //Generate NoInvoice
      private String generateInvoiceNumber() {
        return "INV-" + System.currentTimeMillis();
    }
    
}
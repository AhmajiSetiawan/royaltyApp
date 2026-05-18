/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.panels;


import dao.ComposerDao;
import dao.PayoutDao;
import dao.ReportDao;
import model.Composer;
import model.Payout;
import model.RoyaltyReport;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
/**
 *
 * @author AhmajiST
 */
public class PencairanPanel extends JPanel {
    
    private JTable table;
    private DefaultTableModel model;

    private JComboBox<Composer> cbComposer;
    private JComboBox<RoyaltyReport> cbReport;

    private JTextField txtGrossRoyalty;
    private JTextField txtPayoutAmount;
    private JTextField txtPaymentMethod;
    private JTextField txtSearch;

    private JComboBox<String> cbStatus;

    private JSpinner payoutDate;

    private JLabel labelTotalPayout;
    private JLabel labelSuccess;
    private JLabel labelPending;

    private int selectedId = -1;

    private final PayoutDao payoutDao = new PayoutDao();
    private final ComposerDao composerDao = new ComposerDao();
    private final ReportDao reportDao = new ReportDao();

    
    public PencairanPanel() {
        
        initUI();
        loadComposerCombo();
        loadReportCombo();
        loadPayout();
        loadStatistic();
    }
    
    //Init UI
     private void initUI(){

        setBackground(new Color(30,30,30));

        setLayout(new MigLayout("wrap 1, fill, insets 20","[grow]","[]15[]15[grow]"));

        add(createCards(), "growx");
        add(createTopPanel(), "growx");
        add(createTablePanel(), "grow");
    }
     
    //Cards
     private JPanel createCards(){

        JPanel panel = new JPanel(new GridLayout(1,3,15,15));

        panel.setOpaque(false);

        labelTotalPayout = createCardLabel();
        labelSuccess = createCardLabel();
        labelPending = createCardLabel();

        panel.add(card("Total Payout", labelTotalPayout));
        panel.add(card("Payout Success", labelSuccess));
        panel.add(card("Payout Pending", labelPending));

        return panel;
    }

     //CardLabel
    private JLabel createCardLabel(){

        JLabel label = new JLabel("0");
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD,24));

        return label;
    }

    //Card
    private JPanel card(String title, JLabel value){

        JPanel panel = new JPanel(new BorderLayout());
        
        panel.setPreferredSize(new Dimension(250,100));
        panel.setBackground(new Color(42, 42, 42));
        panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JLabel lblTitle = new JLabel(title);
        lblTitle.setForeground(Color.GRAY);
        panel.add(lblTitle, BorderLayout.NORTH);
        panel.add(value, BorderLayout.CENTER);

        return panel;
    }
    
    //Top Panel
     private JPanel createTopPanel(){

     JPanel panel = new JPanel(new MigLayout("fillx, insets 0","[grow, fill]10[pref!]","[]"));

        panel.setOpaque(false);
        panel.add(createFormPanel(), "grow");
        panel.add(createSearchPanel(), "growy");

        return panel;
    }
     
    //Form panel
     private JPanel createFormPanel(){

         JPanel panel = new JPanel(new MigLayout("wrap 2, fillx", "[120!][grow]", "[]"));

        panel.setBackground(new Color(42, 42, 42));
        panel.setBorder(BorderFactory.createTitledBorder("Pencairan Royalty"));

        cbComposer = new JComboBox<>();
        cbReport = new JComboBox<>();

        txtGrossRoyalty = new JTextField();
        txtGrossRoyalty.setEditable(false);
        txtPayoutAmount = new JTextField();
        txtPaymentMethod = new JTextField();

        cbStatus = new JComboBox<>(
                new String[]{
                        "Pending",
                        "Success",
                        "Rejected"
                }
        );

        payoutDate = new JSpinner(new SpinnerDateModel());

        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(payoutDate, "dd-MM-yyyy");
        
        payoutDate.setEditor(dateEditor);
        cbReport.addActionListener(e -> {

        RoyaltyReport report = (RoyaltyReport)cbReport.getSelectedItem();

            if(report != null) {

                txtGrossRoyalty.setText(String.valueOf(report.getGrossRoyalty()));
            }
        });

        panel.add(new JLabel("Composer"));
        panel.add(cbComposer, "growx");

        panel.add(new JLabel("Royalty Report"));
        panel.add(cbReport, "growx");

        panel.add(new JLabel("Gross Royalty"));
        panel.add(txtGrossRoyalty, "growx");

        panel.add(new JLabel("Payout Amount"));
        panel.add(txtPayoutAmount, "growx");

        panel.add(new JLabel("Payment Method"));
        panel.add(txtPaymentMethod, "growx");

        panel.add(new JLabel("Payout Date"));
        panel.add(payoutDate, "growx");

        panel.add(new JLabel("Status"));
        panel.add(cbStatus, "growx");

        JButton btnSave = createButton("Simpan", new Color(0, 120, 215));
        JButton btnUpdate = createButton("Ubah", new Color(255, 140, 0));
        JButton btnDelete =createButton("Hapus", new Color(220, 53, 69));
        JButton btnClear =createButton("Clear", new Color(0, 100, 0));

        btnSave.addActionListener(e -> savePayout());
        btnUpdate.addActionListener(e -> updatePayout());
        btnDelete.addActionListener(e -> deletePayout());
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

        panel.setBackground(new Color(42, 42, 42));
        panel.setBorder(BorderFactory.createTitledBorder("Pencarian"));
        txtSearch = new JTextField();

        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
                    @Override
                    public void keyReleased(java.awt.event.KeyEvent e) {
                        searchPayout();
                    }
                }
        );

        panel.add(new JLabel("Cari Payment"));
        panel.add(txtSearch, "growx");

        return panel;
    }
     
    //Table 
     private JScrollPane createTablePanel(){
        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Report ID",
                        "Composer ID",
                        "Gross Royalty",
                        "Payout Amount",
                        "Payment Method",
                        "Payout Date",
                        "Status"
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
                        Component compo = super.getTableCellRendererComponent(
                                        table,
                                        value,
                                        isSelected,
                                        hasFocus,
                                        row,
                                        column
                                );

                        compo.setBackground(row % 2 == 0 ? new Color(45,45,45) : new Color(35,35,35));

                        compo.setForeground(Color.WHITE);

                        return compo;
                    }
                }
        );

        table.getSelectionModel().addListSelectionListener(e -> {

                    int row = table.getSelectedRow();

                    if(row >= 0){

                        selectedId = Integer.parseInt(model.getValueAt(row,0).toString());
                        cbReport.setSelectedItem(model.getValueAt(row,1).toString());
                        cbComposer.setSelectedItem(model.getValueAt(row,2).toString());
                        txtGrossRoyalty.setText(model.getValueAt(row,3).toString());
                        txtPayoutAmount.setText(model.getValueAt(row,4).toString());
                        txtPaymentMethod.setText(model.getValueAt(row,5).toString());
                        
                        try {
                            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                            Date date = sdf.parse(model.getValueAt(row,6).toString());
                            payoutDate.setValue(date);
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }

                        cbStatus.setSelectedItem(model.getValueAt(row,7).toString());
                        
                    }
                });

        return new JScrollPane(table);
    }
     
     //Load Composer
     private void loadComposerCombo() {

        cbComposer.removeAllItems();
        List<Composer> list = composerDao.getAll();

        for(Composer composer : list) {

            cbComposer.addItem(composer);
        }
    }

     
     //Load report
     private void loadReportCombo() {

        cbReport.removeAllItems();

        List<RoyaltyReport> list = reportDao.getAll();

        for(RoyaltyReport report : list) {

            cbReport.addItem(report);
        }
    }
     
     //Simpan Payout
    private void savePayout() {
        try {

            Payout payout = new Payout();

            payout.setComposer((Composer)cbComposer.getSelectedItem());
            payout.setReport((RoyaltyReport)cbReport.getSelectedItem());
            payout.setGrossRoyalty(Double.parseDouble(txtGrossRoyalty.getText()));
            payout.setPayoutAmount(Double.parseDouble(txtPayoutAmount.getText()));
            payout.setPaymentMethode(txtPaymentMethod.getText());
            payout.setPayoutDate((Date)payoutDate.getValue());
            payout.setStatus(cbStatus.getSelectedItem().toString());

            if(payoutDao.insert(payout)) {

                JOptionPane.showMessageDialog(this, "Payout berhasil disimpan");

                loadPayout();
                loadStatistic();
                clearForm();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

        //Payout payout
    private void updatePayout() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu");

            return;
        }

        try {

            Payout payout = new Payout();
            payout.setId(selectedId);
            payout.setComposer((Composer)cbComposer.getSelectedItem());
            payout.setReport((RoyaltyReport)cbReport.getSelectedItem());
            payout.setGrossRoyalty(Double.parseDouble(txtGrossRoyalty.getText()));
            payout.setPayoutAmount(Double.parseDouble(txtPayoutAmount.getText()));
            payout.setPaymentMethode(txtPaymentMethod.getText());

            payout.setPayoutDate((Date)payoutDate.getValue());

            payout.setStatus(cbStatus.getSelectedItem().toString());

            if(payoutDao.update(payout)) {

                JOptionPane.showMessageDialog(this, "Payout berhasil di ubah");

                loadPayout();
                loadStatistic();
                clearForm();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    
    //Delete Payout
     private void deletePayout() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(this,"Pilih data terlebih dahulu");

            return;
        }

        if(payoutDao.delete(selectedId)) {

            JOptionPane.showMessageDialog(this, "Payout berhasil dihapus");

            loadPayout();
            loadStatistic();
            clearForm();
        }
    }
     
    //Clear Form
     private void clearForm() {

        txtGrossRoyalty.setText("");
        txtPayoutAmount.setText("");
        txtPaymentMethod.setText("");

        cbStatus.setSelectedIndex(0);

        selectedId = -1;
    }
     
    //Load Payout
    private void loadPayout() {

        model.setRowCount(0);

        List<Payout> list = payoutDao.getAll();

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd-MM-yyyy");

        DecimalFormat df = new DecimalFormat("#,###");

        for(Payout payout : list) {

            model.addRow(new Object[]{

                    payout.getId(),
                    payout.getReport().getId(),
                    payout.getComposer().getId(),
                    df.format(payout.getGrossRoyalty()),
                    df.format(payout.getPayoutAmount()),
                    payout.getPaymentMethode(),
                    sdf.format(payout.getPayoutDate()),
                    payout.getStatus()
                    
            });
        }
    }
    
    //Search Payout
     private void searchPayout() {

        model.setRowCount(0);

        List<Payout> list = payoutDao.search(txtSearch.getText());

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        DecimalFormat df = new DecimalFormat("#,###");

        for(Payout payout : list) {

            model.addRow(new Object[]{

                    payout.getId(),
                    payout.getReport().getId(),
                    payout.getComposer().getId(),
                    df.format(payout.getGrossRoyalty()),
                    df.format(payout.getPayoutAmount()),
                    payout.getPaymentMethode(),
                    sdf.format(payout.getPayoutDate()),
                    payout.getStatus()
                    
            });
        }
    }
     
      private void loadStatistic() {

        DecimalFormat df = new DecimalFormat("#,###");

        labelTotalPayout.setText("Rp " + df.format(payoutDao.getTotalPayout()));
        labelSuccess.setText(String.valueOf(payoutDao.getSuccessPayout()));
        labelPending.setText(String.valueOf(payoutDao.getPendingPayout())
        );
    }
}

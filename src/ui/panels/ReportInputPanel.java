/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.panels;

import dao.AssetDao;
import dao.ComposerDao;
import dao.ReportDao;
import model.Asset;
import model.Composer;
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
public class ReportInputPanel extends JPanel {
    
   private JTable table;
    private DefaultTableModel model;

    private JComboBox<Composer> cbComposer;
    private JComboBox<Asset> cbAsset;

    private JTextField txtPlatform;
    private JTextField txtTotalStream;
    private JTextField txtRatePlay;
    private JTextField txtGrossRoyalty;
    private JTextField txtSearch;

    private JComboBox<String> cbStatus;

    private JSpinner dateReport;

    private JLabel labelTotalRoyalty;
    private JLabel labelTotalStream;
    private JLabel labelPending;

    private int selectedId = -1;

    private final ReportDao reportDao = new ReportDao();
    private final ComposerDao composerDao = new ComposerDao();
    private final AssetDao assetDao = new AssetDao();

    
    
    public ReportInputPanel() {
        
        initUI();
        loadComposer();
        loadAsset();
        loadReport();
        loadStatistic();
        
    }
    //init UI
    private void initUI() {
    
         setBackground(new Color(30, 30, 30));
         setLayout(new MigLayout("wrap 1, fill, insets 20", "[grow]", "[]15[]15[grow]"));
         
         add(createCards(), "growx");
         add(createTopPanel(), "growx");
         add(createTablePanel(), "grow");
    }
    //Cards
    private JPanel createCards() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 15, 15));
        
        panel.setOpaque(false);
        
        labelTotalStream = createCardLabel();
        labelTotalRoyalty = createCardLabel();
        labelPending = createCardLabel();
        
        panel.add(card("Total Stream", labelTotalStream));
        panel.add(card("Total Royalty", labelTotalRoyalty));
        panel.add(card("Pending", labelPending));
        
        return panel;
    
    }
    
    // Label card
    private JLabel createCardLabel() {
        JLabel label = new JLabel("0");
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
    return label;
    }
    
    //Panel card
    private JPanel card(String title, JLabel value) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(42, 42, 42));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel labelTitle = new JLabel(title);
        labelTitle.setForeground(Color.GRAY);
        panel.add(labelTitle, BorderLayout.NORTH);
        panel.add(value, BorderLayout.CENTER);
        
        return panel;
        
    }
    //Top Panel
    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx, insets 0","[grow, fill]10[pref!]","[]"));
        
        panel.setOpaque(false);
        
        panel.add(createFormPanel(), "grow");
        panel.add(createSearchPanel(), "growy");
        
        return panel;
    }
    
    //Button
    private JButton createButton(String text, Color color) {

        JButton button =new JButton(text);

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor( Cursor.HAND_CURSOR));

        return button;
    }
    
    
    //form panel
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx", "[120!][grow]", "[]"));
        
        panel.setBackground(new Color(42, 42, 42));
        panel.setBorder(BorderFactory.createTitledBorder("Input Royalty Report"));
        
        cbComposer = new JComboBox<>();
        cbAsset = new JComboBox<>();
        
        txtPlatform = new JTextField();
        txtTotalStream = new JTextField();
        txtRatePlay = new JTextField();
        txtGrossRoyalty = new JTextField();
        dateReport = new JSpinner(new SpinnerDateModel());
        
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateReport, "dd-MM-yyyy");
        dateReport.setEditor(dateEditor);
        
        cbStatus = new JComboBox<>(new String[] {
                   "Pending",
                   "Approved",
                   "Rejected"
        
        });
        
        txtTotalStream.addKeyListener(new java.awt.event.KeyAdapter() {
                    @Override
                    public void keyReleased(java.awt.event.KeyEvent e) {
                        calculateRoyalty();
                    }
                }
        );

        txtRatePlay.addKeyListener(new java.awt.event.KeyAdapter() {
                    @Override
                    public void keyReleased(java.awt.event.KeyEvent e) {
                        calculateRoyalty();
                    }
                }
        );
        
        panel.add(new JLabel("Composer"));
        panel.add(cbComposer, "growx");

        panel.add(new JLabel("Asset"));
        panel.add(cbAsset, "growx");

        panel.add(new JLabel("Platform"));
        panel.add(txtPlatform, "growx");

        panel.add(new JLabel("Total Stream"));
        panel.add(txtTotalStream, "growx");

        panel.add(new JLabel("Rate Play"));
        panel.add(txtRatePlay, "growx");

        panel.add(new JLabel("Gross Royalty"));
        panel.add(txtGrossRoyalty, "growx");

        panel.add(new JLabel("Report Date"));
        panel.add(dateReport, "growx");

        panel.add(new JLabel("Status"));
        panel.add(cbStatus, "growx");

        JButton btnSave = createButton("Simpan", new Color(0, 120, 215));
        JButton btnUpdate = createButton("Ubah", new Color(255, 140, 0));
        JButton btnDelete =createButton("Hapus", new Color(220, 53, 69));
        JButton btnClear =createButton("Clear", new Color(0, 100, 0));

        btnSave.addActionListener(e -> saveReport());
        btnUpdate.addActionListener(e -> updateReport());
        btnDelete.addActionListener(e -> deleteReport());
        btnClear.addActionListener(e -> clearForm());

        panel.add(btnSave, "split 4, growx");
        panel.add(btnUpdate, "growx");
        panel.add(btnDelete, "growx");
        panel.add(btnClear, "growx");

        return panel;
    }
    
    //search 
    private JPanel createSearchPanel () {
        JPanel panel = new JPanel(new MigLayout("wrap 1, fill"));
        
        panel.setBackground(new Color(42, 42, 42));
        panel.setBorder(BorderFactory.createTitledBorder("Pencarian"));
        
        txtSearch = new JTextField();
        
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                searchReport();
            }
            
        });
        
        panel.add(new JLabel("Cari Platfrom"));
        panel.add(txtSearch, "growx");
        
        return panel;
    }
    //Table
    private JScrollPane createTablePanel() {
        model = new DefaultTableModel(new String[]{
                "ID",
                "Composer",
                "Asset",
                "Platform",
                "Stream",
                "Rate",
                "Gross",
                "Tanggal",
                "Status"
        
        }, 0);
        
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
            )
            {
                Component compo = super.getTableCellRendererComponent(table, value, isSelected, 
                                    hasFocus, row, column);
                compo.setBackground(row % 2 == 0 ? new Color(45, 45, 45) : new Color(35, 35, 35));
                compo.setForeground(Color.WHITE);
                
                return compo;
            }
                
        });
        
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            
            if(row >= 0) {
                
                selectedId = Integer.parseInt(model.getValueAt(row, 0).toString());
                
                cbComposer.setSelectedItem(model.getValueAt(row, 1).toString());
                cbAsset.setSelectedItem(model.getValueAt(row, 2).toString());
                txtPlatform.setText(model.getValueAt(row, 3).toString());
                txtTotalStream.setText(model.getValueAt(row, 4).toString());
                txtRatePlay.setText(model.getValueAt(row, 5).toString());
                txtGrossRoyalty.setText(model.getValueAt(row, 6).toString());
                
                 try {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                    Date date = sdf.parse(model.getValueAt(row, 7).toString());
                    dateReport.setValue(date);

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                
                
                cbStatus.setSelectedItem(model.getValueAt(row, 8).toString());
            }
        });
    return new JScrollPane(table);
    }
    
    //load Composer
    private void loadComposer() {
       cbComposer.removeAllItems();

        List<Composer> list = composerDao.getAll();

        for(Composer composer : list) {
            cbComposer.addItem(composer);
        }
    }
    
    //Load Asset
    private void loadAsset() {
        cbAsset.removeAllItems();

        List<Asset> list = assetDao.getAll();

        for(Asset asset : list) {
            cbAsset.addItem(asset);
        }
    
    }
    //Calculate
    private void calculateRoyalty() {
        try {
            long stream = Long.parseLong(txtTotalStream.getText());
            double rate = Double.parseDouble(txtRatePlay.getText());
            double gross = stream * rate;
            DecimalFormat df = new DecimalFormat("#.##");
            txtGrossRoyalty.setText(df.format(gross));

        } catch (Exception e) {
            System.out.println("Gagal menghitung royalty!" + e.getMessage());
            txtGrossRoyalty.setText("0");
        }
    }
    //Save
    private void saveReport() {

        try {

            RoyaltyReport report = new RoyaltyReport();

            report.setComposer((Composer)cbComposer.getSelectedItem());
            report.setAsset((Asset)cbAsset.getSelectedItem());
            report.setPlatform(txtPlatform.getText());
            report.setTotalStream(Long.parseLong(txtTotalStream.getText()));
            report.setRatePlay(Double.parseDouble(txtRatePlay.getText()));
            report.setGrossRoyalty(Double.parseDouble(txtGrossRoyalty.getText()));
            report.setReportDate((Date)dateReport.getValue());
            report.setStatus(cbStatus.getSelectedItem().toString());

            if(reportDao.insert(report)) {

                JOptionPane.showMessageDialog(this,"Report berhasil disimpan");

                loadReport();
                loadStatistic();
                clearForm();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    
    //Update report
    private void updateReport() {
       
        if(selectedId == -1) {

            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu");

            return;
        }

        try {

            RoyaltyReport report = new RoyaltyReport();

            report.setId(selectedId);
            report.setComposer((Composer)cbComposer.getSelectedItem());
            report.setAsset((Asset)cbAsset.getSelectedItem());
            report.setPlatform(txtPlatform.getText());
            report.setTotalStream(Long.parseLong(txtTotalStream.getText()));
            report.setRatePlay(Double.parseDouble(txtRatePlay.getText()));
            report.setGrossRoyalty(Double.parseDouble(txtGrossRoyalty.getText()));
            report.setReportDate((Date)dateReport.getValue());
            report.setStatus(cbStatus.getSelectedItem().toString());

            if(reportDao.update(report)) {

                JOptionPane.showMessageDialog(this,"Report berhasil diupdate");

                loadReport();
                loadStatistic();
                clearForm();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    
    //delete
    private void deleteReport() {
        
         if(selectedId == -1) {

            JOptionPane.showMessageDialog( this, "Pilih data terlebih dahulu");

            return;
        }

        if(reportDao.delete(selectedId)) {

            JOptionPane.showMessageDialog(this,"Report berhasil dihapus");

            loadReport();
            loadStatistic();
            clearForm();
        }
    }
    //Clear Form
    private void clearForm() {
        txtPlatform.setText("");
        txtTotalStream.setText("");
        txtRatePlay.setText("");
        txtGrossRoyalty.setText("");

        cbStatus.setSelectedIndex(0);

        selectedId = -1;
    }
    
    
    
     private void loadReport() {

        model.setRowCount(0);

        List<RoyaltyReport> list = reportDao.getAll();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        for(RoyaltyReport report : list) {
            model.addRow(new Object[]{

                    report.getId(),
                    report.getComposer().getId(),
                    report.getAsset().getAssetId(),
                    report.getPlatform(),
                    report.getTotalStream(),
                    report.getRatePlay(),
                    report.getGrossRoyalty(),
                    sdf.format(report.getReportDate()),
                    report.getStatus()
            });
        }
    }
    
    
    private void searchReport() {

        model.setRowCount(0);
        List<RoyaltyReport> list = reportDao.search(txtSearch.getText());
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        for(RoyaltyReport report : list) {
            model.addRow(new Object[]{

                    report.getId(),
                    report.getComposer().getId(),
                    report.getAsset().getAssetId(),
                    report.getPlatform(),
                    report.getTotalStream(),
                    report.getRatePlay(),
                    report.getGrossRoyalty(),
                    sdf.format(report.getReportDate()),
                    report.getStatus()
            });
        }
    }
    
   
    //statistics
    private void loadStatistic() {
        labelTotalRoyalty.setText("Rp " + reportDao.getTotalRoyalty());
        labelTotalStream.setText(String.valueOf(reportDao.getTotalStream()));
        labelPending.setText(String.valueOf(reportDao.getPendingCount()));
    }
}

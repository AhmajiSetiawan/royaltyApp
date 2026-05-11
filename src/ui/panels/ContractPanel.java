/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.panels;

import config.DBHelper;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
/**
 *
 * @author AhmajiST
 */
public class ContractPanel extends JPanel {
    
    private JTable table;
    private DefaultTableModel model;

    private JComboBox<String> cbComposer;
    private JTextField txtKodeKontrak;
    private JTextField txtRoyalty;
    private JTextField txtMulaiKontrak;
    private JTextField txtAkhirKontrak;
    private JTextField txtSearch;

    private JComboBox<String> cbStatus;

    private JLabel labelTotal;
    private JLabel labelAktif;
    private JLabel labelExpired;

    private int selectedId = -1;
    
    
    
    public ContractPanel() {
        
        initUI();

        loadComposer();
        loadContract();
        loadStatistics();
        
        
    }
    
    //init UI
    private void initUI() {
        setBackground(new Color(30, 30, 30));
        add(new JLabel("Contract"));
        
        setLayout(new MigLayout(
                "wrap 1, fill, insets 20",
                "[grow]",
                "[]15[]15[grow]"
        ));
        
        add(createCards(), "growx");
        add(createTopPanel(), "growx");
        add(createTablePanel(), "grow");
    }
    
    //Cards
    private JPanel createCards(){

        JPanel panel = new JPanel(
                new GridLayout(1,3,15,15)
        );

        panel.setOpaque(false);

        labelTotal = createCardLabel();
        labelAktif = createCardLabel();
        labelExpired = createCardLabel();

        panel.add(card("Total Contract", labelTotal));
        panel.add(card("Active Contract", labelAktif));
        panel.add(card("Expired", labelExpired));

        return panel;
    }
    
    //buat label
    private JLabel createCardLabel(){

        JLabel label = new JLabel("0");
        label.setForeground(Color.WHITE);
        label.setFont(
                new Font("Segoe UI", Font.BOLD,26)
        );

        return label;
    }
    
   //Panel card
    private JPanel card(String title, JLabel value){

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(42,42,42));

        panel.setBorder(BorderFactory.createEmptyBorder());

        JLabel labeltitle = new JLabel(title);
        labeltitle.setForeground(Color.GRAY);
        panel.add(labeltitle, BorderLayout.NORTH);
        panel.add(value, BorderLayout.CENTER);

        return panel;
    }
    
    //Top Panel
    private JPanel createTopPanel(){

        JPanel panel = new JPanel(new MigLayout("fillx", "[grow][350!]", "[]"));
        panel.setOpaque(false);

        panel.add(createFormPanel(), "grow");
        panel.add(createSearchPanel(), "growy");
        
        return panel;
    }
    
    //Form Panel
    private JPanel createFormPanel(){

        JPanel panel = new JPanel(new MigLayout( "wrap 2, fillx", "[130!][grow]", ""));

        panel.setBackground(new Color(42,42,42));
        panel.setBorder(BorderFactory.createTitledBorder("Data Contract"));

        cbComposer = new JComboBox<>();
        
        txtKodeKontrak = new JTextField();
        txtRoyalty = new JTextField();

        txtMulaiKontrak = new JTextField();
        txtAkhirKontrak = new JTextField();

        cbStatus = new JComboBox<>(new String[]{
                        "Active",
                        "Expired",
                        "Pending"
                }
        );

        panel.add(new JLabel("Composer"));
        panel.add(cbComposer, "growx");

        panel.add(new JLabel("Contract Code"));
        panel.add(txtKodeKontrak, "growx");

        panel.add(new JLabel("Royalty %"));
        panel.add(txtRoyalty, "growx");

        panel.add(new JLabel("Start Date"));
        panel.add(txtMulaiKontrak, "growx");

        panel.add(new JLabel("End Date"));
        panel.add(txtAkhirKontrak, "growx");

        panel.add(new JLabel("Status"));
        panel.add(cbStatus, "growx");

        JButton btnSave = new JButton("Save");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");

        btnSave.addActionListener(e -> saveContract());

        btnUpdate.addActionListener(e -> updateContract());

        btnDelete.addActionListener(e -> deleteContract());

        btnClear.addActionListener(e -> clearForm());

        panel.add(btnSave, "split 4, growx");
        panel.add(btnUpdate, "growx");
        panel.add(btnDelete, "growx");
        panel.add(btnClear, "growx");

        return panel;
    }
    
    //search panel 
   private JPanel createSearchPanel() {
       JPanel panel = new JPanel(new MigLayout("wrap 1, fill"));
       
        panel.setBackground(new Color(42,42,42));
        panel.setBorder(BorderFactory.createTitledBorder("Search Contract" ));

        txtSearch = new JTextField();
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter(){
                   public void keyReleased(java.awt.event.KeyEvent e){
                        searchContract();
                    }
                }
        );

        panel.add(new JLabel("Search"));
        panel.add(txtSearch, "growx");

        return panel;
   }
   //Table
    private JScrollPane createTablePanel(){

        model = new DefaultTableModel(new String[]{
                        "ID",
                        "Composer",
                        "Code",
                        "Royalty %",
                        "Start",
                        "End",
                        "Status"
                },0
        );

        table = new JTable(model);
        table.setRowHeight(30);
        table.setDefaultRenderer(
                Object.class,
                new DefaultTableCellRenderer(){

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

        table.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row = table.getSelectedRow();

                    if(row >= 0){

                        selectedId = Integer.parseInt(
                                model.getValueAt(row,0).toString()
                        );

                        cbComposer.setSelectedItem(
                                model.getValueAt(row,1).toString()
                        );

                        txtKodeKontrak.setText(
                                model.getValueAt(row,2).toString()
                        );

                        txtRoyalty.setText(
                                model.getValueAt(row,3).toString()
                        );

                        txtMulaiKontrak.setText(
                                model.getValueAt(row,4).toString()
                        );

                        txtAkhirKontrak.setText(
                                model.getValueAt(row,5).toString()
                        );

                        cbStatus.setSelectedItem(
                                model.getValueAt(row,6).toString()
                        );
                    }
                });

        return new JScrollPane(table);
    }
    
    //Load Composer
    private void loadComposer(){

        try(Connection conn = DBHelper.connect()){

            ResultSet rs = conn.createStatement().executeQuery("SELECT name FROM composer");

            while(rs.next()){

                cbComposer.addItem(
                        rs.getString("name")
                );
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
     
    //save
    private void saveContract(){

        try(Connection conn = DBHelper.connect()){

            if(cbComposer.getSelectedItem() == null){
                JOptionPane.showMessageDialog(this, "Pilih composer");
                return;
            }

            PreparedStatement getComposer = conn.prepareStatement( "SELECT id FROM composer WHERE name=?");
            getComposer.setString(1, cbComposer.getSelectedItem().toString());
            ResultSet rs = getComposer.executeQuery();

            int composerId = 0;

            if(rs.next()){
                composerId = rs.getInt("id");
            }

            if(composerId == 0){
                JOptionPane.showMessageDialog(this, "Composer tidak ditemukan");
                return;
            }

            double royalty;

            try{
                royalty = Double.parseDouble(txtRoyalty.getText());
            }catch(NumberFormatException e){
                JOptionPane.showMessageDialog(this, "Royalty harus angka");
                return;
            }

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO contracts(composer_id, kode_contract, royalty_rate, mulai_contract, akhir_contract, status) VALUES (?,?,?,?,?,?)"
            );

            ps.setInt(1, composerId);
            ps.setString(2, txtKodeKontrak.getText());
            ps.setDouble(3, Double.parseDouble(txtRoyalty.getText()));
            ps.setDate(4, java.sql.Date.valueOf(txtMulaiKontrak.getText()));
            ps.setDate(5, java.sql.Date.valueOf(txtAkhirKontrak.getText()));
            ps.setString(6, cbStatus.getSelectedItem().toString());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data berhasil disimpan");
            
            loadContract();
            loadStatistics();
            clearForm();

            }catch(Exception e){
                JOptionPane.showMessageDialog(this, e.getMessage());
                e.printStackTrace();
            }
    }
    
    //Update
    private void updateContract() {
        
        if(selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin di ubah..!");
            
            return;
        }
        
        try(Connection conn = DBHelper.connect()) {
        
            PreparedStatement getComposer = conn.prepareStatement("SELECT * FROM composer WHERE name=?");
            
            getComposer.setString(1, cbComposer.getSelectedItem().toString());
            
            ResultSet rs = getComposer.executeQuery();
            
            int composerId = 0;
            
            if (rs.next()) {
                composerId = rs.getInt("id");
                
            }
        PreparedStatement ps = conn.
                prepareStatement("UPDATE contracts set composer_id=?, kode_kontrak=?, royalty_rate=?, mulai_contract=?, akhir_contract=? WHERE id=?");
          
            ps.setInt(1, composerId);
            ps.setString(2, txtKodeKontrak.getText());
            ps.setDouble(3, Double.parseDouble(txtRoyalty.getText()));
            ps.setDate(4, java.sql.Date.valueOf(txtMulaiKontrak.getText()));
            ps.setDate(5, java.sql.Date.valueOf(txtAkhirKontrak.getText()));
            ps.setString(6, cbStatus.getSelectedItem().toString());
            ps.setInt(7, selectedId);
            
            ps.executeUpdate();
            
            loadContract();
            loadStatistics();
            clearForm();
            
        } catch(Exception e) {
          System.out.println("Gagal mengubah contract..!" + e.getMessage());
          e.printStackTrace();
        
        }
    
    }
    
    //delete 
    private void deleteContract() {
        
        if(selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin di hapus..!");
            
            return;
        
        }
        
        try(Connection conn = DBHelper.connect()) {
        
            PreparedStatement ps = conn.prepareStatement("DELETE FROM contracts WHERE id=?");
            
            ps.setInt(1, selectedId);
            
            ps.executeUpdate();
            
            loadContract();
            loadStatistics();
            clearForm();
        
        }catch(Exception e) {
           System.out.println("Gagal menghapus contract..!" + e.getMessage());
          e.printStackTrace();
        
        }
    
    }
    
    //Clear form
    private void clearForm() {
        txtKodeKontrak.setText("");
        txtRoyalty.setText("");
        txtMulaiKontrak.setText("");
        txtAkhirKontrak.setText("");
        
        cbStatus.setSelectedIndex(0);
        
        selectedId = -1;
    }
    
    //load contract
    private void loadContract() {
        
        try(Connection conn = DBHelper.connect()) {
            
            model.setRowCount(0);
            
            ResultSet rs = conn.createStatement().executeQuery(
            "SELECT contracts.id, composer.name, contracts.kode_contract, "
            + "contracts.royalty_rate, contracts.mulai_contract, contracts.akhir_contract, contracts.status "
            + "FROM contracts "
            + "JOIN composer ON composer.id = contracts.composer_id");
        
            while(rs.next()) {
                model.addRow(new Object[] {
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getDouble(4),
                    rs.getString(5),
                    rs.getString(6),
                    rs.getString(7)
                
                });
            }
        } catch(Exception e) {
            System.out.println("Gagal meload contract..!" + e.getMessage());
            e.printStackTrace();
        }
    
    }
    
    //Search Contract
    private void searchContract() {
        
        try(Connection conn = DBHelper.connect()) {
            
            model.setRowCount(0);
            
            PreparedStatement ps = conn.prepareStatement("SELECT contracts.id, "
                    + "composer.name, kode_contract, royalty_rate, mulai_contract, "
                    + "akhir_contract, contracts.status FROM contracts JOIN composer ON "
                    + "composer.id = contracts.composer_id WHERE composer.name LIKE ?");
            
            ps.setString(1, "%" + txtSearch.getText() + "%");
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()) {
            
                model.addRow(new Object[] {
                
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getDouble(4),
                    rs.getString(5),
                    rs.getString(6),
                    rs.getString(7)
                });
            }
        } catch(Exception e) {
            System.out.println("Gagal mencari data contarct" + e.getMessage());
            e.printStackTrace();
        
        }
    }
    
    //Statistic
    private void loadStatistics() {
        
        try(Connection conn = DBHelper.connect()) {
            ResultSet rsTotal = conn.createStatement().
                    executeQuery("SELECT COUNT(*) as total FROM contracts");
            
            if(rsTotal.next()) {
                labelTotal.setText(rsTotal.getString("total"));

            }
            
            ResultSet rsAktif = conn.createStatement().
                    executeQuery("SELECT COUNT(*) as total FROM contracts WHERE status='Aktif'");
        
            if(rsAktif.next()) {
                labelAktif.setText(rsAktif.getString("total"));
            }
            
            ResultSet rsExpired = conn.createStatement().
                    executeQuery("SELECT COUNT(*) as total FROM contracts WHERE status='Expired'");
            
            if(rsExpired.next()) {
                labelExpired.setText(rsExpired.getString("total"));
            
            }
        } catch(Exception e) {
            System.out.println("Gagal menampilkan statistic..!" + e.getMessage());
            e.printStackTrace();
        
        }
    
    }
}


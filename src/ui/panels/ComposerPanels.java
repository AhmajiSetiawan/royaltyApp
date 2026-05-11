/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.panels;

import config.DBHelper;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

/**
 *
 * @author AhmajiST
 */
public class ComposerPanels extends JPanel {
    
    private JTable table;
    private DefaultTableModel model;
    
    private JTextField txtNama;
    private JTextField txtEmail;
    private JTextField txtPhone;
    private JTextField txtSearch;
    
    private JComboBox<String> cbStatus;
    
    private JLabel labelTotal;
    private JLabel labelAktif;
    private JLabel labelPending;
    
    private int selectedId = -1;
    
    public ComposerPanels() {
        
        initUI();
        loadComposer();
        loadStatistic();
    }
    
    //Init UI
    private void initUI() {
        setBackground(new Color(30, 30, 30));
        setLayout(new MigLayout("wrap 1, fill, insets 20", "[grow]", "[]15[]15[grow]"));
        
        add(createCards(), "growx");
        add(createTopPanel(), "growx");
        add(createTablePanel(), "growx");    
    }
    
    //Cards
    private JPanel createCards() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 15, 15));
        
        panel.setOpaque(false);
        
        labelTotal = createCard("Total Composer");
        labelAktif = createCard("Aktif");
        labelPending = createCard("Pending");
        
        panel.add(cardPanel("Total Composer", labelTotal));
        panel.add(cardPanel("Status Aktif", labelAktif));
        panel.add(cardPanel("Status Pending", labelPending));
        
        return panel;
    }
    
    //card
    private JLabel createCard(String title) {
        JLabel label = new JLabel("0");
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 26));
        
    return label;
    }
    
    //card panel
    private JPanel cardPanel(String title, JLabel value) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(42, 42, 42));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    
        JLabel t = new JLabel(title);
        t.setForeground(Color.GRAY);
        card.add(t, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        
        return card;
    }
    
    //Panel Atas
    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new MigLayout("fillx", "[grow][350!]", "[grow]"));
        
        panel.setOpaque(false);
        panel.add(createFormPanel(), "grow");
        panel.add(createSearchPanel(), "growy");
        
        return panel;
    }
    
    //Form Panel 
    private JPanel createFormPanel() {
         JPanel panel = new JPanel(new MigLayout("fillx", "[120!][grow]", ""));
         
         panel.setBackground(new Color(42, 42, 42));
         panel.setBorder(BorderFactory.createTitledBorder("Master Composer"));
         
         txtNama = new JTextField();
         txtEmail = new JTextField();
         txtPhone = new JTextField();
         
         cbStatus = new JComboBox<>(new String []{"Aktif", "Pending", "Non Aktif"});
         
         panel.add(new JLabel("Nama"));
         panel.add(txtNama, "growx");
         
         panel.add(new JLabel("Email"));
         panel.add(txtEmail, "growx");
         
         panel.add(new JLabel("Phone"));
         panel.add(txtPhone, "growx");
         
         panel.add(new JLabel("Status"));
         panel.add(cbStatus, "growx");
         
         //button
         JButton btnSave = new JButton("Simpan");
         JButton btnUpdate = new JButton("Ubah");
         JButton btnDelete = new JButton("Hapus");
         JButton btnClear = new JButton("Clear");
         
         //event button
         btnSave.addActionListener(e -> saveComposer());
         btnUpdate.addActionListener(e -> updateComposer());
         btnDelete.addActionListener(e -> deleteComposer());
         btnClear.addActionListener(e -> clearForm());
         
         panel.add(btnSave, "split 4 growx");
         panel.add(btnUpdate, "growx");
         panel.add(btnDelete, "growx");
         panel.add(btnClear, "growx");
         
         return panel;
    }
    
    //Search Panel
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 1, fill"));
        
        panel.setBackground(new Color(42, 42, 42));
        panel.setBorder(BorderFactory.createTitledBorder("Pencarian"));
        
        txtSearch = new JTextField();
        
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                searchComposer();
            }
        });
        
        panel.add(new JLabel("Cari Composer"));
        panel.add(txtSearch, "growx");
        
        return panel;
    }
    
    //Table Panel
    private JScrollPane createTablePanel() {
        model = new DefaultTableModel(
                new String [] {
                    "ID",
                    "Nama",
                    "Email",
                    "Phone",
                    "Status"
                }, 0
        );
        
        table = new JTable(model);
        table.setRowHeight(32);
        table.getTableHeader().setReorderingAllowed(false);
        
        //warna status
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
                        Component compo = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                        compo.setBackground(row % 2 == 0 ? new Color(45, 45, 45) : new Color(35, 35, 35));
                        
                        compo.setForeground(Color.WHITE);
                        
                        String status = model.getValueAt(row, 4).toString();
                        
                        if(column == 4) {
                            if(status.equalsIgnoreCase("Aktif")){
                            compo.setForeground(new Color(0, 255, 140));
                            }
                            else if(status.equalsIgnoreCase("Pending"))
                            compo.setForeground(Color.ORANGE);
                        } else {
                            compo.setForeground(Color.RED);
                            
                        }
                        return compo;
                    }
        
        });
        
        //Table click
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            
            if(row >= 0) {
            selectedId = Integer.parseInt(model.getValueAt(row, 0).toString());
            txtNama.setText(model.getValueAt(row, 1).toString());
            txtEmail.setText(model.getValueAt(row, 2).toString());
            txtPhone.setText(model.getValueAt(row, 3).toString());
            cbStatus.setSelectedItem(model.getValueAt(row, 4).toString());
            }
        });
        
        return new JScrollPane(table);
    }
    
    //Simpan composer
    private void saveComposer() {
     
            try (Connection conn = DBHelper.connect()){
                PreparedStatement ps = conn.prepareStatement("INSERT INTO composer(name, email, phone, status) VALUES (?, ?, ?, ?)");
            
                ps.setString(1, txtNama.getText());
                ps.setString(2, txtEmail.getText());
                ps.setString(3, txtPhone.getText());
                ps.setString(4, cbStatus.getSelectedItem().toString());
                
                ps.executeUpdate();
                
                loadComposer();
                loadStatistic();
                clearForm();
                
            } catch(Exception e) {
            System.out.println("Gagal Menyimpan data..!" + e.getMessage());
            
             e.printStackTrace();
        
        }
   }
    
    //Update Composer
    private void updateComposer() {
    
        if(selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Silahkan Pilih data yang ingin di ubah");
            return;
        }
        
        try(Connection conn = DBHelper.connect()) {
            PreparedStatement ps = conn.prepareStatement("UPDATE composer SET name=?, email=?, phone=?, status=? WHERE id=?");
            
            ps.setString(1, txtNama.getText());
            ps.setString(2, txtEmail.getText());
            ps.setString(3, txtPhone.getText());
            ps.setString(4, cbStatus.getSelectedItem().toString());
            
            ps.setInt(5, selectedId);
            
            ps.executeUpdate();
            
            loadComposer();
            loadStatistic();
            clearForm();
        } catch(Exception e) {
            System.out.println("Gagal mengubah composer..!" + e.getMessage());
            e.printStackTrace();
        }
    }
    
    //Delete
    private void deleteComposer() {
        
        if(selectedId  == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin di hapus");
            return;
        }
        
        try(Connection conn = DBHelper.connect()) {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM composer WHERE id=?");
        
            ps.setInt(1, selectedId);
            ps.executeUpdate();
            
            loadComposer();
            loadStatistic();
            clearForm();
            
        }catch(Exception e) {
            System.out.println("Gagal menghapus composer" + e.getMessage());
            e.printStackTrace();
        }
    }
    
    //Clear Form
    private void clearForm() {
        txtNama.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        
        cbStatus.setSelectedItem(0);
        
        selectedId = -1;
    
    }
    
    //Load Composer
    private void loadComposer() {
        
        try(Connection conn = DBHelper.connect()) {
        
            model.setRowCount(0);
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM composer");
        
            while(rs.next()) {
                model.addRow(new Object []{
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("status")
                });
            
            }
        
        } catch(Exception e) {
            System.out.println("Gagal meload composer" + e.getMessage());
            e.printStackTrace();
        }
    
    }
    
    //search
    private void searchComposer() {
        
        try(Connection conn = DBHelper.connect()) {
            
            model.setRowCount(0);
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM composer WHERE name LIKE ?");
            
            ps.setString(1, "%" + txtSearch.getText() + "%");
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()) {
                model.addRow(new Object[] {
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("status")
                
                });
        
            }
        
        } catch(Exception e) {
            e.printStackTrace();
        
        }
    
    }
    
    //statistic
    private void loadStatistic() {
        
        try(Connection conn = DBHelper.connect()) {
            
            ResultSet rsTotal = conn.createStatement().executeQuery("SELECT COUNT(*) as total FROM composer");
            if(rsTotal.next()) {
                labelTotal.setText(rsTotal.getString("total"));
            }
            
            ResultSet rsAktif = conn.createStatement().executeQuery("SELECT COUNT(*) as total FROM composer WHERE status='Aktif'");
            if(rsAktif.next()) {
                labelAktif.setText(rsAktif.getString("total"));
            }
            
            ResultSet rsPending = conn.createStatement().executeQuery("SELECT COUNT(*) as total FROM composer WHERE status='Pending'");
            if(rsPending.next()) {
                labelPending.setText(rsPending.getString("total"));
            
            }
        
        } catch(Exception e) {
            e.printStackTrace();
        
        }
    
    }
}

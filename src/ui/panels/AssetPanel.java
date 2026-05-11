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
public class AssetPanel extends JPanel {
    
    private JTable table;
    private DefaultTableModel model;

    private JComboBox<String> cbComposer;
    private JComboBox<String> cbContract;

    private JTextField txtSongTitle;
    private JTextField txtGenre;
    private JTextField txtPlatform;
    private JTextField txtReleaseDate;
    private JTextField txtSearch;

    private JComboBox<String> cbStatus;

    private JLabel lblTotal;
    private JLabel lblActive;
    private JLabel lblSpotify;

    private int selectedId = -1;

    
     public AssetPanel(){

        initUI();

        loadComposer();

        loadContract();

        loadAssets();

        loadStatistics();
    }

    // =========================================
    // INIT UI
    // =========================================
    private void initUI(){

        setBackground(new Color(30,30,30));

        setLayout(new MigLayout(
                "wrap 1, fill, insets 20",
                "[grow]",
                "[]15[]15[grow]"
        ));

        add(createCards(), "growx");

        add(createTopPanel(), "growx");

        add(createTablePanel(), "grow");
    }

    // =========================================
    // CARDS
    // =========================================
    private JPanel createCards(){

        JPanel p = new JPanel(
                new GridLayout(1,3,15,15)
        );

        p.setOpaque(false);

        lblTotal = createCardLabel();
        lblActive = createCardLabel();
        lblSpotify = createCardLabel();

        p.add(card("Total Asset", lblTotal));
        p.add(card("Active Asset", lblActive));
        p.add(card("Spotify Asset", lblSpotify));

        return p;
    }

    private JLabel createCardLabel(){

        JLabel l = new JLabel("0");

        l.setForeground(Color.WHITE);

        l.setFont(
                new Font("Segoe UI", Font.BOLD,26)
        );

        return l;
    }

    private JPanel card(
            String title,
            JLabel value
    ){

        JPanel p = new JPanel(new BorderLayout());

        p.setBackground(new Color(42,42,42));

        p.setBorder(
                BorderFactory.createEmptyBorder(
                        15,15,15,15
                )
        );

        JLabel t = new JLabel(title);

        t.setForeground(Color.GRAY);

        p.add(t, BorderLayout.NORTH);

        p.add(value, BorderLayout.CENTER);

        return p;
    }

    // =========================================
    // TOP PANEL
    // =========================================
    private JPanel createTopPanel(){

        JPanel p = new JPanel(new MigLayout("fillx","[grow][350!]", "[]"));

        p.setOpaque(false);

        p.add(createFormPanel(), "grow");

        p.add(createSearchPanel(), "growy");

        return p;
    }

    // =========================================
    // FORM PANEL
    // =========================================
    private JPanel createFormPanel(){

        JPanel p = new JPanel(new MigLayout("wrap 2, fillx","[130!][grow]", "[]"));

        p.setBackground(new Color(42,42,42));

        p.setBorder(BorderFactory.createTitledBorder("Master Asset"));

        cbComposer = new JComboBox<>();
        cbContract = new JComboBox<>();

        txtSongTitle = new JTextField();
        txtGenre = new JTextField();
        txtPlatform = new JTextField();
        txtReleaseDate = new JTextField();

        cbStatus = new JComboBox<>(
                new String[]{
                        "Active",
                        "Inactive"
                }
        );

        p.add(new JLabel("Composer"));
        p.add(cbComposer, "growx");

        p.add(new JLabel("Contract"));
        p.add(cbContract, "growx");

        p.add(new JLabel("Song Title"));
        p.add(txtSongTitle, "growx");

        p.add(new JLabel("Genre"));
        p.add(txtGenre, "growx");

        p.add(new JLabel("Platform"));
        p.add(txtPlatform, "growx");

        p.add(new JLabel("Release Date"));
        p.add(txtReleaseDate, "growx");

        p.add(new JLabel("Status"));
        p.add(cbStatus, "growx");

        JButton btnSave = new JButton("Save");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");

        btnSave.addActionListener(e -> saveAsset());

        btnUpdate.addActionListener(e -> updateAsset());

        btnDelete.addActionListener(e -> deleteAsset());

        btnClear.addActionListener(e -> clearForm());

        p.add(btnSave, "split 4, growx");
        p.add(btnUpdate, "growx");
        p.add(btnDelete, "growx");
        p.add(btnClear, "growx");

        return p;
    }

    // =========================================
    // SEARCH PANEL
    // =========================================
    private JPanel createSearchPanel(){

        JPanel p = new JPanel(
                new MigLayout("wrap 1, fill")
        );

        p.setBackground(new Color(42,42,42));

        p.setBorder(
                BorderFactory.createTitledBorder(
                        "Search Asset"
                )
        );

        txtSearch = new JTextField();

        txtSearch.addKeyListener(
                new java.awt.event.KeyAdapter(){

                    public void keyReleased(
                            java.awt.event.KeyEvent e
                    ){
                        searchAsset();
                    }
                }
        );

        p.add(new JLabel("Search Song"));

        p.add(txtSearch, "growx");

        return p;
    }

    // =========================================
    // TABLE
    // =========================================
    private JScrollPane createTablePanel(){

        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Composer",
                        "Contract",
                        "Song",
                        "Genre",
                        "Platform",
                        "Release",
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

                        Component c =
                                super.getTableCellRendererComponent(
                                        table,
                                        value,
                                        isSelected,
                                        hasFocus,
                                        row,
                                        column
                                );

                        c.setBackground(
                                row % 2 == 0
                                        ? new Color(45,45,45)
                                        : new Color(35,35,35)
                        );

                        c.setForeground(Color.WHITE);

                        return c;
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

                        cbContract.setSelectedItem(
                                model.getValueAt(row,2).toString()
                        );

                        txtSongTitle.setText(
                                model.getValueAt(row,3).toString()
                        );

                        txtGenre.setText(
                                model.getValueAt(row,4).toString()
                        );

                        txtPlatform.setText(
                                model.getValueAt(row,5).toString()
                        );

                        txtReleaseDate.setText(
                                model.getValueAt(row,6).toString()
                        );

                        cbStatus.setSelectedItem(
                                model.getValueAt(row,7).toString()
                        );
                    }
                });

        return new JScrollPane(table);
    }

    // =========================================
    // LOAD COMPOSER
    // =========================================
    private void loadComposer(){

        try(Connection c = DBHelper.connect()){

            ResultSet rs = c.createStatement()
                    .executeQuery(
                            "SELECT name FROM composer"
                    );

            while(rs.next()){

                cbComposer.addItem(
                        rs.getString("name")
                );
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // =========================================
    // LOAD CONTRACT
    // =========================================
    private void loadContract(){

        try(Connection c = DBHelper.connect()){

            ResultSet rs = c.createStatement().executeQuery("SELECT kode_contract FROM contracts");

            while(rs.next()){

                cbContract.addItem(rs.getString("kode_contract"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // =========================================
    // SAVE
    // =========================================
    private void saveAsset(){

        try(Connection c = DBHelper.connect()){

            // composer id
            PreparedStatement psComposer =
                    c.prepareStatement(
                            "SELECT id FROM composer WHERE name=?"
                    );

            psComposer.setString(
                    1,
                    cbComposer.getSelectedItem().toString()
            );

            ResultSet rsComposer =
                    psComposer.executeQuery();

            int composerId = 0;

            if(rsComposer.next()){
                composerId = rsComposer.getInt("id");
            }

            // contract id
            PreparedStatement psContract =
                    c.prepareStatement(
                            "SELECT id FROM contracts WHERE kode_contract=?"
                    );

            psContract.setString(
                    1,
                    cbContract.getSelectedItem().toString()
            );

            ResultSet rsContract =
                    psContract.executeQuery();

            int contractId = 0;

            if(rsContract.next()){
                contractId = rsContract.getInt("id");
            }

            PreparedStatement ps = c.prepareStatement("INSERT INTO assets(composer_id, contract_id, judul_lagu, genre, platform, tanggal_release, status) VALUES (?,?,?,?,?,?,?)"
            );

            ps.setInt(1, composerId);
            ps.setInt(2, contractId);

            ps.setString(3, txtSongTitle.getText());
            ps.setString(4, txtGenre.getText());
            ps.setString(5, txtPlatform.getText());
            ps.setString(6, txtReleaseDate.getText());

            ps.setString(
                    7,
                    cbStatus.getSelectedItem().toString()
            );

            ps.executeUpdate();

            loadAssets();

            loadStatistics();

            clearForm();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // =========================================
    // UPDATE
    // =========================================
    private void updateAsset(){

        if(selectedId == -1){

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data yang ingin di ubah..!"
            );

            return;
        }

        try(Connection c = DBHelper.connect()){

            PreparedStatement psComposer =
                    c.prepareStatement(
                            "SELECT id FROM composer WHERE name=?"
                    );

            psComposer.setString(
                    1,
                    cbComposer.getSelectedItem().toString()
            );

            ResultSet rsComposer =
                    psComposer.executeQuery();

            int composerId = 0;

            if(rsComposer.next()){
                composerId = rsComposer.getInt("id");
            }

            PreparedStatement psContract =
                    c.prepareStatement(
                            "SELECT id FROM contracts WHERE kode_kontrak=?"
                    );

            psContract.setString(
                    1,
                    cbContract.getSelectedItem().toString()
            );

            ResultSet rsContract =
                    psContract.executeQuery();

            int contractId = 0;

            if(rsContract.next()){
                contractId = rsContract.getInt("id");
            }

            PreparedStatement ps = c.prepareStatement(
                    "UPDATE assets SET composer_id=?, contract_id=?, judul_lagu=?, genre=?, platform=?, tanggal_release=?, status=? WHERE id=?"
            );

            ps.setInt(1, composerId);
            ps.setInt(2, contractId);

            ps.setString(3, txtSongTitle.getText());
            ps.setString(4, txtGenre.getText());
            ps.setString(5, txtPlatform.getText());
            ps.setString(6, txtReleaseDate.getText());

            ps.setString(
                    7,
                    cbStatus.getSelectedItem().toString()
            );

            ps.setInt(8, selectedId);

            ps.executeUpdate();

            loadAssets();

            loadStatistics();

            clearForm();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // =========================================
    // DELETE
    // =========================================
    private void deleteAsset(){

        if(selectedId == -1){

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data yang ingin anda hapus!"
            );

            return;
        }

        try(Connection c = DBHelper.connect()){

            PreparedStatement ps = c.prepareStatement(
                    "DELETE FROM assets WHERE id=?"
            );

            ps.setInt(1, selectedId);

            ps.executeUpdate();

            loadAssets();

            loadStatistics();

            clearForm();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // =========================================
    // CLEAR
    // =========================================
    private void clearForm(){

        txtSongTitle.setText("");
        txtGenre.setText("");
        txtPlatform.setText("");
        txtReleaseDate.setText("");

        cbStatus.setSelectedIndex(0);

        selectedId = -1;
    }

    // =========================================
    // LOAD DATA
    // =========================================
    private void loadAssets(){

        try(Connection c = DBHelper.connect()){

            model.setRowCount(0);

            ResultSet rs = c.createStatement()
                    .executeQuery(
                            "SELECT assets.id, composer.name, contracts.kode_contract, judul_lagu, genre, platform, tanggal_release, assets.status " +
                                    "FROM assets " +
                                    "JOIN composer ON composer.id = assets.composer_id " +
                                    "JOIN contracts ON contracts.id = assets.contract_id"
                    );

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6),
                        rs.getString(7),
                        rs.getString(8)
                });
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // =========================================
    // SEARCH
    // =========================================
    private void searchAsset(){

        try(Connection c = DBHelper.connect()){

            model.setRowCount(0);

            PreparedStatement ps = c.prepareStatement(
                    "SELECT assets.id, composer.name, contracts.kode_contract, judul_lagu, genre, platform, tanggal_release, assets.status " +
                            "FROM assets " +
                            "JOIN composer ON composer.id = assets.composer_id " +
                            "JOIN contracts ON contracts.id = assets.contract_id " +
                            "WHERE judul_lagu LIKE ?"
            );

            ps.setString(
                    1,
                    "%" + txtSearch.getText() + "%"
            );

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6),
                        rs.getString(7),
                        rs.getString(8)
                });
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // =========================================
    // STATISTICS
    // =========================================
    private void loadStatistics(){

        try(Connection c = DBHelper.connect()){

            ResultSet rsTotal = c.createStatement()
                    .executeQuery(
                            "SELECT COUNT(*) as total FROM assets"
                    );

            if(rsTotal.next()){
                lblTotal.setText(
                        rsTotal.getString("total")
                );
            }

            ResultSet rsActive = c.createStatement()
                    .executeQuery(
                            "SELECT COUNT(*) as total FROM assets WHERE status='Active'"
                    );

            if(rsActive.next()){
                lblActive.setText(
                        rsActive.getString("total")
                );
            }

            ResultSet rsSpotify = c.createStatement()
                    .executeQuery(
                            "SELECT COUNT(*) as total FROM assets WHERE platform='Spotify'"
                    );

            if(rsSpotify.next()){
                lblSpotify.setText(
                        rsSpotify.getString("total")
                );
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

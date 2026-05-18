/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.panels;

import config.DBHelper;

import dao.AssetDao;
import dao.ComposerDao;
import dao.ContractDao;
import model.Asset;
import model.Composer;
import model.Contract;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author AhmajiST
 */
public class AssetPanel extends JPanel {
    
    private JTable table;
    private DefaultTableModel model;

    private JComboBox<String> cbComposer;
    private JComboBox<String> cbContract;

    private JTextField txtJudulLagu;
    private JTextField txtGenre;
    private JTextField txtPlatform;
    private JTextField txtTanggalRelease;
    private JTextField txtSearch;

    private JComboBox<String> cbStatus;

    private JLabel labelTotal;
    private JLabel labelAktif;
    private JLabel labelNonAktif;

    private int selectedId = -1;
    
    
    private AssetDao assetDao = new AssetDao();
    private ComposerDao composerDao = new ComposerDao();
    private ContractDao contractDao = new ContractDao();
    
     public AssetPanel(){

        initUI();
        loadComposer();
        loadContract();
        loadAsset();
        loadStatistic();
    }

     //Init UI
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

   //Panel cards
    private JPanel createCards(){

        JPanel panel = new JPanel(new GridLayout(1,3,15,15));

        panel.setOpaque(false);

        labelTotal = createCardLabel();
        labelAktif = createCardLabel();
        labelNonAktif = createCardLabel();

        panel.add(card("Total Asset", labelTotal));
        panel.add(card("Asset Aktif", labelAktif));
        panel.add(card("Asset Non Aktif", labelNonAktif));

        return panel;
    }
    
    //Label card
    private JLabel createCardLabel(){

        JLabel label = new JLabel("0");
        
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD,26));

        return label;
    }

    //JPanel Card Title
    private JPanel card(String title, JLabel value){

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(new Color(42,42,42));
        panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JLabel labelTitle = new JLabel(title);

        labelTitle.setForeground(Color.GRAY);
        panel.add(labelTitle, BorderLayout.NORTH);
        panel.add(value, BorderLayout.CENTER);

        return panel;
    }

    //JPanel TOP
    private JPanel createTopPanel(){

        JPanel panel = new JPanel(new MigLayout("fillx, insets 0","[grow, fill]10[pref!]","[]"));
        panel.setOpaque(false);
        panel.add(createFormPanel(), "grow");
        panel.add(createSearchPanel(), "growy");

        return panel;
    }

    //Form Panel
    private JPanel createFormPanel(){

        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx","[130!][grow]", "[]"));

        panel.setBackground(new Color(42,42,42));

        panel.setBorder(BorderFactory.createTitledBorder("Master Asset"));

        cbComposer = new JComboBox<>();
        cbContract = new JComboBox<>();

        txtJudulLagu = new JTextField();
        txtGenre = new JTextField();
        txtPlatform = new JTextField();
        txtTanggalRelease = new JTextField();

        cbStatus = new JComboBox<>(new String[]{"Active", "Inactive"});
        
        panel.add(new JLabel("Composer"));
        panel.add(cbComposer, "growx");

        panel.add(new JLabel("Contract"));
        panel.add(cbContract, "growx");

        panel.add(new JLabel("Song Title"));
        panel.add(txtJudulLagu, "growx");

        panel.add(new JLabel("Genre"));
        panel.add(txtGenre, "growx");

        panel.add(new JLabel("Platform"));
        panel.add(txtPlatform, "growx");

        panel.add(new JLabel("Release Date"));
        panel.add(txtTanggalRelease, "growx");

        panel.add(new JLabel("Status"));
        panel.add(cbStatus, "growx");

        JButton btnSave = createButton("Simpan", new Color(0,120,215));
        JButton btnUpdate = createButton("Ubah", new Color(255,140,0));
        JButton btnDelete = createButton("Delete", new Color(220,53,69));
        JButton btnClear = createButton("Clear", new Color(0,100,0));

        btnSave.addActionListener(e -> saveAsset());
        btnUpdate.addActionListener(e -> updateAsset());
        btnDelete.addActionListener(e -> deleteAsset());
        btnClear.addActionListener(e -> clearForm());

        panel.add(btnSave, "split 4, growx");
        panel.add(btnUpdate, "growx");
        panel.add(btnDelete, "growx");
        panel.add(btnClear, "growx");

        return panel;
    }

    //Search Panel
    private JPanel createSearchPanel(){

        JPanel panel = new JPanel(new MigLayout("wrap 1, fill"));

        panel.setBackground(new Color(42,42,42));
        panel.setBorder(BorderFactory.createTitledBorder("Pencarian"));

        txtSearch = new JTextField();

        txtSearch.addKeyListener(new java.awt.event.KeyAdapter(){

                    public void keyReleased(
                            java.awt.event.KeyEvent e
                    ){
                        searchAsset();
                    }
                }
        );

        panel.add(new JLabel("Search Asset"));
        panel.add(txtSearch, "growx");

        return panel;
    }

    //Table panel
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

        table.setRowHeight(32);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0,0));
        table.setBackground(new Color(35,35,35));
        table.setForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(45,45,45));
        table.getTableHeader().setForeground(Color.WHITE);
        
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

                        Component compo =
                                super.getTableCellRendererComponent(
                                        table,
                                        value,
                                        isSelected,
                                        hasFocus,
                                        row,
                                        column
                                );
                        
                        
                         if(!isSelected) {

                           compo.setBackground(row % 2 == 0 ? new Color(45,45,45) : new Color(35,35,35));
                        }

                        compo.setForeground(Color.WHITE);

                        return compo;
                    }
                }
        );

        table.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row = table.getSelectedRow();

                    if(row >= 0){

                        selectedId = Integer.parseInt(model.getValueAt(row,0).toString());
                        cbComposer.setSelectedItem(model.getValueAt(row,1).toString());
                        cbContract.setSelectedItem(model.getValueAt(row,2).toString());
                        txtJudulLagu.setText(model.getValueAt(row,3).toString());
                        txtGenre.setText(model.getValueAt(row,4).toString());
                        txtPlatform.setText(model.getValueAt(row,5).toString());
                        txtTanggalRelease.setText(model.getValueAt(row,6).toString());
                        cbStatus.setSelectedItem(model.getValueAt(row,7).toString());
                    }
                });

        return new JScrollPane(table);
    }

    //createLabel
    private JLabel createLabel(String text) {
        
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        return label;
    }

    //createButton
    private JButton createButton(String text, Color color) {

        JButton button =new JButton(text);

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor( Cursor.HAND_CURSOR));

        return button;
    }
    
    //Load Composer
    private void loadComposer() {

        cbComposer.removeAllItems();

        List<Composer> list = composerDao.getAll();

        for(Composer composer : list) {

            cbComposer.addItem(composer.getName());
        }
    }
    
    //Load Contract
     private void loadContract() {

        cbContract.removeAllItems();

        List<Contract> list = contractDao.getAll();

        for(Contract contract : list) {

            cbContract.addItem(contract.getKodeContract());
        }
    }
    
    //save
     private void saveAsset() {

        Asset asset = new Asset();
        Composer composer =  new Composer();
        Contract contract = new Contract();
        
        int composerId = composerDao.getIdByName(cbComposer.getSelectedItem().toString());
        int contractId = contractDao.getByKode(cbContract.getSelectedItem().toString()).getId();

        composer.setId(composerId);
        contract.setId(contractId);
        asset.setJudulLagu(txtJudulLagu.getText());
        asset.setGenre(txtGenre.getText());
        asset.setPlatform(txtPlatform.getText());
        asset.setTanggalRelease(LocalDate.parse(txtTanggalRelease.getText()));
        asset.setStatus(cbStatus.getSelectedItem().toString());

        if(assetDao.insert(asset)) {

            JOptionPane.showMessageDialog(this,"Asset berhasil disimpan");

            loadAsset();
            loadStatistic();
            clearForm();
        }
    }
     
     //Update Asset
     private void updateAsset() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(this, "Pilih asset terlebih dahulu");

            return;
        }

        Asset asset = new Asset();
        Composer composer =  new Composer();
        Contract contract = new Contract();

        asset.setId(selectedId);

        int composerId = composerDao.getIdByName(cbComposer.getSelectedItem().toString());
        int contractId = contractDao.getByKode(cbContract.getSelectedItem().toString()).getId();

        asset.setComposer(composer);
        asset.setContract(contract);
        asset.setJudulLagu(txtJudulLagu.getText());

        asset.setGenre(txtGenre.getText());
        asset.setPlatform(txtPlatform.getText());
        asset.setTanggalRelease(LocalDate.parse(txtTanggalRelease.getText()));

        asset.setStatus(cbStatus.getSelectedItem().toString());

        if(assetDao.update(asset)) {

            JOptionPane.showMessageDialog(this,"Asset berhasil diupdate");

            loadAsset();
            loadStatistic();
            clearForm();
        }
    }
     

   //Delete
     private void deleteAsset() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(this, "Pilih asset terlebih dahulu");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus?", "Konfirmasi",
                        JOptionPane.YES_NO_OPTION);

        if(confirm == JOptionPane.YES_OPTION) {

            if(assetDao.delete(selectedId)) {

                JOptionPane.showMessageDialog(this, "Asset berhasil dihapus");

                loadAsset();
                loadStatistic();
                clearForm();
            }
        }
    }

    //Clear from
    private void clearForm(){

        txtJudulLagu.setText("");
        txtGenre.setText("");
        txtPlatform.setText("");
        txtTanggalRelease.setText("");
        cbStatus.setSelectedIndex(0);
        selectedId = -1;

        table.clearSelection();
    }

    //Load Asset
    private void loadAsset(){

       model.setRowCount(0);

        List<Asset> list = assetDao.getAll();

        for(Asset asset : list) {

            String composerName = composerDao.getNameById(asset.getComposer().getId());
            String contractName = contractDao.getById(asset.getContract().getId().getKodeContract();

            model.addRow(new Object[]{

                    asset.getAssetId(),

                    composerName,

                    contractName,

                    asset.getJudulLagu(),

                    asset.getGenre(),

                    asset.getPlatform(),

                    asset.getTanggalRelease(),

                    asset.getStatus()
            });
        }
    }

    //Search Asset
    private void searchAsset(){

        model.setRowCount(0);

        List<Asset> list = assetDao.search(txtSearch.getText() );

        for(Asset asset : list) {

            String composerName = composerDao.getNameById(asset.getComposer().getId());
            String contractName = contractDao.getById(asset.getContract().getId().getKodeContract());

            model.addRow(new Object[]{

                    asset.getAssetId(),

                    composerName,
                    contractName,
                    asset.getJudulLagu(),
                    asset.getGenre(),
                    asset.getPlatform(),
                    asset.getTanggalRelease(),
                    asset.getStatus()
            });
        }
    }

    //Load Statistic
    private void loadStatistic(){

        List<Asset> list =assetDao.getAll();

        int total = list.size();
        int aktif = 0;
        int nonAktif = 0;

        for(Asset asset : list) {

            if(asset.getStatus().equalsIgnoreCase("Aktif")) {
                aktif++;
            }

            if(asset.getStatus().equalsIgnoreCase("Non Aktif")) {
                nonAktif++;
            }
        }

        labelTotal.setText(String.valueOf(total));
        labelAktif.setText(String.valueOf(aktif));
        labelNonAktif.setText(String.valueOf(nonAktif));
    }
}

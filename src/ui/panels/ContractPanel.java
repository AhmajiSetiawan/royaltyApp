/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.panels;

import dao.ComposerDao;
import dao.ContractDao;
import model.Composer;
import model.Contract;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 *
 * @author AhmajiST
 */
public class ContractPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    private JComboBox<String> cbComposer;
    private JTextField txtKodeContract;
    private JTextField txtRoyaltyRate;
    private JTextField txtMulaiContract;
    private JTextField txtAkhirContract;
    private JTextField txtSearch;

    private JComboBox<String> cbStatus;

    private JLabel labelTotal;
    private JLabel labelAktif;
    private JLabel labelExpired;

    private int selectedId = -1;

    private ContractDao contractDao = new ContractDao();
    private ComposerDao composerDao = new ComposerDao();

    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public ContractPanel() {

        initUI();

        loadComposer();
        loadContract();

        loadStatistic();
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
    private JPanel createCards() {

        JPanel panel = new JPanel(
                new GridLayout(1, 3, 15, 15)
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
    private JLabel createCardLabel() {

        JLabel label = new JLabel("0");

        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 26));

        return label;
    }

    //Panel card
    private JPanel card(String title, JLabel value) {

        JPanel panel = new JPanel(new BorderLayout());
        
        panel.setBackground(new Color(42, 42, 42));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel labeltitle = new JLabel(title);
        labeltitle.setForeground(Color.GRAY);

        panel.add(labeltitle, BorderLayout.NORTH);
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

    //Form Panel
    private JPanel createFormPanel() {

        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx", "[130!][grow]", ""));

        panel.setBackground(new Color(42, 42, 42));
      
        TitledBorder border = BorderFactory.createTitledBorder("Form Contract");
        border.setTitleColor(Color.WHITE);
        panel.setBorder(border);

        cbComposer = new JComboBox<>();

        txtKodeContract = new JTextField();
        txtRoyaltyRate = new JTextField();

        txtMulaiContract = new JTextField();
        txtAkhirContract = new JTextField();

        cbStatus = new JComboBox<>(new String[]{

                "Active",
                "Expired",
                "Pending"
        });

        panel.add(createLabel("Composer"));
        panel.add(cbComposer, "growx");
        panel.add(createLabel("Contract Code"));
        panel.add(txtKodeContract, "growx");
        panel.add(createLabel("Royalty"));
        panel.add(txtRoyaltyRate, "growx");
        panel.add(createLabel("Mulai Contract"));
        panel.add(txtMulaiContract, "growx");
        panel.add(createLabel("Akhir Contract"));
        panel.add(txtAkhirContract, "growx");
        panel.add(createLabel("Status"));
        panel.add(cbStatus, "growx");

        JButton btnSave = createButton("Simpan", new Color(0, 120, 215));

        JButton btnUpdate = createButton("Ubah", new Color(255, 140, 0));

        JButton btnDelete = createButton("Delete", new Color(220, 53, 69));

        JButton btnClear = createButton("Clear", new Color(0, 100, 0));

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

        JPanel panel = new JPanel(
                new MigLayout("wrap 1, fillx, insets 15")
        );

        panel.setBackground(new Color(42, 42, 42));
        TitledBorder border = BorderFactory.createTitledBorder("Pencarian");
        border.setTitleColor(Color.WHITE);
        panel.setBorder(border);
        txtSearch = new JTextField();
        txtSearch.addKeyListener(
                new java.awt.event.KeyAdapter() {

                    public void keyReleased(
                            java.awt.event.KeyEvent e
                    ) {

                        searchContract();
                    }
                }
        );

        panel.add(createLabel("Cari Contract"));
        panel.add(txtSearch, "growx");

        return panel;
    }

    //Table
    private JScrollPane createTablePanel() {

        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Composer",
                        "Code",
                        "Royalty",
                        "Mulai",
                        "Akhir",
                        "Status"
                }, 0
        );

        table = new JTable(model);
        table.setRowHeight(32);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setBackground(new Color(35, 35, 35));
        table.setForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(45, 45, 45));

        table.getTableHeader().setForeground(Color.WHITE);

        table.setDefaultRenderer(
                Object.class,
                new DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable table,
                            Object value,
                            boolean isSelected,
                            boolean hasFocus,
                            int row,
                            int column
                    ) {

                        Component compo =
                                super.getTableCellRendererComponent(
                                        table,
                                        value,
                                        isSelected,
                                        hasFocus,
                                        row,
                                        column
                                );

                        if (!isSelected) {

                            compo.setBackground(row % 2 == 0 ? new Color(45, 45, 45) : 
                                                new Color(35, 35, 35));

                            compo.setForeground(Color.WHITE);
                        }

                        if (column == 6) {

                            String status = value.toString();

                            if (status.equalsIgnoreCase("Active")) {

                                compo.setForeground(new Color(0, 255, 140));

                            } else if (
                                    status.equalsIgnoreCase("Pending")
                            ) {

                                compo.setForeground(Color.ORANGE);

                            } else {

                                compo.setForeground( new Color(255, 90, 90));
                            }
                        }

                        return compo;
                    }
                }
        );

        table.getSelectionModel().addListSelectionListener(e -> {

                    int row = table.getSelectedRow();

                    if (row >= 0) {

                        selectedId = Integer.parseInt(model.getValueAt(row, 0).toString());
                        cbComposer.setSelectedItem(model.getValueAt(row, 1).toString());
                        txtKodeContract.setText(model.getValueAt(row, 2).toString());
                        txtRoyaltyRate.setText(model.getValueAt(row, 3).toString());
                        txtMulaiContract.setText(model.getValueAt(row, 4).toString());
                        txtAkhirContract.setText(model.getValueAt(row, 5).toString());
                        cbStatus.setSelectedItem(model.getValueAt(row, 6).toString());
                    }
                });

        return new JScrollPane(table);
    }

    //Label
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setForeground(Color.WHITE);

        return label;
    }

    //Button
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(color);

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    //Load Composer
    private void loadComposer() {

        cbComposer.removeAllItems();

        List<Composer> list = composerDao.getAll();

        for (Composer composer : list) {

            cbComposer.addItem(composer.getName());
        }
    }

    //Simpan Contract
    private void saveContract() {

    try {

        Composer selected = (Composer) cbComposer.getSelectedItem();

        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Pilih composer dulu");
            return;
        }

        Contract contract = new Contract();

        contract.setId(selected.getId());
        contract.setKodeContract(txtKodeContract.getText());
        contract.setRoyaltyRate(Double.parseDouble(txtRoyaltyRate.getText()));
        contract.setMulaiContract(LocalDate.parse(txtMulaiContract.getText(), formatter));
        contract.setAkhirContract(LocalDate.parse(txtAkhirContract.getText(), formatter));
        contract.setStatus(cbStatus.getSelectedItem().toString());

        if (contractDao.insert(contract)) {

            JOptionPane.showMessageDialog(this, "Contract berhasil disimpan");

            loadContract();
            clearForm();

        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan contract");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error input: " + e.getMessage());
    }
}

    private void updateContract() {

        if (selectedId == -1) {

            JOptionPane.showMessageDialog(this, "Pilih contract terlebih dahulu");
            return;
        }

        try {
            
            Composer selected = (Composer) cbComposer.getSelectedItem();

            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Pilih composer dulu");
                return;
            }

            Contract contract = new Contract();

            contract.setId(selectedId);
            contract.setId(selected.getId());
            contract.setKodeContract(txtKodeContract.getText());
            contract.setRoyaltyRate(Double.parseDouble(txtRoyaltyRate.getText()));
            contract.setMulaiContract(LocalDate.parse(txtMulaiContract.getText(), formatter));
            contract.setAkhirContract(LocalDate.parse(txtAkhirContract.getText(), formatter));
            contract.setStatus(cbStatus.getSelectedItem().toString());

            if (contractDao.update(contract)) {
                JOptionPane.showMessageDialog(this, "Contract berhasil diupdate");

                loadContract();
                loadStatistic();
                clearForm();

            } else {

                JOptionPane.showMessageDialog(this, "Gagal update contract"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Input tidak valid!\n\n" + e.getMessage());
        }
    }

    //Delete contract
    private void deleteContract() {

        if (selectedId == -1) {

            JOptionPane.showMessageDialog(this,"Pilih contract terlebih dahulu");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            if (contractDao.delete(selectedId)) {

                JOptionPane.showMessageDialog(this, "Contract berhasil dihapus");

                loadContract();
                loadStatistic();
                clearForm();
            }
        }
    }

    private void clearForm() {
        
        
        txtKodeContract.setText("");
        txtRoyaltyRate.setText("");
        txtMulaiContract.setText("");
        txtAkhirContract.setText("");
        cbStatus.setSelectedIndex(0);
        selectedId = -1;
        table.clearSelection();
    }

   //load Contract
    private void loadContract() {

        model.setRowCount(0);

        List<Contract> list = contractDao.getAll();

        for (Contract contract : list) {

            Composer composer = composerDao.getById(contract.getId());

            model.addRow(new Object[]{

                    contract.getId(),
                    composer != null ? composer : "", 
                    contract.getKodeContract(),
                    contract.getRoyaltyRate(),
                    contract.getMulaiContract(),
                    contract.getAkhirContract(),
                    contract.getStatus()
            });
        }
    }

    private void searchContract() {

        model.setRowCount(0);

        List<Contract> list =
                contractDao.search(txtSearch.getText());

        for (Contract contract : list) {

            Composer composer = composerDao.getById(contract.getId());

            model.addRow(new Object[]{

                    contract.getId(),
                    composer != null ? composer : "",
                    contract.getKodeContract(),
                    contract.getRoyaltyRate(),
                    contract.getMulaiContract(),
                    contract.getAkhirContract(),
                    contract.getStatus()
            });
        }
    }

    private void loadStatistic() {

        List<Contract> list = contractDao.getAll();

        int total = list.size();
        int aktif = 0;
        int expired = 0;
        
        for (Contract contract : list) {

            if (contract.getStatus().equalsIgnoreCase("Active")) {
                aktif++;
            }

            if (contract.getStatus().equalsIgnoreCase("Expired")) {
                expired++;
            }
        }

        labelTotal.setText(String.valueOf(total));
        labelAktif.setText(String.valueOf(aktif));
        labelExpired.setText(String.valueOf(expired));
    }
}
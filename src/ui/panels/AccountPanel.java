package ui.panels;

import config.DBHelper;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.sql.*;

public class AccountPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtNama;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JTextField txtSearch;

    private JComboBox<String> cbRole;
    private JComboBox<String> cbStatus;

    private JLabel labelTotal;
    private JLabel labelAktif;
    private JLabel labelAdmin;

    private int selectedId = -1;

    public AccountPanel() {

        initUI();
        loadAccount();
        loadStatistic();
    }

    // INIT UI
    private void initUI() {

        setBackground(new Color(30, 30, 30));

        setLayout(new MigLayout(
                "wrap 1, fill, insets 20",
                "[grow]",
                "[]15[]15[grow]"
        ));

        add(createCards(), "growx");
        add(createTopPanel(), "growx");
        add(createTablePanel(), "grow");
    }

    // CARD
    private JPanel createCards() {

        JPanel panel = new JPanel(new GridLayout(1, 3, 15, 15));

        panel.setOpaque(false);

        labelTotal = createCardLabel();
        labelAktif = createCardLabel();
        labelAdmin = createCardLabel();

        panel.add(card("Total Account", labelTotal));
        panel.add(card("Status Aktif", labelAktif));
        panel.add(card("Admin", labelAdmin));

        return panel;
    }

    private JLabel createCardLabel() {

        JLabel label = new JLabel("0");

        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 26));

        return label;
    }

    private JPanel card(String title, JLabel value) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(new Color(42, 42, 42));

        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setForeground(Color.GRAY);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(value, BorderLayout.CENTER);

        return panel;
    }

    // TOP PANEL
    private JPanel createTopPanel() {

        JPanel panel = new JPanel(
                new MigLayout("fillx", "[grow][350!]", "[]")
        );

        panel.setOpaque(false);

        panel.add(createFormPanel(), "grow");
        panel.add(createSearchPanel(), "growy");

        return panel;
    }

    // FORM PANEL
    private JPanel createFormPanel() {

        JPanel panel = new JPanel(
                new MigLayout("wrap 2, fillx", "[120!][grow]", "[]")
        );

        panel.setBackground(new Color(42, 42, 42));

        panel.setBorder(
                BorderFactory.createTitledBorder("Master Account")
        );

        txtNama = new JTextField();
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        cbRole = new JComboBox<>(new String[]{
                "Admin",
                "Finance",
                "Staff"
        });

        cbStatus = new JComboBox<>(new String[]{
                "Aktif",
                "Non Aktif"
        });

        panel.add(new JLabel("Nama"));
        panel.add(txtNama, "growx");

        panel.add(new JLabel("Username"));
        panel.add(txtUsername, "growx");

        panel.add(new JLabel("Password"));
        panel.add(txtPassword, "growx");

        panel.add(new JLabel("Role"));
        panel.add(cbRole, "growx");

        panel.add(new JLabel("Status"));
        panel.add(cbStatus, "growx");

        JButton btnSave = new JButton("Simpan");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");

        btnSave.addActionListener(e -> saveAccount());
        btnUpdate.addActionListener(e -> updateAccount());
        btnDelete.addActionListener(e -> deleteAccount());
        btnClear.addActionListener(e -> clearForm());

        panel.add(btnSave, "split 4, growx");
        panel.add(btnUpdate, "growx");
        panel.add(btnDelete, "growx");
        panel.add(btnClear, "growx");

        return panel;
    }

    // SEARCH PANEL
    private JPanel createSearchPanel() {

        JPanel panel = new JPanel(
                new MigLayout("wrap 1, fill")
        );

        panel.setBackground(new Color(42, 42, 42));

        panel.setBorder(
                BorderFactory.createTitledBorder("Pencarian")
        );

        txtSearch = new JTextField();

        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {

            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                searchAccount();
            }
        });

        panel.add(new JLabel("Cari Account"));
        panel.add(txtSearch, "growx");

        return panel;
    }

    // TABLE
    private JScrollPane createTablePanel() {

        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Nama",
                        "Username",
                        "Role",
                        "Status"
                },
                0
        );

        table = new JTable(model);

        table.setRowHeight(30);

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

                        compo.setBackground(
                                row % 2 == 0
                                        ? new Color(45, 45, 45)
                                        : new Color(35, 35, 35)
                        );

                        compo.setForeground(Color.WHITE);

                        return compo;
                    }
                }
        );

        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if(row >= 0) {

                selectedId = Integer.parseInt(
                        model.getValueAt(row, 0).toString()
                );

                txtNama.setText(
                        model.getValueAt(row, 1).toString()
                );

                txtUsername.setText(
                        model.getValueAt(row, 2).toString()
                );

                cbRole.setSelectedItem(
                        model.getValueAt(row, 3).toString()
                );

                cbStatus.setSelectedItem(
                        model.getValueAt(row, 4).toString()
                );
            }
        });

        return new JScrollPane(table);
    }

    // SAVE
    private void saveAccount() {

        try(Connection conn = DBHelper.connect()) {

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO accounts(name, username, password, role, status) VALUES (?, ?, ?, ?, ?)"
            );

            ps.setString(1, txtNama.getText());
            ps.setString(2, txtUsername.getText());
            ps.setString(3, String.valueOf(txtPassword.getPassword()));
            ps.setString(4, cbRole.getSelectedItem().toString());
            ps.setString(5, cbStatus.getSelectedItem().toString());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Account berhasil disimpan");

            loadAccount();
            loadStatistic();
            clearForm();

        } catch(Exception e) {

            System.out.println(
                    "Gagal menambahkan account " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // UPDATE
    private void updateAccount() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(this,
                    "Pilih account terlebih dahulu!");

            return;
        }

        try(Connection conn = DBHelper.connect()) {

            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE accounts SET name=?, username=?, password=?, role=?, status=? WHERE id=?"
            );

            ps.setString(1, txtNama.getText());
            ps.setString(2, txtUsername.getText());
            ps.setString(3, String.valueOf(txtPassword.getPassword()));
            ps.setString(4, cbRole.getSelectedItem().toString());
            ps.setString(5, cbStatus.getSelectedItem().toString());
            ps.setInt(6, selectedId);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Account berhasil diupdate");

            loadAccount();
            loadStatistic();
            clearForm();

        } catch(Exception e) {

            System.out.println(
                    "Gagal Mengubah Account..! " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // DELETE
    private void deleteAccount() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(this,
                    "Pilih account terlebih dahulu!");

            return;
        }

        try(Connection conn = DBHelper.connect()) {

            PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM accounts WHERE id=?"
            );

            ps.setInt(1, selectedId);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Account berhasil dihapus");

            loadAccount();
            loadStatistic();
            clearForm();

        } catch(Exception e) {

            System.out.println(
                    "Gagal menghapus account " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // CLEAR FORM
    private void clearForm() {

        txtNama.setText("");
        txtUsername.setText("");
        txtPassword.setText("");

        cbRole.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);

        selectedId = -1;
    }

    // LOAD ACCOUNT
    private void loadAccount() {

        try(Connection conn = DBHelper.connect()) {

            model.setRowCount(0);

            ResultSet rs = conn.createStatement()
                    .executeQuery("SELECT * FROM accounts");

            while(rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("username"),
                        rs.getString("role"),
                        rs.getString("status")
                });
            }

        } catch(Exception e) {

            System.out.println(
                    "Gagal meload Account..! " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // SEARCH
    private void searchAccount() {

        try(Connection conn = DBHelper.connect()) {

            model.setRowCount(0);

            PreparedStatement ps = conn.prepareStatement(
                    "SELECT * FROM accounts WHERE name LIKE ?"
            );

            ps.setString(1,
                    "%" + txtSearch.getText() + "%"
            );

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("username"),
                        rs.getString("role"),
                        rs.getString("status")
                });
            }

        } catch(Exception e) {

            System.out.println(
                    "Gagal mencari account " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // STATISTIC
    private void loadStatistic() {

        try(Connection conn = DBHelper.connect()) {

            ResultSet rsTotal = conn.createStatement()
                    .executeQuery(
                            "SELECT COUNT(*) as total FROM accounts"
                    );

            if(rsTotal.next()) {

                labelTotal.setText(
                        rsTotal.getString("total")
                );
            }

            ResultSet rsAktif = conn.createStatement()
                    .executeQuery(
                            "SELECT COUNT(*) as total FROM accounts WHERE status='Aktif'"
                    );

            if(rsAktif.next()) {

                labelAktif.setText(
                        rsAktif.getString("total")
                );
            }

            ResultSet rsAdmin = conn.createStatement()
                    .executeQuery(
                            "SELECT COUNT(*) as total FROM accounts WHERE role='Admin'"
                    );

            if(rsAdmin.next()) {

                labelAdmin.setText(
                        rsAdmin.getString("total")
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}
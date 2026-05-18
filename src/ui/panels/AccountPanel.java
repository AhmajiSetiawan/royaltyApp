package ui.panels;

import dao.AccountDAO;
import model.User;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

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

    // DAO
    private AccountDAO accountDAO = new AccountDAO();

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

        JPanel panel = new JPanel(new MigLayout("fillx, insets 0","[grow, fill]10[pref!]","[]"));

        panel.setOpaque(false);

        panel.add(createFormPanel(), "grow");
        panel.add(createSearchPanel(), "growy");

        return panel;
    }

    // FORM PANEL
    private JPanel createFormPanel() {

        JPanel panel = new JPanel(
                new MigLayout(
                        "wrap 2, fillx, insets 15",
                        "[120!][grow]",
                        "[]10[]10[]10[]10[]20[]"
                )
        );

        panel.setBackground(new Color(42, 42, 42));

        panel.setBorder(BorderFactory.createTitledBorder("Master Account"));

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

        txtNama.setPreferredSize(new Dimension(200, 32));
        txtUsername.setPreferredSize(new Dimension(200, 32));
        txtPassword.setPreferredSize(new Dimension(200, 32));

        panel.add(createLabel("Nama"));
        panel.add(txtNama, "growx, wrap");

        panel.add(createLabel("Username"));
        panel.add(txtUsername, "growx, wrap");

        panel.add(createLabel("Password"));
        panel.add(txtPassword, "growx, wrap");

        panel.add(createLabel("Role"));
        panel.add(cbRole, "growx, wrap");

        panel.add(createLabel("Status"));
        panel.add(cbStatus, "growx, wrap");

        JButton btnSave = createButton("Simpan", new Color(0, 120, 215));
        JButton btnUpdate = createButton("Update", new Color(255, 140, 0));
        JButton btnDelete = createButton("Delete", new Color(220, 53, 69));
        JButton btnClear = createButton("Clear", new Color(0, 100, 0));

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
                new MigLayout("wrap 1, fillx, insets 15")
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

        panel.add(createLabel("Cari Account"));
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

        table.setRowHeight(32);
        table.getTableHeader().setReorderingAllowed(false);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setBackground(new Color(35, 35, 35));
        table.setForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(45, 45, 45));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(70, 70, 70));
        table.setSelectionForeground(Color.WHITE);
        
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

                            compo.setBackground(
                                    row % 2 == 0
                                            ? new Color(45, 45, 45)
                                            : new Color(35, 35, 35)
                            );
                        }

                        compo.setForeground(Color.WHITE);

                        String role =
                                model.getValueAt(row, 3).toString();

                        String status =
                                model.getValueAt(row, 4).toString();

                        if (column == 3) {

                            if (role.equalsIgnoreCase("Admin")) {

                                compo.setForeground(
                                        new Color(0, 170, 255)
                                );

                            } else if (role.equalsIgnoreCase("Finance")) {

                                compo.setForeground(
                                        new Color(255, 200, 0)
                                );

                            } else {

                                compo.setForeground(
                                        new Color(0, 255, 140)
                                );
                            }
                        }

                        if (column == 4) {

                            if (status.equalsIgnoreCase("Aktif")) {

                                compo.setForeground(
                                        new Color(0, 255, 140)
                                );

                            } else {

                                compo.setForeground(
                                        new Color(255, 90, 90)
                                );
                            }
                        }

                        return compo;
                    }
                }
        );

        // TABLE CLICK
        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0) {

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

    // CREATE LABEL
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setForeground(Color.WHITE);

        return label;
    }

    // CREATE BUTTON
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(color);

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // SAVE
    private void saveAccount() {

        User account = new User();

        account.setName(txtNama.getText());
        account.setUsername(txtUsername.getText());
        account.setPassword(
                String.valueOf(txtPassword.getPassword())
        );
        account.setRole(
                cbRole.getSelectedItem().toString()
        );
        account.setStatus(
                cbStatus.getSelectedItem().toString()
        );

        if (accountDAO.insert(account)) {

            JOptionPane.showMessageDialog(this,
                    "Account berhasil disimpan");

            loadAccount();
            loadStatistic();
            clearForm();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Gagal menyimpan account");
        }
    }

    // UPDATE
    private void updateAccount() {

        if (selectedId == -1) {

            JOptionPane.showMessageDialog(this,
                    "Pilih account terlebih dahulu!");

            return;
        }

        User account = new User();

        account.setId(selectedId);

        account.setName(txtNama.getText());
        account.setUsername(txtUsername.getText());
        account.setPassword(
                String.valueOf(txtPassword.getPassword())
        );
        account.setRole(
                cbRole.getSelectedItem().toString()
        );
        account.setStatus(
                cbStatus.getSelectedItem().toString()
        );

        if (accountDAO.update(account)) {

            JOptionPane.showMessageDialog(this,
                    "Account berhasil diupdate");

            loadAccount();
            loadStatistic();
            clearForm();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Gagal update account");
        }
    }

    // DELETE
    private void deleteAccount() {

        if (selectedId == -1) {

            JOptionPane.showMessageDialog(this,
                    "Pilih account terlebih dahulu!");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus account?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            if (accountDAO.delete(selectedId)) {

                JOptionPane.showMessageDialog(this,
                        "Account berhasil dihapus");

                loadAccount();
                loadStatistic();
                clearForm();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Gagal menghapus account");
            }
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

        table.clearSelection();
    }

    // LOAD ACCOUNT
    private void loadAccount() {

        model.setRowCount(0);

        List<User> list = accountDAO.getAll();

        for (User account : list) {

            model.addRow(new Object[]{
                    account.getId(),
                    account.getName(),
                    account.getUsername(),
                    account.getRole(),
                    account.getStatus()
            });
        }
    }

    // SEARCH
    private void searchAccount() {

        model.setRowCount(0);

        List<User> list =
                accountDAO.search(txtSearch.getText());

        for (User account : list) {

            model.addRow(new Object[]{
                    account.getId(),
                    account.getName(),
                    account.getUsername(),
                    account.getRole(),
                    account.getStatus()
            });
        }
    }

    // STATISTIC
    private void loadStatistic() {

        List<User> list = accountDAO.getAll();

        int total = list.size();
        int aktif = 0;
        int admin = 0;

        for (User account : list) {

            if (account.getStatus()
                    .equalsIgnoreCase("Aktif")) {

                aktif++;
            }

            if (account.getRole()
                    .equalsIgnoreCase("Admin")) {

                admin++;
            }
        }

        labelTotal.setText(String.valueOf(total));
        labelAktif.setText(String.valueOf(aktif));
        labelAdmin.setText(String.valueOf(admin));
    }
}
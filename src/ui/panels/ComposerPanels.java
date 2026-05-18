package ui.panels;

import dao.ComposerDao;
import model.Composer;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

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

    // DAO
    private ComposerDao composerDAO =
            new ComposerDao();

    public ComposerPanels() {

        initUI();

        loadComposer();

        loadStatistic();
    }

    // =====================================
    // INIT UI
    // =====================================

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

    // =====================================
    // CARDS
    // =====================================

    private JPanel createCards() {

        JPanel panel = new JPanel(
                new GridLayout(1, 3, 15, 15)
        );

        panel.setOpaque(false);

        labelTotal = createCard("0");

        labelAktif = createCard("0");

        labelPending = createCard("0");

        panel.add(cardPanel(
                "Total Composer",
                labelTotal
        ));

        panel.add(cardPanel(
                "Status Aktif",
                labelAktif
        ));

        panel.add(cardPanel(
                "Status Pending",
                labelPending
        ));

        return panel;
    }

    // =====================================
    // CREATE CARD
    // =====================================

    private JLabel createCard(String value) {

        JLabel label = new JLabel(value);

        label.setForeground(Color.WHITE);

        label.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                26
        ));

        return label;
    }

    // =====================================
    // CARD PANEL
    // =====================================

    private JPanel cardPanel(
            String title,
            JLabel value
    ) {

        JPanel card = new JPanel(new BorderLayout());

        card.setBackground(new Color(42, 42, 42));

        card.setBorder(BorderFactory.createEmptyBorder(20, 15, 15, 15));

        JLabel t = new JLabel(title);

        t.setForeground(Color.GRAY);

        t.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                14
        ));

        card.add(t, BorderLayout.NORTH);

        card.add(value, BorderLayout.CENTER);

        return card;
    }

    // =====================================
    // TOP PANEL
    // =====================================

    private JPanel createTopPanel() {

        JPanel panel = new JPanel(new MigLayout("fillx, insets 0","[grow, fill]10[pref!]","[]"));

        panel.setOpaque(false);

        panel.add(createFormPanel(), "grow");

        panel.add(createSearchPanel(), "growy");

        return panel;
    }

    // =====================================
    // FORM PANEL
    // =====================================

    private JPanel createFormPanel() {

        JPanel panel = new JPanel(
                new MigLayout(
                        "fillx, insets 15",
                        "[100px][grow]",
                        "[]10[]10[]10[]10[]20[]"
                )
        );

        panel.setBackground(new Color(42, 42, 42));

        panel.setBorder(
                BorderFactory.createTitledBorder(
                        "Master Composer"
                )
        );

        txtNama = new JTextField();

        txtEmail = new JTextField();

        txtPhone = new JTextField();

        cbStatus = new JComboBox<>(
                new String[]{
                        "Aktif",
                        "Pending",
                        "Non Aktif"
                }
        );

        txtNama.setPreferredSize(
                new Dimension(200, 35)
        );

        txtEmail.setPreferredSize(
                new Dimension(200, 35)
        );

        txtPhone.setPreferredSize(
                new Dimension(200, 35)
        );

        cbStatus.setPreferredSize(
                new Dimension(200, 35)
        );

        panel.add(createLabel("Nama"));
        panel.add(txtNama, "growx, wrap");

        panel.add(createLabel("Email"));
        panel.add(txtEmail, "growx, wrap");

        panel.add(createLabel("Phone"));
        panel.add(txtPhone, "growx, wrap");

        panel.add(createLabel("Status"));
        panel.add(cbStatus, "growx, wrap");

        JButton btnSave = createButton("Simpan", new Color(0, 120, 215));
        JButton btnUpdate = createButton("Ubah", new Color(255, 140, 0));
        JButton btnDelete =createButton("Hapus", new Color(220, 53, 69));
        JButton btnClear =createButton("Clear", new Color(0, 100, 0));

        btnSave.addActionListener(e -> saveComposer());
        btnUpdate.addActionListener(e -> updateComposer());
        btnDelete.addActionListener(e -> deleteComposer());
        btnClear.addActionListener(e -> clearForm());

        panel.add(btnSave, "split 4, growx");

        panel.add(btnUpdate, "growx");

        panel.add(btnDelete, "growx");

        panel.add(btnClear, "growx");

        return panel;
    }

    // =====================================
    // SEARCH PANEL
    // =====================================

    private JPanel createSearchPanel() {

        JPanel panel = new JPanel(
                new MigLayout(
                        "wrap 1, fill"
                )
        );

        panel.setBackground(new Color(42, 42, 42));

        panel.setBorder(
                BorderFactory.createTitledBorder(
                        "Pencarian"
                )
        );

        txtSearch = new JTextField();

        txtSearch.addKeyListener(
                new java.awt.event.KeyAdapter() {

                    @Override
                    public void keyReleased(
                            java.awt.event.KeyEvent e
                    ) {

                        searchComposer();
                    }
                });

        panel.add(createLabel("Cari Composer"));

        panel.add(txtSearch, "growx");

        return panel;
    }

    // =====================================
    // TABLE PANEL
    // =====================================

    private JScrollPane createTablePanel() {

        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Nama",
                        "Email",
                        "Phone",
                        "Status"
                },
                0
        );

        table = new JTable(model);

        table.setRowHeight(35);

        table.setBackground(new Color(35, 35, 35));

        table.setForeground(Color.WHITE);

        table.setGridColor(new Color(50, 50, 50));

        table.setSelectionBackground(
                new Color(70, 70, 70)
        );

        table.getTableHeader().setBackground(
                new Color(45, 45, 45)
        );

        table.getTableHeader().setForeground(
                Color.WHITE
        );

        table.getTableHeader().setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        table.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                13
        ));

        // ZEBRA + STATUS COLOR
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

                        Component comp =
                                super.getTableCellRendererComponent(
                                        table,
                                        value,
                                        isSelected,
                                        hasFocus,
                                        row,
                                        column
                                );

                        if(isSelected) {

                            comp.setBackground(
                                    new Color(70, 70, 70)
                            );

                        } else {

                            comp.setBackground(
                                    row % 2 == 0
                                    ? new Color(45,45,45)
                                    : new Color(35,35,35)
                            );
                        }

                        comp.setForeground(Color.WHITE);

                        String status =
                                model.getValueAt(
                                        row,
                                        4
                                ).toString();

                        if(column == 4) {

                            if(status.equalsIgnoreCase("Aktif")) {

                                comp.setForeground(
                                        new Color(0,255,140)
                                );

                            } else if(status.equalsIgnoreCase("Pending")) {

                                comp.setForeground(
                                        Color.ORANGE
                                );

                            } else {

                                comp.setForeground(Color.RED);
                            }
                        }

                        return comp;
                    }
                });

        // TABLE CLICK
        table.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row =
                            table.getSelectedRow();

                    if(row >= 0) {

                        selectedId =
                                Integer.parseInt(
                                        model.getValueAt(
                                                row,
                                                0
                                        ).toString()
                                );

                        txtNama.setText(
                                model.getValueAt(
                                        row,
                                        1
                                ).toString()
                        );

                        txtEmail.setText(
                                model.getValueAt(
                                        row,
                                        2
                                ).toString()
                        );

                        txtPhone.setText(
                                model.getValueAt(
                                        row,
                                        3
                                ).toString()
                        );

                        cbStatus.setSelectedItem(
                                model.getValueAt(
                                        row,
                                        4
                                ).toString()
                        );
                    }
                });

        JScrollPane scroll =
                new JScrollPane(table);

        scroll.setBorder(
                BorderFactory.createEmptyBorder()
        );

        return scroll;
    }

    // SAVE COMPOSER
    private void saveComposer() {
        
        Composer composer = new Composer();

        composer.setName(
                txtNama.getText()
        );

        composer.setEmail(
                txtEmail.getText()
        );

        composer.setPhone(
                txtPhone.getText()
        );

        composer.setStatus(
                cbStatus.getSelectedItem()
                        .toString()
        );

        boolean success =
                composerDAO.insert(composer);

        if(success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Composer berhasil ditambahkan!"
            );

            loadComposer();

            loadStatistic();

            clearForm();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menambahkan composer!"
            );
        }
    }

    // UPDATE COMPOSER
    private void updateComposer() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data terlebih dahulu!"
            );

            return;
        }

        Composer composer =
                new Composer();

        composer.setId(selectedId);

        composer.setName(
                txtNama.getText()
        );

        composer.setEmail(
                txtEmail.getText()
        );

        composer.setPhone(
                txtPhone.getText()
        );

        composer.setStatus(
                cbStatus.getSelectedItem()
                        .toString()
        );

        boolean success =
                composerDAO.update(composer);

        if(success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Data berhasil diupdate!"
            );

            loadComposer();

            loadStatistic();

            clearForm();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal update composer!"
            );
        }
    }

    // DELETE COMPOSER
    private void deleteComposer() {

        if(selectedId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data yang ingin dihapus!"
            );

            return;
        }

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Yakin ingin menghapus data?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION
                );

        if(confirm != JOptionPane.YES_OPTION) {

            return;
        }

        boolean success =
                composerDAO.delete(selectedId);

        if(success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Data berhasil dihapus!"
            );

            loadComposer();

            loadStatistic();

            clearForm();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menghapus data!"
            );
        }
    }

    // =====================================
    // LOAD COMPOSER
    // =====================================

    private void loadComposer() {

        model.setRowCount(0);

        List<Composer> composers =
                composerDAO.getAll();

        for(Composer composer : composers) {

            model.addRow(new Object[]{

                    composer.getId(),
                    composer.getName(),
                    composer.getEmail(),
                    composer.getPhone(),
                    composer.getStatus()
            });
        }
    }

    // =====================================
    // SEARCH COMPOSER
    // =====================================

    private void searchComposer() {

        model.setRowCount(0);

        List<Composer> composers =
                composerDAO.search(
                        txtSearch.getText()
                );

        for(Composer composer : composers) {

            model.addRow(new Object[]{

                    composer.getId(),
                    composer.getName(),
                    composer.getEmail(),
                    composer.getPhone(),
                    composer.getStatus()
            });
        }
    }

    // =====================================
    // LOAD STATISTIC
    // =====================================

    private void loadStatistic() {

        List<Composer> composers =
                composerDAO.getAll();

        int total = composers.size();

        int aktif = 0;

        int pending = 0;

        for(Composer composer : composers) {

            if(composer.getStatus()
                    .equalsIgnoreCase("Aktif")) {

                aktif++;
            }

            if(composer.getStatus()
                    .equalsIgnoreCase("Pending")) {

                pending++;
            }
        }

        labelTotal.setText(
                String.valueOf(total)
        );

        labelAktif.setText(
                String.valueOf(aktif)
        );

        labelPending.setText(
                String.valueOf(pending)
        );
    }

    // =====================================
    // CLEAR FORM
    // =====================================

    private void clearForm() {

        txtNama.setText("");

        txtEmail.setText("");

        txtPhone.setText("");

        cbStatus.setSelectedIndex(0);

        selectedId = -1;

        table.clearSelection();
    }

    // =====================================
    // CREATE LABEL
    // =====================================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setForeground(Color.WHITE);

        label.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                14
        ));

        return label;
    }

    // CREATE BUTTON
    private JButton createButton(
            String text,
            Color color
    ) {

        JButton btn = new JButton(text);

        btn.setFocusPainted(false);

        btn.setBackground(color);

        btn.setForeground(Color.WHITE);

        btn.setPreferredSize(
                new Dimension(100, 35)
        );

        btn.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                13
        ));

        return btn;
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.AccessControl;


import auth.Session;
import ui.panels.*;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author AhmajiST
 */
public class AccessControl extends JFrame {

    private JButton btnDashboard;
    private JButton btnComposer;
    private JButton btnContract;
    private JButton btnAsset;
    private JButton btnReport;
    private JButton btnPayout;
    private JButton btnInvoice;
    private JButton btnAccount;
    private JButton btnKalkulator;
    private JButton btnDownload;
    private JButton btnLogout;

    private JPanel contentPanel;
    private JLabel lblLoginInfo;

    public AccessControl() {

        if (!Session.isLogin()) {

            JOptionPane.showMessageDialog(null, "Session login tidak ditemukan!");
            dispose();
            return;
        }

        initUI();
        setupRoleAccess();
        openPanel(new DashboardPanel());
    }

    //UI
    private void initUI() {

        setTitle("Royalty Management System");
        setSize(1400, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBackground(new Color(35, 35, 35));
        sidebar.setLayout(new GridLayout(0, 1, 5, 5));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(45, 45, 45));
        header.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        lblLoginInfo = new JLabel(
                "Login : "
                        + Session.getName()
                        + " ("
                        + Session.getRole()
                        + ")"
        );

        lblLoginInfo.setForeground(Color.WHITE);
        lblLoginInfo.setFont(new Font("Segoe UI", Font.BOLD, 14));

        header.add(lblLoginInfo, BorderLayout.WEST);
        btnDashboard = createMenuButton("Dashboard");
        btnComposer = createMenuButton("Composer");
        btnContract = createMenuButton("Contract");
        btnAsset = createMenuButton("Asset");
        btnReport = createMenuButton("Royalty Report");
        btnPayout = createMenuButton("Payout");
        btnInvoice = createMenuButton("Invoice");
        btnAccount = createMenuButton("Account");
        btnKalkulator = createMenuButton("Kalkulator");
        btnDownload = createMenuButton("Download");
        btnLogout = createMenuButton("Logout");

        JLabel labelAppTitle = new JLabel("Royalty Apps");
        labelAppTitle.setBackground(Color.WHITE);
        labelAppTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        labelAppTitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        sidebar.add(labelAppTitle);
        sidebar.add(btnDashboard);
        sidebar.add(btnComposer);
        sidebar.add(btnContract);
        sidebar.add(btnAsset);
        sidebar.add(btnReport);
        sidebar.add(btnPayout);
        sidebar.add(btnInvoice);
        sidebar.add(btnKalkulator);
        sidebar.add(btnDownload);
        sidebar.add(btnAccount);
        sidebar.add(btnLogout);

       
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(240, 240, 240));

        add(header, BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);


        btnLogout.addActionListener(e -> {

            int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin logout?", "Konfirmasi Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                Session.logOut();
                dispose();
                new ui.login.Login().setVisible(true);
            }
        });
        
        btnDashboard.addActionListener(e -> {
            openPanel(new DashboardPanel());
        });

        btnComposer.addActionListener(e -> {
           openPanel(new ComposerPanels());
        });

        btnContract.addActionListener(e -> {
            openPanel(new ContractPanel());
        });

        btnAsset.addActionListener(e -> {
            openPanel(new AssetPanel());
        });

        btnReport.addActionListener(e -> {
            openPanel(new ReportInputPanel());
        });

        btnPayout.addActionListener(e -> {
            openPanel(new PencairanPanel());
        });

        btnInvoice.addActionListener(e -> {
            openPanel(new InvoicePanel());
        });

        btnAccount.addActionListener(e -> {
            openPanel(new AccountPanel());
        });
    }
    
    //Button
    private JButton createMenuButton(String title) {
        
        JButton button = new JButton(title);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBackground(new Color(55, 55, 55));
        button.setForeground(Color.WHITE);
        button.setFont( new Font("Segoe UI", Font.PLAIN, 14));
        
        button.setPreferredSize(new Dimension(200, 5));
        button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 5));
        
        button.addMouseListener(new java.awt.event.MouseAdapter(){
            
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(65, 65, 65));
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(45, 45, 45));
            }
        });
        

        return button;
    }
    
    //OpenPanel
    private void openPanel(JPanel panel) {

    contentPanel.removeAll();

    contentPanel.add(
            panel,
            BorderLayout.CENTER
    );

    contentPanel.revalidate();

    contentPanel.repaint();
}
    
    //Setup Role Access
    private void setupRoleAccess() {

        String role = Session.getRole();

        if ("Admin".equalsIgnoreCase(role)) {

        } else if ("Finance".equalsIgnoreCase(role)) {
            btnAccount.setVisible(false);
        } else if ("Staff".equalsIgnoreCase(role)) {

            btnAccount.setVisible(false);
            btnContract.setVisible(false);
            btnReport.setVisible(false);
            btnPayout.setVisible(false);
            btnInvoice.setVisible(false);
        }
    }
}
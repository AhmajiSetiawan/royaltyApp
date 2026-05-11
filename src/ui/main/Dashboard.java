/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.main;

import com.formdev.flatlaf.FlatDarkLaf;
import ui.panels.*;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author AhmajiST
 */
public class Dashboard extends JFrame {
    private JPanel contentPanel;
    private CardLayout cardLayout;
    
    
    public Dashboard() {
        
        initUI();
    }
    
    private void initUI() {
        setTitle("Royalty App");
        setSize(1459, 850);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        JPanel root = new JPanel(new BorderLayout());
        
         root.add(createSideBar(), BorderLayout.WEST);
         root.add(createContent(), BorderLayout.CENTER);
    
        
        setContentPane(root);
        
    }
    
    private JPanel createSideBar() {
        JPanel panel = new JPanel();
        
        panel.setPreferredSize(new Dimension(240, 0));
        panel.setBackground(new Color(20, 20, 20));
        
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        JLabel title = new JLabel("Royalty App");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));
        
        //Master
        panel.add(sectionLabel("MASTER DATA"));
        panel.add(menuButton("Master Composer", "composer"));
        panel.add(menuButton("Master Akun", "account"));
        panel.add(menuButton("Data Kontrak", "contract"));
        panel.add(menuButton("Asset Lagu", "asset"));
        
        //Transaksi
        panel.add(sectionLabel("TRANKSAKSI"));
        panel.add(menuButton("Pencairan Dana", "pencairan"));
        panel.add(menuButton("Kalkulator Royalty", "kalkulator"));
        
        //Report
        panel.add(sectionLabel("LAPORAN"));
        panel.add(menuButton("Invoice Royalty", "invoice"));
        panel.add(menuButton("Dwonload Detail", "dwonload"));
        panel.add(menuButton("Input Report", "report"));
        
        return panel;
    }
    
    //Section Label
    private JLabel sectionLabel(String text) {
        JLabel label = new JLabel(text);
        
        label.setForeground(new Color(120, 120, 120, 120));
        
        label.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 10));
        
        return label;
    }
    
    //Menu Button
    private JPanel menuButton(String title, String panelName) {
        JPanel btn = new JPanel(new BorderLayout());
        
        btn.setMaximumSize(new Dimension(220, 45));
        btn.setBackground(new Color(20, 20, 20));
        
        JLabel label = new JLabel(title);
        label.setForeground(Color.LIGHT_GRAY);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 10));
        
        btn.add(label);
        
        //Hover
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e)
                {
                    btn.setBackground(new Color(40, 40, 40));
                }
            
            public void mouseExited(java.awt.event.MouseEvent e) 
                {
                    btn.setBackground(new Color(20, 20, 20));
                }
            public void mouseClicked(java.awt.event.MouseEvent e) 
                {
                    cardLayout.show(contentPanel, panelName);
                }     
            }
        );
    return btn;
    }
    
    //Content
    private JPanel createContent() {
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        
        contentPanel.setBackground(new Color(30, 30, 30));
        
    //Register panel
        contentPanel.add(new AccountPanel(), "account");
        contentPanel.add(new ReportInputPanel(), "panel");
        contentPanel.add(new AssetPanel(), "asset");
        contentPanel.add(new ContractPanel(), "contract");
        contentPanel.add(new PencairanPanel(), "pencairan");
        contentPanel.add(new KalkulatorPanel(), "kalkulator");
        contentPanel.add(new InvoicePanel(), "invoice");
        contentPanel.add(new DwonloadPanel(), "dwonload");
        contentPanel.add(new ComposerReportPanel(), "composerReport");
        contentPanel.add(new AccountReportPanel(), "accountReport");

        return contentPanel;
    }
    
    public static void main(String[] args) {
        
        FlatDarkLaf.setup();
        
        UIManager.put("Component.arc", 20);
        UIManager.put("Button.arc", 20);
        
        SwingUtilities.invokeLater(() -> {
            new Dashboard().setVisible(true);
        });
      
    }
}

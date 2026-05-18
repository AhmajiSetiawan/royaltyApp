/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.main;

import com.formdev.flatlaf.FlatDarkLaf;
import ui.panels.*;
import ui.login.Login;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author AhmajiST
 */
public class Dashboard extends JFrame {
    private JPanel contentPanel;
    private CardLayout cardLayout;
    private Header header;
    
    
    public Dashboard() {
        
        initUI();
    }
    
    private void initUI() {
        setTitle("Royalty Management System");

        setSize(1500,900);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(new Sidebar(this), BorderLayout.WEST);
        JPanel centerPanel = new JPanel(new BorderLayout());

        header = new Header();
        
        centerPanel.add(header, BorderLayout.NORTH);
        centerPanel.add(createContent(), BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        showPanel("dashboard");
    }
    
    //Content
    private JPanel createContent() {
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(new Color(30,30,30));

        
        registerPanels();

        return contentPanel;
    }
        

    private void registerPanels() {
    //Register panel
        contentPanel.add(new DashboardPanel(), "dashboard");
        contentPanel.add(new ComposerPanels(), "composer");
        contentPanel.add(new AccountPanel(), "account");
        contentPanel.add(new ContractPanel(), "contract");
        contentPanel.add(new AssetPanel(), "asset");
        contentPanel.add(new ReportInputPanel(), "report");
        contentPanel.add(new PencairanPanel(), "pencairan");
        contentPanel.add(new KalkulatorPanel(), "kalkulator");
        contentPanel.add(new InvoicePanel(), "invoice");
        contentPanel.add(new DwonloadPanel(), "dwonload");

        
    }
    
    public void showPanel(String name) {
        
        cardLayout.show(contentPanel, name);

        updateHeader(name);
        

    
    }
    private void updateHeader(String name) {
    
    switch(name) {
        case "dashboard" : header.setPageTitle("Dashboard", "Royalty Management Overview");
            break;
        case "composer" : header.setPageTitle("Master Composer", "Manage composer data");
            break;
        case "account" : header.setPageTitle( "Master Account", "Manage account information");
            break;
        case "contract" : header.setPageTitle("Data Contract", "Composer contract management");
            break;
        case "asset" : header.setPageTitle("Asset Lagu", "Manage music assets");
            break;
        case "report" : header.setPageTitle("Input Report", "Royalty report input");
            break;
        case "pencairan" : header.setPageTitle("Pencairan Dana", "Pencairan Dana");
            break;
        case "kalkulator" : header.setPageTitle("Royalty Calculator", "kalkulator");
            break;
        case "dwonload" : header.setPageTitle("Dwonload", "Dwonload Report");
            break;
        case "invoice" :header.setPageTitle("Invoice Royalty", "Generate royalty invoice");
            break;
        }
    }

    public static void main(String[] args) {
        
        FlatDarkLaf.setup();
        
        UIManager.put("Component.arc", 20);
        UIManager.put("Button.arc", 20);
        
        SwingUtilities.invokeLater(() -> {
            new Dashboard().setVisible(true);
//            new Login().setVisible(true);
        });
      
    }
}

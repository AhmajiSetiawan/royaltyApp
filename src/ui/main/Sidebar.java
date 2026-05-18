/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 *
 * @author AhmajiST
 */
public class Sidebar extends JPanel {
    private Dashboard dashboard;

    private JPanel activeMenu;

    public Sidebar(Dashboard dashboard){

    this.dashboard = dashboard;

        initUI();
    }
    
    private void initUI() {
        
        setBackground(new Color(18, 18, 18));
        setPreferredSize(new Dimension(240, 0));
        
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        add(createLogo());
        
        add(menuItem("Dashboard", "dashboard"));
        add(menuItem("Master composer", "composer"));
        add(menuItem("Master Account", "account"));
        add(menuItem("Data Contract", "contract"));
        add(menuItem("Asset Lagu", "asset"));
        add(menuItem("Input Report", "report"));
        add(menuItem("Pencairan Dana", "pencairan"));
        add(menuItem("Kalkulator Royalty", "kalkulator"));
        add(menuItem("Invoice Royalty", "invoice"));
        
        
        add(Box.createVerticalGlue());
        add(createFooter());
    }
    //Logo
    private JPanel createLogo() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
    
        JLabel logo = new JLabel("Royalty App");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI",Font.BOLD, 24));
        
        logo.setBorder(BorderFactory.createEmptyBorder(30, 25, 30, 10));
        
        panel.add(logo, BorderLayout.CENTER);
        
        return panel;
    }
    // MENU ITEM
    private JPanel menuItem (String title, String panelName) {
        JPanel panel = new JPanel(new BorderLayout());
        
        panel.setBackground(new Color(18, 18, 18));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        
        JLabel label = new JLabel(title);
        label.setForeground(Color.LIGHT_GRAY);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        
        label.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 10));
        
        panel.add(label, BorderLayout.CENTER);
        
        //Default Menu
         if(activeMenu == null){

            setActiveMenu(panel);
        }
        
         //event 
         panel.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(MouseEvent e){

                        if(panel != activeMenu){
                            panel.setBackground(new Color(35,35,35));
                        }
                    }

                    @Override
                    public void mouseExited(MouseEvent e){
                        if(panel != activeMenu){

                            panel.setBackground(new Color(18,18,18));
                        }
                    }

                    @Override
                    public void mouseClicked(MouseEvent e){
                        setActiveMenu(panel);
                        dashboard.showPanel(panelName);
                    }
                }
        );

        return panel;
    }
    //setActiveMenu
    private void setActiveMenu(JPanel panel){

        if(activeMenu != null){

            activeMenu.setBackground(new Color(18,18,18));
        }

        activeMenu = panel;
        activeMenu.setBackground(new Color(55,55,55));
    }
    
    //Footer
    private JPanel createFooter(){

        JPanel panel = new JPanel(new BorderLayout());

        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE,60));

        JLabel footer = new JLabel("v1.0 Enterprise");

        footer.setForeground(Color.GRAY);
        footer.setFont(new Font("Segoe UI",Font.PLAIN,12));

        footer.setBorder(BorderFactory.createEmptyBorder(10,25,20,10));

        panel.add(footer, BorderLayout.CENTER);

        return panel;
    }
}

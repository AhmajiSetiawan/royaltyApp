/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.main;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
/**
 *
 * @author AhmajiST
 */
public class Header extends JPanel {
    
    private JLabel labelTitle;
    private JLabel labelSubtitle;

    private JTextField txtSearch;
    
    public Header() {
        
        initUI();
    }
    
    //init UI
    private void initUI() {
        setBackground(new Color(24,24,24));

        setPreferredSize(new Dimension(0,90));

        setLayout(new MigLayout("fillx, insets 15 25 15 25","[grow][350!][120!]","[grow]"));

        add(createTitlePanel(), "grow");

        add(createSearchPanel(), "growx");

        add(createProfilePanel(), "growx");
    }
    // TITLE PANEL
     private JPanel createTitlePanel(){

        JPanel panel = new JPanel();

        panel.setOpaque(false);

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        labelTitle = new JLabel("Dashboard");
        labelTitle.setForeground(Color.WHITE);
        labelTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));

        labelSubtitle = new JLabel("Royalty Management System");
        labelSubtitle.setForeground(Color.GRAY);
        labelSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        panel.add(labelTitle);
        panel.add(labelSubtitle);

        return panel;
    }
    // SEARCH PANEL
      private JPanel createSearchPanel(){

        JPanel panel = new JPanel(new BorderLayout());

        panel.setOpaque(false);

        txtSearch = new JTextField();
        txtSearch.setPreferredSize(new Dimension(200,20));

        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        txtSearch.setText("");

        txtSearch.setToolTipText("Search...");

        panel.add(txtSearch, BorderLayout.CENTER);
        return panel;
    }
    // PROFILE PANEL
      private JPanel createProfilePanel(){

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));

        panel.setOpaque(false);

        // NOTIFICATION
        JButton btnNotif = createIconButton("🔔");

        // PROFILE
        JPanel profile = new JPanel( new FlowLayout( FlowLayout.LEFT, 10, 0));

        profile.setOpaque(false);

        JLabel avatar = new JLabel("A");
        avatar.setHorizontalAlignment(SwingConstants.CENTER);
        avatar.setPreferredSize(new Dimension(40,40));
        avatar.setOpaque(true);
        avatar.setBackground(new Color(90,90,90));
        avatar.setForeground(Color.WHITE);
        avatar.setFont(new Font("Segoe UI",Font.BOLD,18));
        
        JLabel name = new JLabel("Administrator");
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Segoe UI",Font.PLAIN,14));
        profile.add(avatar);
        profile.add(name);
        panel.add(btnNotif);
        panel.add(profile);

        return panel;
    }
      //Button
      private JButton createIconButton(String text){

        JButton btn = new JButton(text);

        btn.setFocusable(false);
        btn.setPreferredSize(new Dimension(42,42));
        btn.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));

        return btn;
    }
      //Title
      public void setPageTitle(String title, String subtitle){

        labelTitle.setText(title);
        labelSubtitle.setText(subtitle);
    }
        
       public String getSearchText(){

        return txtSearch.getText();
    }
}

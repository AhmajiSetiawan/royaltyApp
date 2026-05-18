/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.panels;

import net.miginfocom.swing.MigLayout;
import service.RoyaltyKalkulator;

import javax.swing.*;
import java.awt.*;
/**
 *
 * @author AhmajiST
 */
public class KalkulatorPanel extends JPanel {
    
    private JComboBox<String> cbPlatform;

    private JTextField txtTotalStream;
    private JTextField txtRatePerPlay;
    private JTextField txtPlatformFee;
    private JTextField txtTax;
    private JTextField txtRevenueSplit;

    private JTextField txtGrossRoyalty;
    private JTextField txtNetRoyalty;

    private final RoyaltyKalkulator royaltyService;

    public KalkulatorPanel() {

        royaltyService = new RoyaltyKalkulator();

        initUI();
    }
    
    private void initUI() {
        setBackground(new Color(30, 30, 30));
        setLayout(new MigLayout("wrap 2, fillx, insets 30","[grow]","[]20[]20[]"));
        
        add(createHeader(), "span, growx");
        add(createFormPanel(), "span, growx");
        add(createResultPanel(), "span, growx");

    }
    
    //header
    private JPanel createHeader() {
        
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JLabel labelTitle = new JLabel("Royalty Kalkulator");
        labelTitle.setForeground(Color.WHITE);
        labelTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        
        JLabel labelSubTitle = new JLabel("Simulasi perhitungan royalty composer");
        labelSubTitle.setForeground(Color.GRAY);
        labelSubTitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
         
         
        JPanel text = new JPanel();
        text.setOpaque(false);
        
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        
        text.add(labelTitle);
        text.add(labelSubTitle);
        panel.add(text, BorderLayout.WEST);
        
        return panel;
        
    }
    
    //Form Panel
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new MigLayout("wrap 2, fillx", "[180!][grow]", "[]15[]"));
        
        panel.setBackground(new Color(42, 42, 42));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        
    //component
    cbPlatform = new JComboBox<>(new String[] {
                 "Spotify",
                 "Joox",
                 "Apple Music",
                 "YouTube",
                 "TikTok"
    });
       
        txtTotalStream = createTextField();
        txtRatePerPlay = createTextField();
        txtPlatformFee = createTextField();
        txtTax = createTextField();
        txtRevenueSplit = createTextField();
        
        //default
        txtPlatformFee.setText("20");
        txtTax.setText("10");
        txtRevenueSplit.setText("50");
        
        panel.add(labelForm("Platform"));
        panel.add(cbPlatform, "growx");

        panel.add(labelForm("Total Stream"));
        panel.add(txtTotalStream, "growx");

        panel.add(labelForm("Rate Per Play"));
        panel.add(txtRatePerPlay, "growx");

        panel.add(labelForm("Platform Fee (%)"));
        panel.add(txtPlatformFee, "growx");

        panel.add(labelForm("Tax (%)"));
        panel.add(txtTax, "growx");

        panel.add(labelForm("Revenue Split (%)"));
        panel.add(txtRevenueSplit, "growx");
        
        JButton btnHitung = createButton("Hitung", new Color(0, 120, 215));
        JButton btnReset = createButton("Clear", new Color(220, 53, 69));
        
        btnHitung.addActionListener(e -> Calculate());
        btnReset.addActionListener(e -> clearForm());
        
        
        panel.add(btnHitung, "split 2, growx");
        panel.add(btnReset, "growx");

        return panel;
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
    
    
    
    //
     private JPanel createResultPanel(){

        JPanel panel = new JPanel(new GridLayout(1,2,20,20) );

        panel.setOpaque(false);

        txtGrossRoyalty = resultField();
        txtNetRoyalty = resultField();

        panel.add(resultCard("Royalty Kotor", txtGrossRoyalty));

        panel.add(resultCard("Total pendapatan royalty",txtNetRoyalty));

        return panel;
    }
     
     //Hasil
     private JPanel resultCard(String title,JTextField field){

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(new Color(42,42,42));

        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel label = new JLabel(title);
        label.setForeground(Color.GRAY);
        label.setFont(new Font("Segoe UI",Font.PLAIN,15));
        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);

        return panel;
    }
     //hitungan
     private void Calculate(){

        try {
            
            long totalStream = Long.parseLong(txtTotalStream.getText());
            double ratePerPlay = Double.parseDouble(txtRatePerPlay.getText());
            double platformFee = Double.parseDouble(txtPlatformFee.getText());
            double taxPercent = Double.parseDouble(txtTax.getText());
            double revenueSplit = Double.parseDouble(txtRevenueSplit.getText());
            double grossRoyalty = royaltyService.hitungGrossRoyalty(totalStream, ratePerPlay);
            double afterPlatformFee = grossRoyalty - (grossRoyalty * platformFee / 100);
            double afterTax = afterPlatformFee - (afterPlatformFee * taxPercent / 100);
            double netRoyalty = afterTax * (revenueSplit / 100);
            txtGrossRoyalty.setText(royaltyService.formatRupiah(grossRoyalty));
            txtNetRoyalty.setText(royaltyService.formatRupiah(netRoyalty));

        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(this,"Input tidak valid!");
        }
    }
     //clear Form
     private void clearForm(){

        txtTotalStream.setText("");
        txtRatePerPlay.setText("");
        txtPlatformFee.setText("20");
        txtTax.setText("10");
        txtRevenueSplit.setText("50");
        txtGrossRoyalty.setText("");
        txtNetRoyalty.setText("");
    }
     
     private JLabel labelForm(String text){

        JLabel lable = new JLabel(text);

        lable.setForeground(Color.LIGHT_GRAY);

        lable.setFont(new Font("Segoe UI",Font.PLAIN,14));

        return lable;
    }

    private JTextField createTextField(){

        JTextField lableTitle = new JTextField();
        lableTitle.setPreferredSize(new Dimension(200,40));
        return lableTitle;
    }

    private JTextField resultField(){

        JTextField title = new JTextField();

        title.setEditable(false);
        title.setHorizontalAlignment(JTextField.CENTER);
        title.setFont(new Font("Segoe UI",Font.BOLD,28));
        title.setForeground(Color.WHITE);
        title.setBackground(new Color(55,55,55));
        title.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        return title;
    }
}



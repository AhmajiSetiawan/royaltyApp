/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.components;

import javax.swing.*;
import java.awt.*;
/**
 *
 * @author AhmajiST
 */
public class StatusBadge extends JLabel {
    
    public StatusBadge(String text) {
        
        super(text);
        initUI(text);
    }
    
    private void initUI(String status) {
        
        setOpaque(false);
        setHorizontalAlignment(SwingConstants.CENTER);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 12));
        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        
        switch(status.toLowerCase()) {
            
            case "paid" : setBackground(new Color(46, 125, 50));
                break;
            case "pending" : setBackground(new Color(255, 152, 0));
                break;
            case "failed" : setBackground(new Color(211,47,47));
                break;
            default: setBackground(new Color(90,90,90));
        }
    }
}

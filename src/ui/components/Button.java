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
public class Button extends JButton {
    
    public Button(String text) {
        super(text);
        
        initUI();
    }
    
    private void initUI() {
        
        setFocusPainted(false);
        
        setForeground(Color.WHITE);
        setBackground(new Color(70, 70, 70));
        
        setFont(new Font("Segoe UI", Font.BOLD, 14));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        setPreferredSize(new Dimension(120, 40));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
    
    }
}

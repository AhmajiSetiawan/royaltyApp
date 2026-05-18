/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.components;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
/**
 *
 * @author AhmajiST
 */
public class TablePanel extends JTable {
     
    public TablePanel() {
        
        initUI();
    }
    
    private void initUI() {
        
        setRowHeight(32);
        setShowGrid(false);
        setIntercellSpacing(new Dimension(0, 0));
        setBackground(new Color(35, 35, 35));
        setForeground(Color.WHITE);
        setSelectionBackground(new Color(70, 70, 70));
        getTableHeader().setBackground(new Color(45, 45, 45));
        getTableHeader().setForeground(Color.WHITE);
        getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        
        setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
            
            @Override
            public Component getTableCellRendererComponent(
                    JTable title,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column
            ) {
                Component compo = super.getTableCellRendererComponent(
                        title, 
                        value, 
                        isSelected, 
                        hasFocus, 
                        row, 
                        column);
                
                if(!isSelected) {
                    compo.setBackground(row % 2 == 0 ? new Color(40, 40, 40) : new Color(32, 32, 32));
                
                }
                compo.setForeground(Color.WHITE);
                
                return compo;
            }
        });
    }
    
}

package Restaurant;

import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFilesystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFilesystem/Templates/Classes/Class.java to edit this template
 */

/**
 * @author dalpan
 */
public class validDigit implements validation {

    @Override
    public boolean validDigit(KeyEvent b) {
        char c = b.getKeyChar();
        
        // Izinkan backspace, delete, dan digit
        if(c == KeyEvent.VK_BACK_SPACE || c == KeyEvent.VK_DELETE) {
            return true;
        }
        
        // Hanya izinkan digit
        return Character.isDigit(c);
    }
}
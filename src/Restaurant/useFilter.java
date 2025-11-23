package Restaurant;

import java.awt.event.KeyEvent;

/*
 * Click nbfs://nbhost/SystemFilesystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFilesystem/Templates/Classes/Class.java to edit this template
 */

/**
 * @author dalpan
 */
public class useFilter {
    private validation valid;

    useFilter(validation v) {
        this.valid = v;
    }

    boolean filterDigit(KeyEvent n) {
        return this.valid.validDigit(n);
    }
}
package Restaurant;

/*
 * Click nbfs://nbhost/SystemFilesystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFilesystem/Templates/Classes/Class.java to edit this template
 */

/**
 * @author dalpan
 */
public class query_menu extends menu_center {

    public String[] getMenu(int id) {
        if (id >= 0 && id < menu.length) {
            return this.menu[id];
        }
        return new String[]{"Menu Tidak Ditemukan", "0"};
    }

    public int getIntPrice(String price) {
        try {
            return Integer.parseInt(price);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
package Restaurant;

import java.util.ArrayList;
import java.util.List;

/**
 * @author dalpan
 */
public class query_order extends order_center {

    private String[] menu;
    private int total;

    public String showAllOrder() {
        this.total = 0;
        query_menu qMenu = new query_menu();
        String temp = "Menu yang sudah di pesan :\n\n";
        
        if (order.isEmpty()) {
            return "Belum ada pesanan. Silakan pilih menu terlebih dahulu.";
        }
        
        boolean hasOrder = false;
        for (int i = 0; i < order.size(); i++) {
            if(order.get(i).get(1) > 0) {
                int menuId = order.get(i).get(0);
                int quantity = order.get(i).get(1);
                
                if (menuId >= 0 && menuId < 9) {
                    menu = qMenu.getMenu(menuId);
                    int price = qMenu.getIntPrice(menu[1]);
                    int subtotal = quantity * price;
                    
                    temp += menu[0] + "\tRp." + menu[1] + "\tx" + quantity + 
                           "\tRp." + subtotal + "\n" +
                           "Keterangan: " + (description.get(i).isEmpty() ? "-" : description.get(i)) + "\n\n";
                    
                    this.total += subtotal;
                    hasOrder = true;
                }
            }
        }
        
        if (!hasOrder) {
            return "Belum ada pesanan. Silakan pilih menu terlebih dahulu.";
        }
        
        temp += "--------------------------------\nTotal : Rp. " + total;
        return temp;
    }

    public int totalPayment() {
        return total;
    }
}
package Restaurant;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

/*
 * Click nbfs://nbhost/SystemFilesystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFilesystem/Templates/Classes/Class.java to edit this template
 */

/**
 * @author pramadjava
 */
public abstract class order_center {
    static List<List<Integer>> order = new ArrayList<>();
    static List<String> description = new ArrayList<>();

    public static void setValue(int index, int count, String desc) {
        int cek = -1;
        for (int i = 0; i < order.size(); i++) {
            if(index == order.get(i).get(0)) {
                cek = i;
                break;
            }
        }

        if(cek >= 0) {
            if(count <= 0) {
                order.remove(cek);
                description.remove(cek);
            } else {
                order.get(cek).set(1, count);
                description.set(cek, desc);
            }
        } else {
            if(count > 0) {
                Integer[] temp = {index, count};
                order.add(new ArrayList<>(Arrays.asList(temp)));
                description.add(desc);
            }
        }
    }

    public static int setDisplay(int index) {
        for (int i = 0; i < order.size(); i++) {
            if(index == order.get(i).get(0)) {
                return i;
            }
        }
        return -1;
    }

    public static void clearOrder() {
        order.clear();
        description.clear();
    }

    abstract String showAllOrder();
} 
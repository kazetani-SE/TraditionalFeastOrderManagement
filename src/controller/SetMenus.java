package controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import model.SetMenu;
import model.SetMenu;

public class SetMenus extends ArrayList<SetMenu> implements Serializable{
    private static final long serialVersionUID = 837769L;

    private final String pathFile = "./resource/data/FeastMenu.csv";

    public SetMenus() {
    }

    public int checkExist(String menuId) {
        for (int i = 0; i < size(); i++) {
            if(get(i).getMenuId().equals(menuId)) return i;
        }
        return -1;
    }

    public SetMenu dataToObject(String text) {
        String[] parts = text.split(",");
        if (parts.length < 4) return null;
        try {
            String menuId = parts[0].trim();
            String menuName = parts[1].trim();
            double price = Double.parseDouble(parts[2].trim());
            String ingredients = parts[3].trim();
            return new SetMenu(menuId, menuName, price, ingredients);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public void readFromFile() {
        clear();
        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {
            br.readLine(); // skip header
            String line;
            while ((line = br.readLine()) != null) {
                SetMenu menu = dataToObject(line);
                if (menu != null) {
                    add(menu);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public SetMenus showMenuList() {
        return this;
    }
}

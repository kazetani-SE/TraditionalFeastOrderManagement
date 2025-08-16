package module;

import java.io.Serializable;

public class SetMenu implements Serializable{
    private static final long serialVersionUID = 837769L;

    private String menuId;
    private String menuName;
    private double price;
    private String ingredients;

    public SetMenu() {
    }

    public SetMenu(String menuId, String menuName, double price, String ingredients) {
        this.menuId = menuId;
        this.menuName = menuName;
        this.price = price;
        this.ingredients = ingredients;
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public String getMenuId() {
        return menuId;
    }

    public void setMenuId(String menuId) {
        this.menuId = menuId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    @Override
    public String toString() {
        return String.format(
            "----------------------------------------------------\n" +
            "Code       :%s%n" +
            "Name       :%s%n" +
            "Price      : %, .0f Vnd%n" +
            "Ingredients:%n%s%n",
            menuId,
            menuName,
            price,
            formatIngredients(ingredients)
        );
    }

    private String formatIngredients(String ingredients) {
        // Thay '#' thành xuống dòng, giữ nguyên dấu "+"
        return ingredients.replace("#", "\n");
    }
}

package model;

import controller.SetMenus;
import controller.Customers;
import util.Inputter;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import view.DisplayUser;

public class Order implements Serializable{    
    private static final long serialVersionUID = 798268L;

    private String orderCode;
    private String customerId;
    private String menuId;
    private int numOfTables;
    private Date eventDate;
    private double totalCost;

    public Order(Customers customers, SetMenus menus, String cusID, String menId) {
        Inputter ipt = new Inputter();
        int cusExist = customers.checkExist(cusID);
        int menuExist = menus.checkExist(menId);
        if (cusExist != -1 && menuExist != -1){
            this.orderCode = generateOrderCode();
            this.customerId = cusID;
            this.menuId = menId;
            this.numOfTables = ipt.getPositiveInt(DisplayUser.ENTER_NUMBER_OF_TABLE);
            this.totalCost = menus.get(menuExist).getPrice() * this.numOfTables;
            this.eventDate = ipt.getDate(DisplayUser.ORDER_ENTER_DATE);
        } else {
            DisplayUser.DisplayIdOrderError();
        }
        
    }


    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getMenuId() {
        return menuId;
    }

    public void setMenuId(String menuId) {
        this.menuId = menuId;
    }

    public int getNumOfTables() {
        return numOfTables;
    }

    public void setNumOfTables(int numOfTables) {
        this.numOfTables = numOfTables;
    }

    public Date getEventDate() {
        return eventDate;
    }

    public void setEventDate(Date eventDate) {
        this.eventDate = eventDate;
    }

    public double getTotalCost() {
        return totalCost;
    }

    private String generateOrderCode(){
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddhhmmss");
        return sdf.format(date);
    }

    @Override
    public String toString() {
        return String.format(
                "Order Code: %s%nCustomer ID: %s%nMenu ID: %s%nNumber of Tables: %d%nEvent Date: %s",
                orderCode, customerId, menuId, numOfTables, eventDate
        );
    }
    
    public String formatOrder(Customers customers, SetMenus menus){
        int cusIndex = customers.checkExist(customerId);
        int menuIndex = menus.checkExist(menuId);
        return String.format(
            "----------------------------------------------------\n" +
            "Customer order information [Order ID: %s]\n" +
            "----------------------------------------------------\n" +
            "Customer code   : %s%n" +
            "Customer name   : %s%n" +
            "Phone number    : %s%n" +
            "Email           : %s%n" +
            "----------------------------------------------------\n" +
            "Code of Set Menu: %s%n" +
            "Set menu name   : %s%n" +
            "Event date      : %s%n" +
            "Number of tables: %d%n" +
            "Price           : %,.2f Vnd%n" +
            "Ingredients:%n%s%n" +
            "----------------------------------------------------\n" +
            "Total cost      : %,.2f Vnd%n" +
            "----------------------------------------------------\n",
            orderCode,
            customers.get(cusIndex).getid(),
            customers.get(cusIndex).getName(),
            customers.get(cusIndex).getPhone(),
            customers.get(cusIndex).getEmail(),
            menus.get(menuIndex).getMenuId(),
            menus.get(menuIndex).getMenuName(),
            new SimpleDateFormat("dd/MM/yyyy").format(eventDate),
            numOfTables,
            menus.get(menuIndex).getPrice(),
            menus.get(menuIndex).getIngredients().replace("#", "\n"),
            totalCost
        );
    }
}

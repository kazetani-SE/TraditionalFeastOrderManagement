package controller;

import util.Inputter;
import model.Customer;
import model.Order;
import view.DisplayUser;

public class HandleInputController {
    public static boolean getInput(int choice, Customers customers, Orders orders, SetMenus menus) {
        Inputter ipt = new Inputter();

        switch (choice) {
            // Customer cases
            case 0:
                return false;
            case 1:
                customers.addNew(new Customer());
                break;
            case 2:
                DisplayUser.displayCustomer(customers.showAll());
                break;
            case 3:
                DisplayUser.displaySearching();
                getCustomerSearching(
                    ipt.isValidChoice(Inputter.NUM_OF_MAX_CUSTOMER_SEARCH, Inputter.NUM_OF_MIN_USER_ACTION, DisplayUser.ENTER_CHOICE),
                    customers
                );
                break;
            case 4:
                DisplayUser.checkUpdate(customers.update(new Customer()));
                break;
            case 5:
                customers.saveToFile();
                break;

            // Order cases
            case 6:
                Order newOrder = new Order(customers, menus, ipt.getCustomerId(DisplayUser.CUSTOMER_ENTER_ID), ipt.getString(DisplayUser.MENU_ENTER_ID));
                orders.addNew(newOrder);
                DisplayUser.displayOrder(newOrder, customers, menus);
                break;
            case 7:
                DisplayUser.displayOrder(orders);
                break;
            case 8:
                getOrderSearching(customers, orders, menus);
                break;
            case 9:
                DisplayUser.checkUpdate(orders.update(new Order(customers, menus, ipt.getCustomerId(DisplayUser.CUSTOMER_ENTER_ID), ipt.getString(DisplayUser.MENU_ENTER_ID))));
                break;
            case 10:
                orders.saveToFile();
                break;

            // Set menu case
            case 11:
                DisplayUser.displaySetMenu(menus.showMenuList());
                break;
        }


        return true;
    }


    public static void getCustomerSearching(int choice, Customers customers){
        Inputter ipt = new Inputter();
        switch (choice){
            case 0:
                break;
            case 1:
                DisplayUser.displayCustomer(customers.filterByName(ipt.getName(DisplayUser.CUSTOMER_ENTER_NAME)));
                break;
            case 2:
                DisplayUser.displayCustomer(customers.searchById(ipt.getCustomerId(DisplayUser.CUSTOMER_ENTER_ID)));
        }
    }
    
    public static void getOrderSearching(Customers customers, Orders orders, SetMenus menus){
        Inputter ipt = new Inputter();
        Order target = orders.searchById(ipt.getString(DisplayUser.ORDER_ENTER_ID));
        DisplayUser.displayOrder(target, customers, menus);
    }
}

package view;

import java.text.SimpleDateFormat;
import java.util.List;
import model.Customer;
import controller.Customers;
import model.Order;
import controller.Orders;
import model.SetMenu;
import controller.SetMenus;

public class DisplayUser {
    public static final String ENTER_CHOICE = "Enter your choice";
    
    public static final String CUSTOMER_ENTER_NAME   = "Enter the customer's name";
    public static final String CUSTOMER_ENTER_ID     = "Enter the customer's id";
    public static final String CUSTOMER_ENTER_PHONE  = "Enter the customer's phone";
    public static final String CUSTOMER_ENTER_EMAIL  = "Enter the customer's email";
    public static final String CUSTOMER_NOT_SAVED    = "The customers's file have not been saved, do you want to save (1.Y/0.N)";

    public static final String ORDER_ENTER_ID        = "Enter the order's id";
    public static final String ORDER_ENTER_DATE      = "Enter the order date";
    public static final String ORDER_ENTER_MENU_CODE = "Enter the menu code";
    public static final String ORDER_ENTER_TABLE_NUM = "Enter the number of tables";
    public static final String ENTER_NUMBER_OF_TABLE = "Enter the number of table";
    public static final String ORDER_NOT_SAVED    = "The orders's file have not been saved, do you want to save (1.Y/0.N)";
    
    public static final String MENU_ENTER_ID         = "Enter the menu's id";
    
    private DisplayUser() {}

    public static void displayMenu() {
        System.out.println("===== Customer's Menu =====");
        System.out.println("1. Add new customer");
        System.out.println("2. View customer list");
        System.out.println("3. Search customer");
        System.out.println("4. Update customer");
        System.out.println("5. Save customers to file");

        System.out.println("===== Order's Menu =====");
        System.out.println("6. Add new order");
        System.out.println("7. View order list");
        System.out.println("8. Search order");
        System.out.println("9. Update order");
        System.out.println("10. Save orders to file");

        System.out.println("===== Set menu's Menu =====");
        System.out.println("11. Show menu list");
        System.out.println("0. Exit");
    }

    public static void displaySearching() {
        System.out.println("===== Search Customer =====");
        System.out.println("1. Search by name");
        System.out.println("2. Search by id");
        System.out.println("0. Exit");
    }

    public static void checkUpdate(boolean check){
        if (check) {
            System.out.println("Update Successful");
            return;
        }
        System.out.println("Update failed, please check the information and try again!");
    }
    
    public static void DisplayIdCustomerError(){
        System.out.println("Id wrong or existed, please check the information and try again!");
    }
    
    public static void DisplayIdOrderError(){
        System.out.println("Id of customer or menu wrong or does not exist, please check and try again!");
    }
    
    public static void DisplayCustomerDupplicate(){
        System.out.println("Dupplicate data!");
    }
    
    public static void displaySetMenu(SetMenus menus){
        System.out.print("====================================================\n" +
                         "List of Set Menus for ordering party:\n" +
                         "====================================================\n");
        for (SetMenu sm : menus) {
            System.out.print(sm);
        }
        
        System.out.println("----------------------------------------------------");
    }
    
    public static void displayOrder(Orders orders, Customers customers, SetMenus menus){
        if(orders.isEmpty()) {
            System.out.println("No order matched!");
            return;
        }
        for (Order o : orders) {
            System.out.printf(o.formatOrder(customers, menus));
        }
    }
    
    public static void displayOrder(Order order, Customers customers, SetMenus menus){
        if(order == null) {
            System.out.println("No order matched!");
            return;
        }
        System.out.printf(order.formatOrder(customers, menus));
    }
    
    public static void displayOrder(Orders orders) {
        if (orders == null || orders.isEmpty()) {
            System.out.println("No orders to display.");
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("%-14s| %-12s| %-12s| %-8s| %-12s| %-7s| %-12s%n",
                "ID", "Event date", "Customer ID", "Set Menu", "Price", "Tables", "Cost");
        System.out.println("-----------------------------------------------------------------------------------------");

        for (Order order : orders) {
            double price = order.getTotalCost() / order.getNumOfTables();
            System.out.printf("%-8s| %-12s| %-12s| %-8s| %,12.0f| %7d| %,12.0f%n",
                    order.getOrderCode(),
                    sdf.format(order.getEventDate()),
                    order.getCustomerId(),
                    order.getMenuId(),
                    price,
                    order.getNumOfTables(),
                    order.getTotalCost()
            );
        }

        System.out.println("-----------------------------------------------------------------------------------------");
    }
    
    private static void printHeaderCustomers() {
        System.out.println("--------------------------------------------------------------"
                + "------------------------------");
        System.out.printf("%-6s | %-25s | %-11s | %-25s%n", 
                "Code", "Customer Name", "Phone", "Email");
        System.out.println("--------------------------------------------------------------"
                + "------------------------------");
    }
    
    public static void displayCustomer(List<Customer> list){
        if(list.isEmpty()) {
            System.out.println("No one matchs the search criteria!");
            return;
        }
        printHeaderCustomers();
        for (Customer c : list) {
            System.out.println(c);
        }
        System.out.println("--------------------------------------------------------------"
                + "------------------------------");
    }
    
    
    public static void displayCustomer(Customer customer){
        if(customer == null) {
            System.out.println("No one matchs the search criteria!");
            return;
        }
        printHeaderCustomers();
        System.out.println(customer);
        System.out.println("--------------------------------------------------------------"
                + "------------------------------");
    }
    
}

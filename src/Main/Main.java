/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Main;

import controller.MainLoop;
import controller.Customers;
import controller.Orders;
import controller.SetMenus;

/**
 *
 * @author User
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Customers customers = new Customers();
        Orders orders = new Orders();
        SetMenus setMenus = new SetMenus();
        
        customers.readFromFile();
        orders.readFromFile();
        setMenus.readFromFile();
        
        MainLoop.running(customers, orders, setMenus);
        MainLoop.endRunning(customers, orders);
    }
    
}

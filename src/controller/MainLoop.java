/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import util.Inputter;
import module.Customers;
import module.Orders;
import module.SetMenus;
import module.Workable;
import view.DisplayUser;

/**
 *
 * @author User
 */
public class MainLoop {
    private static boolean goOn = true;
    private static Inputter ipt = new Inputter();

    private MainLoop() {
    }
    
    public static void running(Customers c, Orders o, SetMenus m){
        do{
            DisplayUser.displayMenu();
            goOn = HandleInput.getInput(ipt.isValidChoice(Inputter.NUM_OF_MAX_USER_ACTION, Inputter.NUM_OF_MIN_USER_ACTION, DisplayUser.ENTER_CHOICE), c, o, m);
        }while(goOn);
    }
    
    public static void endRunning(Customers c, Orders o){
        askToSaveIfNeeded(c, DisplayUser.CUSTOMER_NOT_SAVED);
        askToSaveIfNeeded(o, DisplayUser.ORDER_NOT_SAVED);
    }
    
    private static void askToSaveIfNeeded(Workable w, String mess){
        if(!w.isSaved()){
            if(ipt.isValidChoice(Inputter.NUM_OF_MAX_SAVED_CHOICE, 0, mess) == 1){
                w.saveToFile();
            }
        }
    }
}

package controller;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import view.DisplayUser;
import java.io.Serializable;
import model.Order;
import model.Order;
import model.Order;
import model.Order;
import model.Workable;
import model.Workable;
import model.Workable;
import model.Workable;

@SuppressWarnings("unchecked")
public class Orders extends ArrayList<Order>
                    implements Workable<Order>, Serializable
{
    private static final long serialVersionUID = 798268L;
    private final String pathFile = "./resource/data/Order.dat";
    private transient boolean isSaved;

    public Orders() {
        isSaved = false;
    }

    @Override
    public boolean isSaved() {
        return isSaved;
    }

    public boolean isDuplicate(Order x) {
        for (Order o : this) {
                if (o.getCustomerId().equals(x.getCustomerId()) &&
                o.getMenuId().equals(x.getMenuId()) &&
                o.getEventDate().equals(x.getEventDate())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void addNew(Order x) {
        if (!isDuplicate(x) && x.getOrderCode() != null) {
            add(x);
            isSaved = false;
            return;
        }
        
        DisplayUser.DisplayCustomerDupplicate();
    }

    public int checkExist(String  id){
        for (int i = 0; i < size(); i++) {
            if(get(i).getOrderCode().equals(id)) return i;
        }
        return -1;
    }

    @Override
    public boolean update(Order x) {
        int index = checkExist(x.getOrderCode());
        if (index != -1) {
            set(index, x);
            isSaved = false;
            return true;
        }
        return false;
    }

    @Override
    public Order searchById(String id) {
        for (Order o : this) {
            if (o.getOrderCode().equals(id)) {
                return o;
            }
        }
        return null;
    }

    public Orders showAll() {
        return this;
    }

    @Override
    public void readFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(Paths.get(pathFile)))) {
            ArrayList<Order> list = (ArrayList<Order>) ois.readObject();
            clear();
            addAll(list);
            isSaved = true;
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    @Override
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(Paths.get(pathFile)))) {
            oos.writeObject(new ArrayList<>(this));
            isSaved = true;
        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}

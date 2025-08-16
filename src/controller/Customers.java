package controller;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import view.DisplayUser;
import java.io.Serializable;
import model.Customer;
import model.Customer;
import model.Customer;
import model.Workable;
import model.Workable;
import model.Workable;

public class Customers extends ArrayList<Customer>
                        implements Workable<Customer>, Serializable 
{
    private static final long serialVersionUID = 678583L;
    private final String pathFile = "./resource/data/Customer.dat";
    private transient boolean isSaved;

    public Customers() {
        isSaved = false;
    }

    @Override
    public boolean isSaved() {
        return isSaved;
    }
    
    public boolean isDuplicate(Customer x) {
        for (Customer c : this) {
            if (c.getid().equals(x.getid())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void addNew(Customer x) {
        if(!isDuplicate(x) && x.getid() != null){
            add(x);
            isSaved = false;
            return;
        }
        
        DisplayUser.DisplayIdCustomerError();
    }

    public int checkExist(String  id){
        for (int i = 0; i < size(); i++) {
            if(get(i).getid().equals(id)) return i;
        }
        return -1;
    }

    @Override
    public boolean update(Customer x) {
        int index = checkExist(x.getid());
        if(index != -1){
            set(index, x);
            isSaved = false;
            return true;
        }

        return false;
    }

    @Override
    public Customer searchById(String id) {
        for (Customer c : this) {
            if (c.getid().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public List<Customer> filterByName(String name) {
        List<Customer> result = new ArrayList<>();
        for (Customer c : this) {
            if (c.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(c);
            }
        }
        return result;
    }

    public Customers showAll() {
        return this;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void readFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(Paths.get(pathFile)))) {
            clear();
            addAll((List<Customer>) ois.readObject());
            isSaved = true;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(Paths.get(pathFile)))) {
            oos.writeObject(new ArrayList<>(this));
            isSaved = true;
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}

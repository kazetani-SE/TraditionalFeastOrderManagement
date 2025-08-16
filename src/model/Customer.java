package model;

import util.Inputter;
import java.io.Serializable;
import java.util.Arrays;
import view.DisplayUser;

public class Customer implements Serializable{
    private static final long serialVersionUID = 678583L;
    private String id;
    private String name;
    private String email;
    private String phone;

    public Customer() {
        Inputter ipt = new Inputter();
        this.id = ipt.getCustomerId(DisplayUser.CUSTOMER_ENTER_ID);
        this.name = ipt.getName(DisplayUser.CUSTOMER_ENTER_NAME);
        this.email = ipt.getEmail(DisplayUser.CUSTOMER_ENTER_EMAIL);
        this.phone = ipt.getPhone(DisplayUser.CUSTOMER_ENTER_PHONE);
    }

    public String getid() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void setid(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        String formattedName = formatName(name);
        return String.format("%-6s | %-25s | %-11s | %-25s", 
            id, formattedName, phone, email);
    }
    
    private String formatName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return fullName;
        }

        String[] parts = fullName.trim().split("\\s+");
        if (parts.length == 1) {
            return parts[0];
        }

        String lastName = parts[parts.length - 1]; // Tên
        String firstAndMiddle = String.join(" ", Arrays.copyOfRange(parts, 0, parts.length - 1)); // Họ + tên đệm

        return String.format("%s, %s", lastName, firstAndMiddle);
    }
}

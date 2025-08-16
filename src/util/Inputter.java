package util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import view.DisplayUser;

import java.util.Scanner;

public class Inputter {
    public static final int NUM_OF_MAX_USER_ACTION = 11;
    public static final int NUM_OF_MAX_CUSTOMER_SEARCH = 2;
    public static final int NUM_OF_MIN_USER_ACTION = 0;
    public static final int NUM_OF_MAX_SAVED_CHOICE = 1;

    private Scanner scn;

    public Inputter() {
        this.scn = new Scanner(System.in);
    }

    public String getString(String mess) {
        System.out.print(mess + ": ");
        return scn.nextLine();
    }

    public String getString(String mess, String pattern, boolean trimInput) {
        String input;
        do {
            System.out.print(mess + ": ");
            input = scn.nextLine();
            if (trimInput) {
                input = input.trim();
            }
            if (Acceptable.isValid(input, pattern)) {
                return input;
            }
            System.out.println("Invalid format. Please try again.");
        } while (true);
    }

    public int getInt(String mess) {
        String temp = getString(mess, Acceptable.INTEGER_VALID, true);
        return Integer.parseInt(temp);
    }

    public int getPositiveInt(String mess) {
        String temp = getString(mess, Acceptable.POSITIVE_INT_VALID, true);
        return Integer.parseInt(temp);
    }

    public double getDouble(String mess) {
        String temp = getString(mess, Acceptable.DOUBLE_VALID, true);
        return Double.parseDouble(temp);
    }

    public double getPositiveDouble(String mess) {
        String temp = getString(mess, Acceptable.POSITIVE_DOUBLE_VALID, true);
        return Double.parseDouble(temp);
    }

    public String getEmail(String mess) {
        return getString(mess, Acceptable.EMAIL_VALID, false);
    }

    public String getCustomerId(String mess) {
        return getString(mess, Acceptable.CUS_ID_VALID, false);
    }

    public String getPhone(String mess) {
        return getString(mess, Acceptable.PHONE_VALID, true);
    }

    public String getName(String mess) {
        return getString(mess, Acceptable.NAME_VALID, false);
    }

    public Date getDate(String mess){
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false); // Không cho phép ngày sai tự sửa thành đúng
        while (true) {
            String dateStr = getString(mess, "\\d{2}/\\d{2}/\\d{4}", true);
            try {
                Date date = sdf.parse(dateStr);

                Date today = new Date();
                today = sdf.parse(sdf.format(today));

                if (!date.before(today)) {
                    return date;
                } else {
                    System.out.println("Date must be in the future, please try again!");
                }
            } catch (ParseException e) {
                System.out.println("Invalid date, please try again!");
            }
        }
    }

    public int isValidChoice(int maxChoice, int minChoice, String mess) {
        int choice;
        do {
            choice = getInt(mess);
        } while (choice > maxChoice || choice < minChoice);
        return choice;
    }
}

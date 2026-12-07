package data;

import java.io.FileNotFoundException;

public class Driver {

    public static void main(String[] args) {

        OrderDB db = new OrderDB();

        try {
            db.loadOrders("orders.txt");
            db.showOrders();
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}

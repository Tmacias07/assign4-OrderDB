package data;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class OrderDB {
	Order[] orders;
	
	
	public void loadOrders(String fileName) throws FileNotFoundException{
			File file = new File(fileName);
			Scanner input = new Scanner(file);
			
			int ordCnt = 0;
			input.nextLine();
			while(input.hasNextLine()) {
				input.nextLine();
				ordCnt++;
			}
			input.close();
			
			orders = new Order[ordCnt];
			
			input = new Scanner(file);
			
			int index = 0;
			input.nextLine();
			while(input.hasNextLine()){
				String str = input.nextLine();
				String[] parts = str.split(",");
				
				int id = Integer.parseInt(parts[0]);
				String item = (parts[2]);
				double cost = Double.parseDouble(parts[3]);
				
				orders[index] = new Order(id, item, cost);
				index++;
			}
			
			input.close();

		
	}
	
	public void showOrders() {
	    System.out.printf("%-8s %-30s %10s%n",
	            "Order ID", "Product", "Total Amt");

	    System.out.printf("%-8s %-30s %10s%n",
	            "--------", "-------", "---------");

	    for (Order order : orders) {
	        System.out.printf("%-8d %-30s %10.2f%n",
	                order.getID(),
	                order.getItem(),
	                order.getCost());
	    }

		
	}
}

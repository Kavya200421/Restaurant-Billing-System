package javaconsolepocs;
import java.util.*;
public class RestaurentBillingSystem {
	
	public static void main(String[] args) {
		int grandTotal=0;
		Scanner scr=new Scanner(System.in);
		String billDetails = "";
		int choice;
		do{
			System.out.println("==========================================");
			System.out.println("       WELCOME TO KAVYA RESTAURANT");
			System.out.println("==========================================");
			System.out.println("\n--------- MAIN MENU ---------");
			System.out.println("1. Veg Main Course");
			System.out.println("2. Non-Veg Main Course");
			System.out.println("3. Starters");
			System.out.println("4. Drinks");
			System.out.println("5. Desserts");
			System.out.println("6. Generate Bill");
			System.out.println("7. Cancel Order & Exit");
			System.out.println("-----------------------------");
			System.out.print("Enter Your Choice : ");
			choice =scr.nextInt();
			switch(choice) {
				case 1:
					System.out.println("\n------ VEG MAIN COURSE ------");
					System.out.println("1. Veg Biryani          Rs.180");
					System.out.println("2. Paneer Biryani       Rs.220");
					System.out.println("3. Veg Fried Rice       Rs.150");
					System.out.println("4. Mushroom Biryani     Rs.230");
					System.out.println("-----------------------------");
					System.out.print("Select Item : ");
					int item=scr.nextInt();
					switch(item) {
					case 1:{
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 180 * qty;
						grandTotal += amount;
						billDetails += "Veg Biryani\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 2:{
						System.out.println("You selected Paneer Biryani cost is Rs.220");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 220 * qty;
						grandTotal += amount;
						billDetails += "Paneer Biryani\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 3:{
						System.out.println("You selected Veg Fried Rice  cost is Rs.150");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 150 * qty;
						grandTotal += amount;
						billDetails += "Veg Fried Rice\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 4:{
						System.out.println("You selected Mashroom Biryani  cost is Rs.230");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 230 * qty;
						grandTotal += amount;
						billDetails += "Mushroom Biryani\t" + qty + "\t" + amount + "\n";
					}
					default:
						System.out.println("Sorry The item is not available");
						break;
					}
					break;
				case 2:
					System.out.println("\n---- NON-VEG MAIN COURSE ----");
					System.out.println("1. Chicken Biryani      Rs.250");
					System.out.println("2. Mutton Biryani       Rs.320");
					System.out.println("3. Chicken Fried Rice   Rs.220");
					System.out.println("4. Chicken Noodles      Rs.200");
					System.out.println("-----------------------------");

					System.out.print("Select Item : ");
					int item1=scr.nextInt();
					switch(item1) {
					case 1:{
						System.out.println("You selected chiecken Biryani cost is Rs.250");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 250 * qty;
						grandTotal += amount;
						billDetails += "Chicken Biryani\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 2:{
						System.out.println("You selected Mutton Biryanii cost is Rs.320");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 320 * qty;
						grandTotal += amount;
						billDetails += "Mutton Biryani\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 3:{
						System.out.println("You selected Chicken Fried Rice  cost is Rs.220");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 220 * qty;
						grandTotal += amount;
						break;
					}
					case 4:{
						System.out.println("You selected Chicken Noodles  cost is Rs.200");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 200 * qty;
						grandTotal += amount;
						billDetails += "Chicken Fried Rice\t" + qty + "\t" + amount + "\n";
						break;
					}
					default:
						System.out.println("Sorry The item is not available");
						break;
					}
					break;
				case 3:
					System.out.println("\n--------- STARTERS ---------");
					System.out.println("1. Gobi Manchurian      Rs.140");
					System.out.println("2. Paneer 65            Rs.180");
					System.out.println("3. Chicken 65           Rs.220");
					System.out.println("4. Chilli Chicken       Rs.240");
					System.out.println("----------------------------");
					System.out.print("Select Item : ");
					int item3=scr.nextInt();
					switch(item3) {
					case 1:{
						System.out.println("You selected Gobi Manchurian cost is Rs.140");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 140 * qty;
						grandTotal += amount;
						billDetails += "Gobi Manchurian\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 2:{
						System.out.println("You selected Paneer 65  cost is Rs.180");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 180 * qty;
						grandTotal += amount;
						billDetails += "Paneer 65\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 3:{
						System.out.println("You selected  Chicken 65   cost is Rs.220");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 220 * qty;
						grandTotal += amount;
						billDetails += "Chicken 65\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 4:{
						System.out.println("You selected Chilli Chicken   cost is Rs.240");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 240 * qty;
						grandTotal += amount;
						billDetails += "Chilli Chicken\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					default:
						System.out.println("Sorry The item is not available");
						break;
					}
					break;
				case 4:
					System.out.println("\n---------- DRINKS ----------");
					System.out.println("1. Coke                 Rs.40");
					System.out.println("2. Sprite               Rs.40");
					System.out.println("3. Thums Up             Rs.40");
					System.out.println("4. Lime Soda            Rs.50");
					System.out.println("----------------------------");

					System.out.print("Select Item : ");
					int item4=scr.nextInt();
					switch(item4) {
					case 1:{
						System.out.println("You selected  Coke cost is Rs.40");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 40 * qty;
						grandTotal += amount;
						billDetails += "Coke\t\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 2:{
						System.out.println("You selected Sprite cost is Rs.40");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 40 * qty;
						grandTotal += amount;
						billDetails += "Sprite\t\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 3:{
						System.out.println("You selected Thums Up cost is Rs.40");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 40 * qty;
						grandTotal += amount;
						billDetails += "Thums Up\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 4:{
						System.out.println("You selected Lime Soda cost is Rs.40");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 40 * qty;
						grandTotal += amount;
						billDetails += "Lime Soda\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					default:
						System.out.println("Sorry The item is not available");
						break;
					}
					break;
				case 5:
					System.out.println("\n--------- DESSERTS ---------");
					System.out.println("1. Ice Cream            Rs.60");
					System.out.println("2. Gulab Jamun          Rs.50");
					System.out.println("3. Brownie              Rs.120");
					System.out.println("4. Fruit Salad          Rs.100");
					System.out.println("----------------------------");

					System.out.print("Select Item : ");
					int item2=scr.nextInt();
					switch(item2) {
					case 1:{
						System.out.println("You selected  Ice Cream is Rs.60");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 60 * qty;
						grandTotal += amount;
						billDetails += "Ice Cream\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 2:{
						System.out.println("You selected Gulab Jamun is Rs.50");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 50 * qty;
						grandTotal += amount;
						billDetails += "Gulab Jamun\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 3:{
						System.out.println("You selected Brownie cost is Rs.120");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 120 * qty;
						grandTotal += amount;
						billDetails += "Brownie\t\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					case 4:{
						System.out.println("You selected Fruit Salad cost is Rs.100");
						System.out.print("Enter Quantity : ");
						int qty = scr.nextInt();
						int amount = 100 * qty;
						grandTotal += amount;
						billDetails += "Brownie\t\t\t" + qty + "\t" + amount + "\n";
						billDetails += "Fruit Salad\t\t" + qty + "\t" + amount + "\n";
						break;
					}
					default:{
						System.out.println("Sorry The item is not available");
						break;
					}
					}
					break;
				case 6:
					 double gstAmount = grandTotal * 0.05;
					    double finalBill = grandTotal + gstAmount;

					    System.out.println("\n================================");
					    System.out.println("         KAVYA RESTAURANT");
					    System.out.println("================================");

					    System.out.println("Item\t\t\tQty\tAmount");
					    System.out.println("--------------------------------");
					    System.out.println(billDetails);

					    System.out.println("--------------------------------");
					    System.out.println("Subtotal      : Rs." + grandTotal);
					    System.out.println("GST (5%)      : Rs." + gstAmount);
					    System.out.println("--------------------------------");
					    System.out.println("Final Bill    : Rs." + finalBill);
					    System.out.println("================================");
					    System.out.println("Thank You! Visit Again.");

					    choice = 7;   // Exit application after bill generation
					    break;
				case 7:
					  grandTotal = 0;
					    billDetails = "";

					    System.out.println("\n================================");
					    System.out.println("       ORDER CANCELLED");
					    System.out.println("================================");
					    System.out.println("Thank You For Visiting Kavya Restaurant!");
					    System.out.println("Have a Nice Day 😊");

					    System.exit(0);
					    break;
			}
					
		}while(choice!=7);
	}
}




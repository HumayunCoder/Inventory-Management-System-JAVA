package Inventory_management_system;

import javax.swing.JOptionPane;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DataBase db = new DataBase();
		InventoryList IL = db.loadData();
		int Choice;
		do {
            String ch = JOptionPane.showInputDialog(
                    null,
                    "Press 1 for Add product\n" +
                    "Press 2 for Extend quantity\n" +
                    "Press 3 for Sale product\n" +
                    "Press 4 for Check price of specific product\n" +
                    "Press 5 for Total Investment\n" +
                    "Press 6 for Applid tax\n" +
                    "Press 7 for Delete product\n" +
                    "Press 8 for Update product\n" +
                    "Press 9 for show product of specific company\n" +
                    "Press 10 for Display\n" +
                    "Press 11 for Exit"
                    
            );
            Choice = Integer.parseInt(ch);

            switch (Choice) {
                case 1: {
                	boolean chk;
                	int id;
                	String name = JOptionPane.showInputDialog(null, "Enter product name:");
                	do {
                		id = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter product id:"));
                        chk=IL.productexist(id);
                        if(chk) {
             
                        	JOptionPane.showMessageDialog(null, "This product is already exist!");
                        }
                	}while(chk);                   
                    double qty= Double.parseDouble(JOptionPane.showInputDialog(null, "Enter product quantity:"));
                    int price = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter product price:"));
                    String company = JOptionPane.showInputDialog(null, "Enter product company:");
                    IL.addproduct(id, name, qty, price,company);
                    break;
                }
                case 2:{
                	String name = JOptionPane.showInputDialog(null, "Enter product name:");
                	double qty= Double.parseDouble(JOptionPane.showInputDialog(null, "Enter product quantity:"));
                	IL.extendqty(name, qty);
                	break;
                }
                case 3:{
                	String name = JOptionPane.showInputDialog(null, "Enter product name:");
                	double qty= Double.parseDouble(JOptionPane.showInputDialog(null, "Enter product quantity:"));
                	IL.saleproduct(name,qty);
                	break;
                }
                case 4:{
                	String name = JOptionPane.showInputDialog(null, "Enter product name:");
                	IL.checkprice(name);
                	break;
                }
                case 5:{
                	IL.totalinvestment();
                	break;
                }
                case 6:{
                	String name = JOptionPane.showInputDialog(null, "Enter product name:");
                	int tax= Integer.parseInt(JOptionPane.showInputDialog(null, "Enter tax:"));
                	IL.appliedtax(name, tax);
                	break;
                }
                case 7:{
                	String name = JOptionPane.showInputDialog(null, "Enter product name:");
                	IL.delete(name);
                	break;
                }
                case 8:{
                	String Name = JOptionPane.showInputDialog(null, "Enter product name for update:");
                	String name= JOptionPane.showInputDialog(null, "Enter new name:");
                	int id= Integer.parseInt(JOptionPane.showInputDialog(null, "Enter new id:"));
                	double qty= Double.parseDouble(JOptionPane.showInputDialog(null, "Enter new quantity:"));
                    int price = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter new price:"));
                    IL.update(Name, id, name, qty, price);
                	break;
                }
                case 9:{
                	String company = JOptionPane.showInputDialog(null, "Enter product company:");
                	IL.companypro(company);
                	break;
                }
                case 10:{
                	IL.display();
                	break;
                }
                case 11:{
                	db.deleteData();
                	IL.databaseInsert(db);
                	JOptionPane.showMessageDialog(null, "Phir milain gy...");
                	break;
                }
                default:{
                	JOptionPane.showMessageDialog(null, "Invalid choice!");
                }
            }
		}while(Choice!=11);
	}

}

package Inventory_management_system;

import javax.swing.JOptionPane;

public class InventoryList {
	Product start;
	
	public InventoryList() {
		start=null;
	}
	public void addproduct(int id,String name,double qty,int price,String company) {
		Product list=new Product();
		list.id=id;
		list.proName=name;
		list.qty=qty;
		list.price=price;
		list.company=company;
		if(start==null) {
			start=list;
		}
		else {
			Product last=searchlast();
			last.next=list;
		}
		list.next=null;
	}
	
	public Product searchlast() {
		Product p1=start;
		while(p1.next!=null) {
			p1=p1.next;
		}
		return p1;
	}
	public boolean productexist(int id) {
		Product p1=start;
		while(p1!=null) {
			if(p1.id==id) {
				return true;
			}
			p1=p1.next;			
		}
		return false;
	}
	public void extendqty(String name, double qty) {
		Product p1=search(name);
		if(p1==null) {
			JOptionPane.showMessageDialog(null, "Product not found!");
		}
		else {
			p1.qty+=qty;
			JOptionPane.showMessageDialog(null, "Quantity updated successfully...");
			JOptionPane.showMessageDialog(null, "New qunantity: "+p1.qty);
		}
	}
	public void saleproduct(String name,double qty) {		
		Product p1=search(name);
		if(p1==null) {
			JOptionPane.showMessageDialog(null, "Product not found!");
		}
		else {
			if(p1.qty>=qty) {
				p1.qty-=qty;
				JOptionPane.showMessageDialog(null, "Product sale successfully...");
			}
			else {
				JOptionPane.showMessageDialog(null, "Insufficient quantity!");
			}
		}
	}
	public void checkprice(String name) {
		Product p1=search(name);
		JOptionPane.showMessageDialog(null, "The price of this product is: "+p1.price);
	}
	public void totalinvestment() {
		double price=0;
		Product p1=start;
		while(p1!=null) {
			price+=p1.qty*p1.price;
			p1=p1.next;
			
		}
		JOptionPane.showMessageDialog(null, "Total investment: "+price);		
	}
	public void appliedtax(String name,int tax) {
		Product p1=search(name);
		p1.price+=(p1.price*tax)/100;
		JOptionPane.showMessageDialog(null, "Tax applied Successfully....");
	}
	public Product search(String name) {
		Product p1=start;
		while(p1!=null) {
			if(p1.proName.equalsIgnoreCase(name)) {
				return p1;
			}
			p1=p1.next;
		}
		return null;
	}
	public void delete(String name) {
		if (start == null) {
            JOptionPane.showMessageDialog(null, "List is empty!");
            return;
        }
        if (start.proName.equalsIgnoreCase(name)) {
            start = start.next;
            JOptionPane.showMessageDialog(null, "Product deleted!");
            return;
        }

        Product p1 = start;
        Product p2 = null;

        while (p1 != null && !p1.proName.equalsIgnoreCase(name)) {
            p2 = p1;
            p1 = p1.next;
        }

        if (p1 == null) {
            JOptionPane.showMessageDialog(null, "Product not found!");
        } else {
            p2.next = p1.next;
            JOptionPane.showMessageDialog(null, "Product deleted!");
        }
	}
	public void update(String Name,int id,String name,double qty,int price) {
		Product p1=search(Name);
		if(p1==null) {
			JOptionPane.showMessageDialog(null, "Product not found!");
		}
		else {
			p1.proName=name;
			p1.id=id;
			p1.qty=qty;
			p1.price=price;
		}
	}
	public void display() {
		Product p1=start;
		while(p1!=null) {
			JOptionPane.showMessageDialog(null,p1.proName+"   "+p1.id+"   "+p1.qty+"   "+p1.price);
			p1=p1.next;
			
		}
	}
	public void databaseInsert(DataBase db) {
	    Product p1 = start;
	    while (p1 != null) {
	    	db.insertData(p1);
	        p1 = p1.next;
	    }
	}
	public void companypro(String company) {
		Product p1=start;
		while(p1!=null) {
			if(p1.company.equalsIgnoreCase(company)) {
				JOptionPane.showMessageDialog(null,p1.proName+"   "+p1.company);
			}
			p1=p1.next;
		}
	}
}
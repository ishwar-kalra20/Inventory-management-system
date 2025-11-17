package view;

	import java.sql.SQLException;
	import java.util.Scanner;
	import controller.controller;
	import model.Gsc;
	public class Myview {
		public Myview() throws ClassNotFoundException, SQLException{
			System.out.println("=== Welcome to Inventory Management System ===");
			Scanner sc=new Scanner(System.in);
			int qty=0,rate=0,a1=0;
			String name;
			Gsc stud=null;
			boolean running=true;
			do{
				System.out.println("1. Add  ");
				System.out.println("2. Search ");
				System.out.println("3. Update");
				System.out.println("4. Delete");
				System.out.println("5. purchase");
				System.out.println("6. History");
				System.out.println("7. Show");
				System.out.println("0 EXIT ");
				
				System.out.print("Enter your choice :");
				int ch;
				try{
					ch = Integer.parseInt(sc.nextLine());
					
					switch(ch)
					
					{
					case 1:
						System.out.println("Name : ");
						name=sc.nextLine();
						System.out.println("Qty : ");
						qty=Integer.parseInt(sc.nextLine());			
						System.out.println("Rate : ");
						rate=Integer.parseInt(sc.nextLine());
						stud =new Gsc(name,qty,rate);
						a1=controller.add(stud);
						if(a1 > 0){
							System.out.println("Record inserted!");
						}
						break;
					case 2:
						System.out.print("Enter Name to search: ");
	                    name = sc.nextLine();
	                    controller.search(name);
						break;
					case 3:
	                	 System.out.print("Enter new Product Name: ");
	                     name = sc.nextLine();
	                	 System.out.print("Enter qty to update: ");
	                     qty = Integer.parseInt(sc.nextLine());                     
	                     System.out.print("Enter new rate: ");
	                     rate = Integer.parseInt(sc.nextLine());
	                     stud = new Gsc(name,qty,rate);
	                     a1 = controller.update(stud);
	                     if (a1 > 0) {
	                         System.out.println("Record updated successfully!");
	                     } else {
	                         System.out.println(" Record not found!");
	                     }
	                	break;
	                case 4:
						System.out.println("Enter Product Name to delete: ");
						name=sc.nextLine();
						stud =new Gsc();
						stud.setName(name);
						a1=controller.delete(stud);
						if(a1 > 0){
							System.out.println("Record delete!");
						}
						else{
							System.out.println("No Record deleted");
						}
						break;
	                case 5:
	                	System.out.print("Enter Product Name to purchase: ");
	                	name = sc.nextLine();
	                	System.out.print("Enter quantity to purchase: ");
	                	qty = Integer.parseInt(sc.nextLine());
	                	controller.purchase(name, qty);
	                	break;
	                case 6:
	                	controller.history();
	                	break;
	                case 7:
	                	controller.show();
	                	break;
	                case 0 :
	                	System.out.println("=== Thankyou for using system ===");
	                	running =false;
	                	break;
	                	default:
	                		 System.out.println("WRONG INPUT");
	             	        break;
					}
	            } catch (ArithmeticException | NumberFormatException e) {
	                System.out.println("Wrong data " + e);
	            }
	        } while (running);
	        sc.close();
	    }
	}



package controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Gsc;

public class controller {

	public static Connection getConnection() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Inventory","root","Ishwar@12");
		return con;
	}
		public static int add(Gsc s)throws ClassNotFoundException, SQLException
		{
			Connection con=getConnection();
			PreparedStatement ps=con.prepareStatement("insert into product values(?,?,?)");
			ps.setString(1,s.getName());
			ps.setInt(2, s.getQty());
			ps.setInt(3, s.getRate());
			int a=ps.executeUpdate();
		       con.close();
		       return a;
		}
		public static void search(String name) throws ClassNotFoundException, SQLException{
			Connection con=getConnection();
			PreparedStatement ps=con.prepareStatement("SELECT * FROM product WHERE name = ?");
			ps.setString(1, name);
			ResultSet rs=ps.executeQuery();
			if (rs.next()) {
	            System.out.println("\nProduct Found:");
	            
	            System.out.println("Name: " + rs.getString(1));
	            System.out.println("Quantity: " + rs.getInt(2));
	            System.out.println("Rate: " + rs.getInt(3));
	        } else {
	            System.out.println("\nProduct not found with name: " + name);
	        }

	        con.close();	
			
		}
		public static int update(Gsc s)throws ClassNotFoundException, SQLException{
			Connection con=getConnection();
			PreparedStatement ps=con.prepareStatement("update product set qty=?, rate=? where name=?");
			ps.setInt(1, s.getQty());
			ps.setInt(2, s.getRate());
			ps.setString(3, s.getName());
			int a=ps.executeUpdate();
		       con.close();
		       return a;
		}
		public static int delete(Gsc s)throws ClassNotFoundException, SQLException{
			Connection con=getConnection();
			PreparedStatement ps=con.prepareStatement("delete from product where name=?");
			ps.setString(1,s.getName());
			int a=ps.executeUpdate();
		       con.close();
		       return a;
		}
		public static void show() throws ClassNotFoundException, SQLException{
			Connection con=getConnection();
			PreparedStatement ps=con.prepareStatement("SELECT * FROM product");
			ResultSet rs=ps.executeQuery();
			 System.out.println("\n--- All Products ---");
			while (rs.next()) {           
	            System.out.println("Name: " + rs.getString(1));
	            System.out.println("Quantity: " + rs.getInt(2));
	            System.out.println("Rate: " + rs.getInt(3));
	            System.out.println("----------------------");
	        }
			con.close();	
		}
		public static void purchase(String name, int qty) throws ClassNotFoundException, SQLException {
		    Connection con = getConnection();
		    PreparedStatement ps = con.prepareStatement("SELECT qty, rate FROM product WHERE name=?");
		    ps.setString(1, name);
		    ResultSet rs = ps.executeQuery();

		    if (rs.next()) {
		        int available = rs.getInt("qty");
		        int rate = rs.getInt("rate");

		        if (qty > available) {
		            System.out.println(" Not enough stock! Only " + available + " available.");
		        } else {
		            int total = qty * rate;

		            
		            PreparedStatement ps2 = con.prepareStatement("UPDATE product SET qty=? WHERE name=?");
		            ps2.setInt(1, available - qty);
		            ps2.setString(2, name);
		            ps2.executeUpdate();

		            // save purchase history
		            PreparedStatement ps3 = con.prepareStatement("INSERT INTO history (pname, qty, total, date) VALUES (?,?,?,NOW())");
		            ps3.setString(1,name);
		            ps3.setInt(2, qty);
		            ps3.setInt(3, total);
		            ps3.executeUpdate();
		            System.out.println(" Successfully purchased! Total = " + total);
		        }
		    } else {
		        System.out.println(" Product not found!");
		    }
		    ps.close();
		    rs.close();
		    con.close();
		}
 
		public static void history() throws ClassNotFoundException, SQLException {
		    Connection con = getConnection();
		    PreparedStatement ps = con.prepareStatement("SELECT * FROM history");
		    ResultSet rs = ps.executeQuery();

		    System.out.println("\n--- Purchase History ---");
		    while (rs.next()) {
		        System.out.println("Product: " + rs.getString("pname"));
		        System.out.println("Qty: " + rs.getInt("qty"));
		        System.out.println("Total: " + rs.getInt("total"));
		        System.out.println("Date: " + rs.getTimestamp("date"));
		        System.out.println("------------------------");
		    }
		    con.close();
		}

	}

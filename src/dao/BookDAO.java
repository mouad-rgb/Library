package dao;

import model.Book;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import util.DBConnection;

public class BookDAO {

	//CRUD
	//create
	public void createBook(Book b) {
	    String req = "insert into livre (title, autor, yearPub) values (?, ?, ?)";

	    try {
	        PreparedStatement ps = DBConnection.getConnection().prepareStatement(req);
	        ps.setString(1, b.getTitle());
	        ps.setString(2, b.getAutor());
	        ps.setInt(3, b.getYearPub());
	        ps.executeUpdate();
	        System.out.println("livre ajouté");
	    } catch (Exception e) {
	        System.out.println("impossible d'ajouter le livre");
	    }
	}
	
	//read
	public ArrayList<Book> readBooks(){
		String req = "select * from livre";
		ArrayList<Book> list = new ArrayList<Book>();
		
		try {
			Statement st = DBConnection.getConnection().createStatement();
			ResultSet res = st.executeQuery(req);
			while(res.next()) {
				int id = res.getInt(1);
				int yearPub = res.getInt(4);
				String title = res.getString(2);
				String autor = res.getString(3);
				list.add(new Book(id,title,autor,yearPub));
			}
			
		}catch (Exception e) {
			System.out.println("impossible de recuperer les livres");	
		}
		
		return list;
	}
	
	
	//update
	public void updateBook(Book b) {
	    String req = "update livre set title = ?, autor = ?, yearPub = ? where id = ?";

	    try {
	        PreparedStatement ps = DBConnection.getConnection().prepareStatement(req);
	        ps.setString(1, b.getTitle());
	        ps.setString(2, b.getAutor());
	        ps.setInt(3, b.getYearPub());
	        ps.setInt(4, b.getId());
	        ps.executeUpdate();
	        System.out.println("livre modifié");
	    } catch (Exception e) {
	        System.out.println("impossible de modifier le livre");
	        e.printStackTrace();
	    }
	}
	
	//delete
	public void deleteBook(int id) {
	    String req = "delete from livre where id = ?";

	    try {
	        PreparedStatement ps = DBConnection.getConnection().prepareStatement(req);
	        ps.setInt(1, id);
	        ps.executeUpdate();
	        System.out.println("livre supprimé");
	    } catch (Exception e) {
	        System.out.println("impossible de supprimer le livre");
	        e.printStackTrace();
	    }
	}
}  

package view;

import java.awt.BorderLayout;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import model.Book;

public class ShowView extends JFrame {

	JTable table;
	DefaultTableModel tableModel;
	JButton deleteButton, updateButton; 
	JPanel panel;

	public ShowView() {
		this.setTitle("List of books");
		this.setSize(600, 350);
		this.setLocation(100, 100);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);

		deleteButton = new JButton("Delete");
		updateButton = new JButton("Update");
		
		panel = new JPanel();
		panel.add(updateButton);
		panel.add(deleteButton);
		
		this.add(new JScrollPane(table), BorderLayout.CENTER);
		this.add(panel, BorderLayout.SOUTH);
		
		String[] columns = { "Id", "Title", "Autor", "Year of publication" };
		tableModel = new DefaultTableModel(columns, 0);   

		table = new JTable(tableModel);
		table.setRowHeight(25);
		
		
     

		this.add(new JScrollPane(table));
		this.setVisible(true);
	}

	public void showBooks(ArrayList<Book> books) {
		tableModel.setRowCount(0);   
		for (Book b : books) {
			tableModel.addRow(new Object[] { b.getId(), b.getTitle(), b.getAutor(), b.getYearPub() });
		}
		
		deleteButton.setEnabled(!books.isEmpty());
		updateButton.setEnabled(!books.isEmpty());
	}

	public JTable getTable() {
		return table;
	}

	public JButton getDeleteButton() {
		return deleteButton;
	}

	public JButton getUpdateButton() {
		return updateButton;
	}
	
	

	
}
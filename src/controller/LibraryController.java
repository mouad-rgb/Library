package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.Book;

import javax.swing.JOptionPane;

import dao.BookDAO;
import view.AddView;
import view.ShowView;

public class LibraryController {

	private AddView addView;
	private ShowView showView;
	private BookDAO dao;

	public LibraryController() {
		addView = new AddView();
		showView = new ShowView();
		dao = new BookDAO();
		addView.getAddButton().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String title = addView.getTitleField().getText().trim();
				String autor = addView.getAutorField().getText().trim();
				String yearPub = addView.getYearPubField().getText().trim();
				
				if(title.isEmpty()||autor.isEmpty()||yearPub.isEmpty()) {
					JOptionPane.showMessageDialog(addView, "Fill all the Fields");
					return;
				}
				int yearPubInt;
				try {
				    yearPubInt = Integer.parseInt(yearPub);
				} catch (NumberFormatException ex) {
				    JOptionPane.showMessageDialog(addView, "The year must be a number");
				    return;   
				}
				 Book book = new Book(title,autor,yearPubInt);
				
				 dao.createBook(book);
				showView.showBooks(dao.readBooks());

				addView.getTitleField().setText("");
				addView.getAutorField().setText("");
				addView.getYearPubField().setText("");
			}
		});
		showView.showBooks(dao.readBooks());

		showView.getDeleteButton().addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        int row = showView.getTable().getSelectedRow();   
		        if (row == -1) {
		            JOptionPane.showMessageDialog(showView, "Select a book first");
		            return;
		        }
		        
		        int id = (int) showView.getTable().getValueAt(row, 0);
		        dao.deleteBook(id);
		        int answer = JOptionPane.showConfirmDialog(showView, "Delete this book?",
		                "Confirm", JOptionPane.YES_NO_OPTION);
		        if (answer != JOptionPane.YES_OPTION) {
		            return;
		        }
				showView.showBooks(dao.readBooks());

		    }
		});
		
		showView.getUpdateButton().addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	if (showView.getTable().isEditing())
		    			showView.getTable().getCellEditor().stopCellEditing();
		    	int row = showView.getTable().getSelectedRow();   
		        if (row == -1) {
		            JOptionPane.showMessageDialog(showView, "Select a book first");
		            return;
		        }
		        int id = Integer.parseInt(showView.getTable().getValueAt(row, 0).toString());
		        String title = showView.getTable().getValueAt(row, 1).toString();
		        String autor = showView.getTable().getValueAt(row, 2).toString();
		        int yearPub = Integer.parseInt(showView.getTable().getValueAt(row, 0).toString());
		        Book book = new Book(id, title, autor, yearPub);
		        dao.updateBook(book);
				showView.showBooks(dao.readBooks());

		    }
		});
	}

	
}
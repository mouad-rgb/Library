	package view;
	
	import java.awt.BorderLayout;
	import java.awt.FlowLayout;
	import java.awt.GridLayout;
	import java.awt.Insets;
	import javax.swing.BorderFactory;
	import javax.swing.JButton;
	import javax.swing.JFrame;
	import javax.swing.JLabel;
	import javax.swing.JPanel;
	import javax.swing.JTextField;
	
	public class AddView extends JFrame {
	
		JLabel titleLabel,autorLabel,yearPubLabel;
		JTextField titleField ,autorField ,yearPubField ;
		JButton addButton;
		JPanel mainPannel, pc, ps;
		
		public AddView() {
			this.setTitle("Add a book");
			this.setSize(450, 300);
			this.setResizable(false);
			this.setLocationRelativeTo(null);
			this.setDefaultCloseOperation(EXIT_ON_CLOSE);
			
			titleLabel = new JLabel("Title");
			autorLabel = new JLabel("Autor");
			yearPubLabel = new JLabel("Year of publication");
			
			
			titleField = new JTextField();
			autorField = new JTextField();
			yearPubField = new JTextField();
			titleField.setMargin(new Insets(5, 8, 5, 8));
			autorField.setMargin(new Insets(5, 8, 5, 8));
			yearPubField.setMargin(new Insets(5, 8, 5, 8));
			
			addButton = new JButton("Add");
			addButton.setMargin(new Insets(8, 25, 8, 25));
			
			pc = new JPanel(new GridLayout(3, 2, 10, 20));
			pc.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
			pc.add(titleLabel);
			pc.add(titleField);
			pc.add(autorLabel);
			pc.add(autorField);
			pc.add(yearPubLabel);
			pc.add(yearPubField);
			
			ps = new JPanel(new FlowLayout(1,10,10));
			ps.add(addButton);
			
			mainPannel = new JPanel(new BorderLayout());
			mainPannel.add("South",ps);
			mainPannel.add("Center",pc);
			
			this.setContentPane(mainPannel);		
			this.setVisible(true);
		}

		public JButton getAddButton() {
			return addButton;
		}

		public JTextField getTitleField() {
			return titleField;
		}

		public JTextField getAutorField() {
			return autorField;
		}

		public JTextField getYearPubField() {
			return yearPubField;
		}

		public void setTitleField(JTextField titleField) {
			this.titleField = titleField;
		}

		public void setAutorField(JTextField autorField) {
			this.autorField = autorField;
		}

		public void setYearPubField(JTextField yearPubField) {
			this.yearPubField = yearPubField;
		}
		
		
		
		
		
		
		
	}

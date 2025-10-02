package ContactManagmentSystem;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class OpenContact {
	public OpenContact(Contact c ,String open,Database database,ContactsList contacts) throws SQLException {
	JFrame frame = new JFrame("Contacts Managment System");
	frame.setLayout(new BorderLayout());
	frame.setSize(600,400);
	frame.setLocationRelativeTo(null);
	frame.getContentPane().setBackground(Color.white);
	
	
	JPanel table = new JPanel(new GridLayout(6,2,15,15));
	table.setBackground(Color.white);
	table.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
	
	table.add(GUI.label("ID"));
	JLabel id = GUI.label(String.valueOf(c.getId()));
	table.add(id);
	
	table.add(GUI.label("First Name"));
	JTextField firstName = GUI.textField(c.getFirstName());
	table.add(firstName);
	
	table.add(GUI.label("Last Name"));
	JTextField lastName = GUI.textField(c.getlastName());
	table.add(lastName);
	
	table.add(GUI.label("Phone Number"));
	JTextField PhoneNumber = GUI.textField(c.getPhoneNumber());
	table.add(PhoneNumber);
	
	table.add(GUI.label("Email"));
	JTextField Email = GUI.textField(c.getEmail());
	table.add(Email);
	
	JButton cancel = GUI.button("Cancel",new Color(208,11,3 ));
	cancel.addActionListener(new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {
			
			
		}
		
	});
	table.add(cancel);
	JButton save = GUI.button("save", new Color(88,179,88));
	table.add(save);
	frame.add(table,BorderLayout.CENTER);
	
	if(open.equals("new")) {
		id.setText(String.valueOf(database.getNextId()));
		
		save.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				c.setID(Integer.parseInt(id.getText().toString()));
				c.setFirstName(firstName.getText().toString());
				c.setLastName(lastName.getText().toString());
				c.setPhoneNumber(PhoneNumber.getText().toString());
				c.setEmail(Email.getText().toString());
				try {
					database.insertContact(c);
					frame.dispose();
					contacts.refresh(database.getContact());
				} catch (SQLException e1) {
					JOptionPane.showMessageDialog(null,e1.toString());
					
					e1.printStackTrace();
				}
				
				
				
				
				
			}
			
		});
	}
	else if(open.equals("edit")) {
		save.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				c.setID(Integer.parseInt(id.getText().toString()));
				c.setFirstName(firstName.getText().toString());
				c.setLastName(lastName.getText().toString());
				c.setPhoneNumber(PhoneNumber.getText().toString());
				c.setEmail(Email.getText().toString());
				try {
					database.updateContact(c);
					frame.dispose();
					contacts.refresh(database.getContact());
				} catch (SQLException e1) {
					JOptionPane.showMessageDialog(null,e1.toString());
					
					e1.printStackTrace();
				}
				
				
				
				
				
			}
			
		});
		
	} else if(open.equals("view")) {
		save.setVisible(false);
		cancel.setVisible(false);
	}
	frame.setVisible(true);
	
	
	
	
	
	}

	public static void main(String[] args) {
		

	}

}

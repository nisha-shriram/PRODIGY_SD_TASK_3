package ContactManagmentSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class ContactManager extends JFrame {
	
	
	

		 private JTextField idField, firstNameField, lastNameField, phoneField, emailField;
	    private JTextArea displayArea;
	    private Connection con;

	    public ContactManager() {
	        // ---------- GUI ----------
	        setTitle("Contact Management System");
	        setSize(600, 500);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLayout(new BorderLayout());

	        // Top Panel (Form Inputs)
	        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
	        inputPanel.setBorder(BorderFactory.createTitledBorder("Contact Details"));
	        inputPanel.setBackground(Color.white);
	        

	        inputPanel.add(new JLabel("ID:"));
	        idField = new JTextField();
	        inputPanel.add(idField);

	        inputPanel.add(new JLabel("First Name:"));
	        firstNameField = new JTextField();
	        inputPanel.add(firstNameField);

	        inputPanel.add(new JLabel("Last Name:"));
	        lastNameField = new JTextField();
	        inputPanel.add(lastNameField);

	        inputPanel.add(new JLabel("Phone:"));
	        phoneField = new JTextField();
	        inputPanel.add(phoneField);

	        inputPanel.add(new JLabel("Email:"));
	        emailField = new JTextField();
	        inputPanel.add(emailField);

	        // Button Panel
	        JPanel buttonPanel = new JPanel(new FlowLayout());
	        JButton insertBtn = new JButton("Insert");
	        JButton updateBtn = new JButton("Update");
	        JButton deleteBtn = new JButton("Delete");
	        JButton fetchBtn = new JButton("Fetch All");
	        
	       insertBtn.setBackground((Color.lightGray));
	       deleteBtn.setBackground((Color.lightGray));
	       updateBtn.setBackground((Color.lightGray));
	       fetchBtn.setBackground((Color.lightGray));
	       
            
	        buttonPanel.add(insertBtn);
	        buttonPanel.add(updateBtn);
	        buttonPanel.add(deleteBtn);
	        buttonPanel.add(fetchBtn);
            buttonPanel.setBackground(Color.pink);
            
	        // Display Area
	        displayArea = new JTextArea();
	        displayArea.setEditable(false);
	        JScrollPane scrollPane = new JScrollPane(displayArea);

	        // Add panels to frame
	        add(inputPanel, BorderLayout.NORTH);
	        add(buttonPanel, BorderLayout.CENTER);
	        add(scrollPane, BorderLayout.SOUTH);

	        // ---------- Database Connection ----------
	        try {
	            Class.forName("oracle.jdbc.driver.OracleDriver");
	            con = DriverManager.getConnection(
	                    "jdbc:oracle:thin:@localhost:1521:xe", // Change XE if needed
	                    "system",  // Oracle username
	                    "Root" // Oracle password
	            );
	            displayArea.setText("✅ Connected to Oracle Database\n");
	        } catch (Exception e) {
	            displayArea.setText("❌ DB Connection Failed: " + e.getMessage());
	        }

	        // ---------- Button Actions ----------
	        insertBtn.addActionListener(e -> insertContact());
	        updateBtn.addActionListener(e -> updateContact());
	        deleteBtn.addActionListener(e -> deleteContact());
	        fetchBtn.addActionListener(e -> fetchContacts());
	    }

	    // Insert Contact
	    private void insertContact() {
	        String sql = "INSERT INTO Contacts (ID, FIRST_NAME, LAST_NAME, PHONE_NO, EMAIL) VALUES (?, ?, ?, ?, ?)";
	        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
	            pstmt.setInt(1, Integer.parseInt(idField.getText()));
	            pstmt.setString(2, firstNameField.getText());
	            pstmt.setString(3, lastNameField.getText());
	            pstmt.setString(4, phoneField.getText());
	            pstmt.setString(5, emailField.getText());
	            pstmt.executeUpdate();
	            displayArea.append("✅ Contact Inserted\n");
	        } catch (Exception ex) {
	            displayArea.append("❌ Insert Error: " + ex.getMessage() + "\n");
	        }
	    }

	    // Update Contact
	    private void updateContact() {
	        String sql = "UPDATE Contacts SET PHONE_NO = ?, EMAIL = ? WHERE ID = ?";
	        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
	            pstmt.setString(1, phoneField.getText());
	            pstmt.setString(2, emailField.getText());
	            pstmt.setInt(3, Integer.parseInt(idField.getText()));
	            pstmt.executeUpdate();
	            displayArea.append("✅ Contact Updated\n");
	        } catch (Exception ex) {
	            displayArea.append("❌ Update Error: " + ex.getMessage() + "\n");
	        }
	    }

	    // Delete Contact
	    private void deleteContact() {
	        String sql = "DELETE FROM Contacts WHERE ID = ?";
	        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
	            pstmt.setInt(1, Integer.parseInt(idField.getText()));
	            pstmt.executeUpdate();
	            displayArea.append("✅ Contact Deleted\n");
	        } catch (Exception ex) {
	            displayArea.append("❌ Delete Error: " + ex.getMessage() + "\n");
	        }
	    }

	    // Fetch All Contacts
	    private void fetchContacts() {
	        String sql = "SELECT * FROM Contacts";
	        try (Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
	            displayArea.append("\n📋 Contact List:\n");
	            while (rs.next()) {
	                int id = rs.getInt("ID");
	                String fn = rs.getString("FIRST_NAME");
	                String ln = rs.getString("LAST_NAME");
	                String ph = rs.getString("PHONE_NO");
	                String em = rs.getString("EMAIL");
	                displayArea.append(id + " | " + fn + " " + ln + " | " + ph + " | " + em + "\n");
	            }
	        } catch (Exception ex) {
	            displayArea.append("❌ Fetch Error: " + ex.getMessage() + "\n");
	        }
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> new ContactManager().setVisible(true));
	    }
	}



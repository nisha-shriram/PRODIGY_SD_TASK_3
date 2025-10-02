package ContactManagmentSystem;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Database {

	java.sql.Statement statement;
	Connection connection;
	
	
	Database(){
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE" ,"system","Root");
		     statement =connection.createStatement();
		
		System.out.println("Connection to DB :"+connection);
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void close() {
		try {
			if(statement !=null)statement.close();
			if (connection != null)connection.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public ArrayList<Contact> getContact()throws SQLException{
	ArrayList<Contact>contacts = new ArrayList<>();
	//String Select = "SELECT * FROM contacts ;";
	//ResultSet rs = statement.executeQuery(Select);
	String Select = "SELECT * FROM contacts";
	ResultSet rs = statement.executeQuery(Select);

	
	while (rs.next()) {
		Contact c = new Contact();
		c.setID(rs.getInt("ID"));
		c.setFirstName(rs.getString("FIRST_NAME"));
		c.setLastName(rs.getString("LAST_NAME"));
		c.setPhoneNumber(rs.getString("PHONE_NO"));
		c.setEmail(rs.getString("EMAIL"));
		
		contacts.add(c);
		
		
	}
	return contacts;
	}
	//insert
	
	//*public void insertContact(Contact c) throws SQLException {
		//String insert = "INSERT INTO 'contacts'('ID','First name', 'Last Name'," + "'Phone Number', 'Email') VALUES ('"+c.getId() +"','"+c.getFirstName()+"','"+c.getPhoneNumber()+"','"+c.getEmail()+"')";
	//	statement.execute(insert);
		//*String insert = "INSERT INTO contacts(ID, FIRST_NAME, LAST_NAME, PHONE_NO, EMAIL) " +
              //*  "VALUES ("+c.getId()+", '"+c.getFirstName()+"', '"+c.getlastName()+"', '"+c.getPhoneNumber()+"', '"+c.getEmail()+"')";
//*statement.execute(insert);

		
	//*}
	
	
	//new try
	
	public void insertContact(Contact c) throws SQLException {
        String sql = "INSERT INTO contacts (ID, FIRST_NAME, LAST_NAME, PHONE_NO, EMAIL) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, c.getId());
        ps.setString(2, c.getFirstName());
        ps.setString(3, c.getlastName());

        // ✅ If PHONE_NO column is NUMBER in DB, parse to Long/Int
        try {
            ps.setLong(4, Long.parseLong(c.getPhoneNumber()));
        } catch (NumberFormatException e) {
            ps.setNull(4, java.sql.Types.NUMERIC); // handles non-numeric gracefully
        }

        ps.setString(5, c.getEmail());
        ps.executeUpdate();
        ps.close();
    }

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//update
	 public void updateContact(Contact c) throws SQLException {
		// String update = "UPDATE 'contacts' SET 'First Name'='"+c.getFirstName()+" 'Last Name'"+c.getlastName()+"','Phone Number'='"+c.getPhoneNumber()+"','Email'='"+c.getEmail()+"'WHERE 'ID'="+c.getId()+" ;";  
		// statement.execute(update);
		 String update = "UPDATE contacts SET FIRST_NAME='"+c.getFirstName()+"', LAST_NAME='"+c.getlastName()+"', PHONE_NO='"+c.getPhoneNumber()+"', EMAIL='"+c.getEmail()+"' " +
	                "WHERE ID="+c.getId();
	statement.execute(update);

		  }
	 //delete
	 
	 public void deleteContact(Contact c) throws SQLException {
		// String delete = "DELETE FROM 'contacts' WHERE 'ID' = "+c.getId()+";";
		// statement.execute(delete);
		 String delete = "DELETE FROM contacts WHERE ID="+c.getId();
		 statement.execute(delete);

	 }
	 
	 // get next id
	 public int getNextId() throws SQLException {
		 int id = 0;
		 ArrayList<Contact> contacts = getContact();
		 if(contacts.size()!=0) {
			 Contact last = contacts.get(contacts.size()-1);
			 id = last.getId()+1;
		 }
		return id;
	 }
	
	
	public static void main(String[] args) {
		

	}

	public PreparedStatement prepareStatement(String query) {
		// TODO Auto-generated method stub
		return null;
	}

}

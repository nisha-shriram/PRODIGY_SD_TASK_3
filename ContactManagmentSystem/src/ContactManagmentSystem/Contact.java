package ContactManagmentSystem;

public class Contact {
	private int ID;
	private String FIRST_NAME;
	private String LAST_NAME;
	private String PHONE_NO;
    private String EMAIL;
    
    public Contact() {}
    	
    
    public int getId() {return ID;}
    public String getFirstName() {return FIRST_NAME;}
    public String getlastName() {return LAST_NAME;}
    public String getPhoneNumber() {return PHONE_NO;}

    public String getEmail() {return EMAIL;}
    

    public void setID(int ID) {this.ID=ID;}
    public void setFirstName(String firstName) {this.FIRST_NAME=firstName;}
    public void setLastName(String lastName) {this.LAST_NAME=lastName;}
    public void setPhoneNumber(String phoneNumber) {this.PHONE_NO=phoneNumber;}
    public void setEmail(String email) {this.EMAIL=email;}
    
    


	

	public static void main(String[] args) {
		

	}

}

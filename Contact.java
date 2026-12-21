package ContactService;

public class Contact {

	private final String contactID;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	//Maker (constructor)
	public Contact(String contactID, String firstName, String lastName, String phone, String address) {
	
		if(contactID == null || contactID.length() > 10) {
			throw new IllegalArgumentException("ContactID length limit exceeded.");
		}
		
		this.contactID = contactID;
		
		setFirstName(firstName);
		setLastName(lastName);
		setPhone(phone);
		setAddress(address);
	}
	
	//Getter
	public String getContactID() {
        return contactID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }
	
	//Setter
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("firstName length limit exceeded or is null.");
        }
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("lastName length limit exceeded or is null.");
        }
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("[0-9]{10}") || !(phone.length() == 10)) {
            throw new IllegalArgumentException("phone input invalid.");
        }
        this.phone = phone;
    }

    public void setAddress(String address) {
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("address length limit exceeded or is null.");
        }
        this.address = address;
    }
}

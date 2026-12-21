
package ContactService;

import java.util.HashMap;
import java.util.Map;

public class ContactService {

    private final Map<String, Contact> contactsList = new HashMap<>();

    //Getter

    public Contact getContact(String contactID) {
    	Contact contactToGet = contactsList.get(contactID);
    	
    	if(contactToGet == null) {
    		throw new IllegalArgumentException("ContactID returned null");
    	}
    	
        return contactToGet;
    }

    //Setter
    
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        if (contactsList.containsKey(contact.getContactID())) {
            throw new IllegalArgumentException("Duplicate contact ID");
        }

        contactsList.put(contact.getContactID(), contact);
    }

    public void deleteContact(String contactID){
        if (contactsList.remove(contactID) == null) {
            throw new IllegalArgumentException("Contact not found.");
        }
    }

    public void newFirstName(String contactID, String firstName) {
        getContact(contactID).setFirstName(firstName);
    }

    public void newLastName(String contactID, String lastName) {
        getContact(contactID).setLastName(lastName);
    }

    public void newPhone(String contactID, String phone) {
        getContact(contactID).setPhone(phone);
    }

    public void newAddress(String contactID, String address) {
        getContact(contactID).setAddress(address);
    }
}

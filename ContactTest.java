package ContactService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactTest {

	@Test
	void testGoodContact() {
		//tests to confirm object accepts and returns required input fields
		
		Contact contact = new Contact("962","John","Hans", "1234567890", "123 Tree Street");
		
        assertEquals("962", contact.getContactID());
        assertEquals("John", contact.getFirstName());
        assertEquals("Hans", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Tree Street", contact.getAddress());
	}
	
    @Test 
    public void testBadID() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "John", "Hans", "1234567890", "123 Tree Street"));
        
        assertThrows(IllegalArgumentException.class, () ->
        	new Contact("1234567890123", "John", "Hans", "1234567890", "123 Tree Street"));
    }
    
    @Test
    public void testBadFirstName() {
    	assertThrows(IllegalArgumentException.class, () ->
        	new Contact("962", null, "Hans", "1234567890", "123 Tree Street"));
    	
    	assertThrows(IllegalArgumentException.class, () ->
    	new Contact("962", "JohnJohnJohn", "Hans", "1234567890", "123 Tree Street"));
    }
    
    @Test
    public void testBadLastName() {
    	assertThrows(IllegalArgumentException.class, () ->
        	new Contact("962", "John", null, "1234567890", "123 Tree Street"));
    	
    	assertThrows(IllegalArgumentException.class, () ->
    	new Contact("962", "John", "HansHansHans", "1234567890", "123 Tree Street"));
    }
    
    @Test 
    public void testBadPhone() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("962", "John", "Hans", null, "123 Tree Street"));
        
        assertThrows(IllegalArgumentException.class, () ->
        	new Contact("962", "John", "Hans", "1", "123 Tree Street"));
        
        assertThrows(IllegalArgumentException.class, () ->
        	new Contact("962", "John", "Hans", "12345678901", "123 Tree Street"));
    
        assertThrows(IllegalArgumentException.class, () ->
    		new Contact("962", "John", "Hans", "four", "123 Tree Street"));
    }
    
    @Test 
    public void testBadAddress() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("962", "John", "Hans", "1234567890", null));
        
        assertThrows(IllegalArgumentException.class, () ->
        	new Contact("962", "John", "Hans", "1234567890", "This address is greater than thirty characters"));
    }
    
    @Test 
    public void testExactMaxLength() {
        Contact contact = new Contact("1234567890", "1234567890", "1234567890", "1234567890", "123456789012345678901234567890");
        
        assertEquals(10, contact.getContactID().length());
        assertEquals(10, contact.getFirstName().length());
        assertEquals(10, contact.getLastName().length());
        assertEquals(30, contact.getAddress().length());
    }
}

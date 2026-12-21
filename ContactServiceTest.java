
package ContactService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

    @Test
    void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("962", "John", "Hans",
                                      "1234567890", "123 Tree Street");

        service.addContact(contact);
        assertSame(contact, service.getContact("962"));
    }

    @Test
    void testAddMultipleContacts() {
        ContactService service = new ContactService();
        Contact first = new Contact("962", "John", "Hans",
                                    "1234567890", "123 Tree Street");
        Contact second = new Contact("963", "Jane", "Smith",
                                     "0987654321", "456 Oak Street");

        service.addContact(first);
        service.addContact(second);

        assertSame(first, service.getContact("962"));
        assertSame(second, service.getContact("963"));
    }

    @Test
    void testIDUniqueness() {
        ContactService service = new ContactService();
        Contact first = new Contact("962", "John", "Hans",
                                    "1234567890", "123 Tree Street");
        Contact duplicate = new Contact("962", "Jane", "Smith",
                                        "0987654321", "456 Oak Street");

        service.addContact(first);
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));

        // The original contact should still be stored
        assertSame(first, service.getContact("962"));
    }

    @Test
    void testAddNullContact() {
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("962", "John", "Hans",
                                      "1234567890", "123 Tree Street");

        service.addContact(contact);
        service.deleteContact("962");

        assertThrows(IllegalArgumentException.class, () ->
    service.getContact("962"));
    }

    @Test
    void testDeleteMissingContact() {
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("999"));
    }

    @Test
    void testReuseDeletedID() {
        ContactService service = new ContactService();
        Contact first = new Contact("962", "John", "Hans",
                                    "1234567890", "123 Tree Street");
        Contact replacement = new Contact("962", "Jane", "Smith",
                                          "0987654321", "456 Oak Street");

        service.addContact(first);
        service.deleteContact("962");
        service.addContact(replacement);

        assertSame(replacement, service.getContact("962"));
    }

    @Test
    void testUpdateFirstName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("962", "John", "Hans",
                                      "1234567890", "123 Tree Street");
        service.addContact(contact);

        service.newFirstName("962", "Jane");
        assertEquals("Jane", service.getContact("962").getFirstName());
    }

    @Test
    void testUpdateLastName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("962", "John", "Hans",
                                      "1234567890", "123 Tree Street");
        service.addContact(contact);

        service.newLastName("962", "Smith");
        assertEquals("Smith", service.getContact("962").getLastName());
    }

    @Test
    void testUpdatePhone() {
        ContactService service = new ContactService();
        Contact contact = new Contact("962", "John", "Hans",
                                      "1234567890", "123 Tree Street");
        service.addContact(contact);

        service.newPhone("962", "0987654321");
        assertEquals("0987654321", service.getContact("962").getPhone());
    }

    @Test
    void testUpdateAddress() {
        ContactService service = new ContactService();
        Contact contact = new Contact("962", "John", "Hans",
                                      "1234567890", "123 Tree Street");
        service.addContact(contact);

        service.newAddress("962", "456 Oak Street");
        assertEquals("456 Oak Street", service.getContact("962").getAddress());
    }

    @Test
    void testUpdateCorrectContact() {
        ContactService service = new ContactService();
        Contact first = new Contact("962", "John", "Hans",
                                    "1234567890", "123 Tree Street");
        Contact second = new Contact("963", "Jane", "Smith",
                                     "0987654321", "456 Oak Street");
        service.addContact(first);
        service.addContact(second);

        service.newFirstName("962", "James");

        assertEquals("James", first.getFirstName());
        assertEquals("Jane", second.getFirstName());
    }

    @Test
    void testInvalidUpdates() {
        ContactService service = new ContactService();
        Contact contact = new Contact("962", "John", "Hans",
                                      "1234567890", "123 Tree Street");
        service.addContact(contact);

        assertThrows(IllegalArgumentException.class, () -> service.newFirstName("962", "JohnJohnJohn"));
        assertThrows(IllegalArgumentException.class, () -> service.newLastName("962", null));
        assertThrows(IllegalArgumentException.class, () -> service.newPhone("962", "12345abcde"));
        assertThrows(IllegalArgumentException.class, () ->
            service.newAddress("962", "This address is greater than thirty characters"));

        assertEquals("John", contact.getFirstName());
        assertEquals("Hans", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Tree Street", contact.getAddress());
    }

    @Test
    void testUpdateMissingContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> service.newFirstName("999", "Jane"));
        assertThrows(IllegalArgumentException.class, () -> service.newLastName("999", "Smith"));
        assertThrows(IllegalArgumentException.class, () -> service.newPhone("999", "0987654321"));
        assertThrows(IllegalArgumentException.class, () -> service.newAddress("999", "456 Oak Street"));
    }
}

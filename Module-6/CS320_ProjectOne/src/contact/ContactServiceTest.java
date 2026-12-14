package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    // Create fresh objects before each test
    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact(
            "1001", "John", "Smith",
            "2525551234", "123 Main Street"
        );
    }

    // Verify a contact can be added
    @Test
    void testAddContact() {
        service.addContact(contact);

        assertSame(contact, service.getContact("1001"));
    }

    // Verify multiple unique contacts can be added
    @Test
    void testAddMultipleContacts() {
        service.addContact(contact);

        Contact second = new Contact(
            "1002", "Jane", "Doe",
            "9195555678", "456 Oak Street"
        );

        service.addContact(second);

        assertSame(contact, service.getContact("1001"));
        assertSame(second, service.getContact("1002"));
    }

    // Verify duplicate IDs are rejected
    @Test
    void testDuplicateContactId() {
        service.addContact(contact);

        Contact duplicate = new Contact(
            "1001", "Jane", "Doe",
            "9195555678", "456 Oak Street"
        );

        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(duplicate));

        assertSame(contact, service.getContact("1001"));
    }

    // Verify null contacts are rejected
    @Test
    void testAddNullContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(null));
    }

    // Verify a contact can be deleted by ID
    @Test
    void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("1001");

        assertNull(service.getContact("1001"));
    }

    // Verify deleting an unknown ID is rejected
    @Test
    void testDeleteNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.deleteContact("9999"));
    }

    // Verify first name can be updated
    @Test
    void testUpdateFirstName() {
        service.addContact(contact);
        service.updateFirstName("1001", "Jane");

        assertEquals("Jane",
            service.getContact("1001").getFirstName());
    }

    // Verify last name can be updated
    @Test
    void testUpdateLastName() {
        service.addContact(contact);
        service.updateLastName("1001", "Doe");

        assertEquals("Doe",
            service.getContact("1001").getLastName());
    }

    // Verify phone number can be updated
    @Test
    void testUpdatePhone() {
        service.addContact(contact);
        service.updatePhone("1001", "9195555678");

        assertEquals("9195555678",
            service.getContact("1001").getPhone());
    }

    // Verify address can be updated
    @Test
    void testUpdateAddress() {
        service.addContact(contact);
        service.updateAddress("1001", "789 Pine Road");

        assertEquals("789 Pine Road",
            service.getContact("1001").getAddress());
    }

    // Verify all four fields can be updated
    // without changing the contact ID
    @Test
    void testUpdateAllFields() {
        service.addContact(contact);

        service.updateFirstName("1001", "Jane");
        service.updateLastName("1001", "Doe");
        service.updatePhone("1001", "9195555678");
        service.updateAddress("1001", "789 Pine Road");

        Contact updated = service.getContact("1001");

        assertAll(
            () -> assertEquals("1001", updated.getContactId()),
            () -> assertEquals("Jane", updated.getFirstName()),
            () -> assertEquals("Doe", updated.getLastName()),
            () -> assertEquals("9195555678", updated.getPhone()),
            () -> assertEquals("789 Pine Road", updated.getAddress())
        );
    }

    // Verify invalid updates are rejected
    @Test
    void testInvalidFieldUpdates() {
        service.addContact(contact);

        assertAll(
            () -> assertThrows(IllegalArgumentException.class,
                () -> service.updateFirstName("1001", null)),
            () -> assertThrows(IllegalArgumentException.class,
                () -> service.updateLastName("1001",
                    "VeryLongLastName")),
            () -> assertThrows(IllegalArgumentException.class,
                () -> service.updatePhone("1001", "12345")),
            () -> assertThrows(IllegalArgumentException.class,
                () -> service.updateAddress("1001", null))
        );
    }

    // Verify updates to unknown IDs are rejected
    @Test
    void testUpdateNonexistentContact() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class,
                () -> service.updateFirstName("9999", "Jane")),
            () -> assertThrows(IllegalArgumentException.class,
                () -> service.updateLastName("9999", "Doe")),
            () -> assertThrows(IllegalArgumentException.class,
                () -> service.updatePhone("9999", "9195555678")),
            () -> assertThrows(IllegalArgumentException.class,
                () -> service.updateAddress("9999", "New Address"))
        );
    }

    // Verify deleting one contact preserves another
    @Test
    void testDeletePreservesOtherContacts() {
        service.addContact(contact);

        Contact second = new Contact(
            "1002", "Jane", "Doe",
            "9195555678", "456 Oak Street"
        );

        service.addContact(second);
        service.deleteContact("1001");

        assertNull(service.getContact("1001"));
        assertSame(second, service.getContact("1002"));
    }
}
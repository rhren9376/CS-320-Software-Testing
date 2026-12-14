package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactTest {

    // Verify a valid contact can be created
    @Test
    void testValidContact() {
        Contact contact = new Contact(
            "12345", "Richard", "Hren",
            "2525551234", "123 Main Street"
        );

        assertEquals("12345", contact.getContactId());
        assertEquals("Richard", contact.getFirstName());
        assertEquals("Hren", contact.getLastName());
        assertEquals("2525551234", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    // Contact ID validation
    @Test
    void testNullContactId() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "John", "Smith",
                "2525551234", "123 Main Street"));
    }

    @Test
    void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "John", "Smith",
                "2525551234", "123 Main Street"));
    }

    // First name validation
    @Test
    void testNullFirstName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", null, "Smith",
                "2525551234", "123 Main Street"));
    }

    @Test
    void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "Christopher", "Smith",
                "2525551234", "123 Main Street"));
    }

    // Last name validation
    @Test
    void testNullLastName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", null,
                "2525551234", "123 Main Street"));
    }

    @Test
    void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Longlastname",
                "2525551234", "123 Main Street"));
    }

    // Phone validation
    @Test
    void testNullPhone() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith",
                null, "123 Main Street"));
    }

    @Test
    void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith",
                "252555123", "123 Main Street"));
    }

    @Test
    void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith",
                "25255512345", "123 Main Street"));
    }

    @Test
    void testPhoneContainsLetters() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith",
                "252555ABCD", "123 Main Street"));
    }

    // Address validation
    @Test
    void testNullAddress() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith",
                "2525551234", null));
    }

    @Test
    void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("1", "John", "Smith",
                "2525551234",
                "1234567890123456789012345678901"));
    }

    // Verify valid field updates
    @Test
    void testUpdateContactFields() {
        Contact contact = new Contact(
            "1", "John", "Smith",
            "2525551234", "Old Address"
        );

        contact.setFirstName("Jane");
        contact.setLastName("Doe");
        contact.setPhone("9195555678");
        contact.setAddress("New Address");

        assertEquals("Jane", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("9195555678", contact.getPhone());
        assertEquals("New Address", contact.getAddress());
        assertEquals("1", contact.getContactId());
    }

    // Verify maximum allowed field lengths
    @Test
    void testBoundaryValues() {
        Contact contact = new Contact(
            "1234567890",
            "1234567890",
            "1234567890",
            "1234567890",
            "123456789012345678901234567890"
        );

        assertEquals(10, contact.getContactId().length());
        assertEquals(10, contact.getFirstName().length());
        assertEquals(10, contact.getLastName().length());
        assertEquals(10, contact.getPhone().length());
        assertEquals(30, contact.getAddress().length());
    }
}
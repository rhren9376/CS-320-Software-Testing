package appointment;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the AppointmentService class.
 * Verifies appointment creation, unique IDs, deletion,
 * invalid inputs, and in-memory storage.
 */
class AppointmentServiceTest {

    private AppointmentService service;
    private Date futureDate;

    // Initialize a new service and future date before each test.
    @BeforeEach
    void setUp() {
        service = new AppointmentService();

        futureDate = new Date(
                System.currentTimeMillis() + 86400000L);
    }

    // Verify that an appointment can be successfully added.
    @Test
    void testAddAppointment() {
        Appointment appointment = new Appointment(
                "1001", futureDate, "Dental appointment");

        service.addAppointment(appointment);

        assertNotNull(service.getAppointment("1001"));
        assertEquals(appointment,
                service.getAppointment("1001"));
    }

    // Verify that duplicate appointment IDs are rejected.
    @Test
    void testAddDuplicateAppointmentId() {
        Appointment first = new Appointment(
                "1001", futureDate, "Dental appointment");

        Appointment duplicate = new Appointment(
                "1001", futureDate, "Medical appointment");

        service.addAppointment(first);

        assertThrows(IllegalArgumentException.class, () ->
                service.addAppointment(duplicate));

        // Verify that the original appointment remains unchanged.
        assertEquals(first, service.getAppointment("1001"));
    }

    // Verify that null appointments cannot be added.
    @Test
    void testAddNullAppointment() {
        assertThrows(IllegalArgumentException.class, () ->
                service.addAppointment(null));
    }

    // Verify that multiple unique appointments can be stored.
    @Test
    void testAddMultipleAppointments() {
        Appointment first = new Appointment(
                "1001", futureDate, "Dental appointment");

        Appointment second = new Appointment(
                "1002", futureDate, "Medical appointment");

        service.addAppointment(first);
        service.addAppointment(second);

        assertEquals(first, service.getAppointment("1001"));
        assertEquals(second, service.getAppointment("1002"));
    }

    // Verify that an existing appointment can be deleted.
    @Test
    void testDeleteAppointment() {
        Appointment appointment = new Appointment(
                "1001", futureDate, "Dental appointment");

        service.addAppointment(appointment);

        assertNotNull(service.getAppointment("1001"));

        service.deleteAppointment("1001");

        assertNull(service.getAppointment("1001"));
    }

    // Verify that deleting a nonexistent appointment is rejected.
    @Test
    void testDeleteNonexistentAppointment() {
        assertThrows(IllegalArgumentException.class, () ->
                service.deleteAppointment("9999"));
    }

    // Verify that a null appointment ID cannot be deleted.
    @Test
    void testDeleteNullAppointmentId() {
        assertThrows(IllegalArgumentException.class, () ->
                service.deleteAppointment(null));
    }

    // Verify that deleting one appointment does not affect others.
    @Test
    void testDeleteSpecificAppointment() {
        Appointment first = new Appointment(
                "1001", futureDate, "Dental appointment");

        Appointment second = new Appointment(
                "1002", futureDate, "Medical appointment");

        service.addAppointment(first);
        service.addAppointment(second);

        service.deleteAppointment("1001");

        assertNull(service.getAppointment("1001"));
        assertEquals(second, service.getAppointment("1002"));
    }

    // Verify that a nonexistent appointment returns null.
    @Test
    void testGetNonexistentAppointment() {
        assertNull(service.getAppointment("9999"));
    }

    // Verify that an ID can be reused after deletion.
    @Test
    void testAddAppointmentAfterDeletion() {
        Appointment first = new Appointment(
                "1001", futureDate, "Dental appointment");

        service.addAppointment(first);
        service.deleteAppointment("1001");

        Appointment replacement = new Appointment(
                "1001", futureDate, "Medical appointment");

        service.addAppointment(replacement);

        assertEquals(replacement,
                service.getAppointment("1001"));
    }
}
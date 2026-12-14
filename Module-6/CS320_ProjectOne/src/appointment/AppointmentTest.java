package appointment;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Appointment class.
 * Verifies customer requirements, boundary values,
 * invalid inputs, and data protection.
 */
class AppointmentTest {

    private Date futureDate;
    private Date pastDate;

    // Generate dates relative to the current time.
    @BeforeEach
    void setUp() {
        futureDate = new Date(
                System.currentTimeMillis() + 86400000L);

        pastDate = new Date(
                System.currentTimeMillis() - 86400000L);
    }

    // Verify that a valid appointment is created.
    @Test
    void testValidAppointment() {
        Appointment appointment = new Appointment(
                "1234567890", futureDate, "Dental appointment");

        assertEquals("1234567890",
                appointment.getAppointmentId());
        assertEquals(futureDate,
                appointment.getAppointmentDate());
        assertEquals("Dental appointment",
                appointment.getDescription());
    }

    // Verify that an ID of exactly 10 characters is accepted.
    @Test
    void testMaximumLengthAppointmentId() {
        assertDoesNotThrow(() -> new Appointment(
                "1234567890", futureDate, "Valid appointment"));
    }

    // Verify that an ID longer than 10 characters is rejected.
    @Test
    void testAppointmentIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
                new Appointment("12345678901",
                        futureDate, "Valid appointment"));
    }

    // Verify that a null appointment ID is rejected.
    @Test
    void testNullAppointmentId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Appointment(null,
                        futureDate, "Valid appointment"));
    }

    // Verify that the appointment ID cannot be updated.
    @Test
    void testAppointmentIdIsFinal() throws NoSuchFieldException {
        assertTrue(Modifier.isFinal(
                Appointment.class
                        .getDeclaredField("appointmentId")
                        .getModifiers()));
    }

    // Verify that a future appointment date is accepted.
    @Test
    void testFutureAppointmentDate() {
        assertDoesNotThrow(() -> new Appointment(
                "12345", futureDate, "Future appointment"));
    }

    // Verify that a past appointment date is rejected.
    @Test
    void testPastAppointmentDate() {
        assertThrows(IllegalArgumentException.class, () ->
                new Appointment("12345",
                        pastDate, "Past appointment"));
    }

    // Verify that a null appointment date is rejected.
    @Test
    void testNullAppointmentDate() {
        assertThrows(IllegalArgumentException.class, () ->
                new Appointment("12345",
                        null, "Valid appointment"));
    }

    // Verify that a description of 50 characters is accepted.
    @Test
    void testMaximumLengthDescription() {
        String description = "A".repeat(50);

        Appointment appointment = new Appointment(
                "12345", futureDate, description);

        assertEquals(description, appointment.getDescription());
    }

    // Verify that a description of 51 characters is rejected.
    @Test
    void testDescriptionTooLong() {
        String description = "A".repeat(51);

        assertThrows(IllegalArgumentException.class, () ->
                new Appointment("12345",
                        futureDate, description));
    }

    // Verify that a null description is rejected.
    @Test
    void testNullDescription() {
        assertThrows(IllegalArgumentException.class, () ->
                new Appointment("12345", futureDate, null));
    }

    // Verify that modifying the original date does not
    // modify the stored appointment date.
    @Test
    void testConstructorDefensiveCopy() {
        long originalTime = futureDate.getTime();

        Appointment appointment = new Appointment(
                "12345", futureDate, "Valid appointment");

        futureDate.setTime(pastDate.getTime());

        assertEquals(originalTime,
                appointment.getAppointmentDate().getTime());
    }

    // Verify that modifying the returned date does not
    // modify the stored appointment date.
    @Test
    void testGetterDefensiveCopy() {
        Appointment appointment = new Appointment(
                "12345", futureDate, "Valid appointment");

        Date returnedDate = appointment.getAppointmentDate();
        returnedDate.setTime(pastDate.getTime());

        assertEquals(futureDate,
                appointment.getAppointmentDate());
    }
}
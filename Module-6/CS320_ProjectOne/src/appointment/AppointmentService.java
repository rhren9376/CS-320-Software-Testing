package appointment;

import java.util.HashMap;
import java.util.Map;

/**
 * Manages appointment objects using an in-memory data structure.
 * Supports adding and deleting appointments by unique appointment ID.
 */
public class AppointmentService {

    // Stores appointments using their unique IDs as keys.
    private final Map<String, Appointment> appointments = new HashMap<>();

    /**
     * Adds an appointment if its ID does not already exist.
     */
    public void addAppointment(Appointment appointment) {

        // Prevent null appointments from being added.
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment cannot be null");
        }

        // Prevent duplicate appointment IDs.
        if (appointments.containsKey(appointment.getAppointmentId())) {
            throw new IllegalArgumentException("Appointment ID already exists");
        }

        // Store the validated appointment.
        appointments.put(appointment.getAppointmentId(), appointment);
    }

    /**
     * Deletes an appointment using its unique appointment ID.
     */
    public void deleteAppointment(String appointmentId) {

        // Verify that the appointment exists before deleting.
        if (!appointments.containsKey(appointmentId)) {
            throw new IllegalArgumentException("Appointment ID not found");
        }

        // Remove the appointment from storage.
        appointments.remove(appointmentId);
    }

    /**
     * Retrieves an appointment by its unique ID.
     * Returns null if the appointment does not exist.
     */
    public Appointment getAppointment(String appointmentId) {
        return appointments.get(appointmentId);
    }
}
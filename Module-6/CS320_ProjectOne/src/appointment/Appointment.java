package appointment;

import java.util.Date;

/**
 * Represents an appointment within the appointment service.
 * Validates appointment information according to customer requirements.
 */
public class Appointment {

    // Appointment ID cannot be modified after creation.
    private final String appointmentId;
    private final Date appointmentDate;
    private final String description;

    /**
     * Constructs an appointment and validates all required fields.
     */
    public Appointment(String appointmentId, Date appointmentDate,
                       String description) {

        // Validate appointment ID.
        if (appointmentId == null || appointmentId.length() > 10) {
            throw new IllegalArgumentException("Invalid appointment ID");
        }

        // Validate appointment date.
        if (appointmentDate == null || appointmentDate.before(new Date())) {
            throw new IllegalArgumentException("Invalid appointment date");
        }

        // Validate appointment description.
        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Invalid description");
        }

        // Assign validated values.
        this.appointmentId = appointmentId;
        this.appointmentDate = new Date(appointmentDate.getTime());
        this.description = description;
    }

    // Returns the unique appointment ID.
    public String getAppointmentId() {
        return appointmentId;
    }

    // Returns a defensive copy to protect the appointment date.
    public Date getAppointmentDate() {
        return new Date(appointmentDate.getTime());
    }

    // Returns the appointment description.
    public String getDescription() {
        return description;
    }
}
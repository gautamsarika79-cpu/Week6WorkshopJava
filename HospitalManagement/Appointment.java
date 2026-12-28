/**
 * Represents an appointment between a patient and a doctor.
 */
public class Appointment {

    private int appointmentID;
    private String appointmentDate;
    private String appointmentTime;
    private Patient patient;
    private Doctor doctor;
    private boolean cancelled;

    public Appointment(int appointmentID, String appointmentDate,
                       String appointmentTime, Patient patient, Doctor doctor) {
        this.appointmentID = appointmentID;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.patient = patient;
        this.doctor = doctor;
        this.cancelled = false;
    }

    /**
     * Reschedules the appointment.
     */
    public void rescheduleAppointment(String newDate, String newTime) {
        appointmentDate = newDate;
        appointmentTime = newTime;
        System.out.println("Appointment rescheduled.");
    }

    /**
     * Cancels the appointment.
     */
    public void cancelAppointment() {
        cancelled = true;
        System.out.println("Appointment cancelled.");
    }

    /**
     * Displays appointment details.
     */
    public void viewAppointmentDetails() {
        System.out.println("Appointment ID: " + appointmentID);
        System.out.println("Date: " + appointmentDate);
        System.out.println("Time: " + appointmentTime);
        System.out.println("Patient: " + patient.name);
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Status: " + (cancelled ? "Cancelled" : "Active"));
    }
}

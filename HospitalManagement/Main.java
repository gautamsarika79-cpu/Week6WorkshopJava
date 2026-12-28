/**
 * Demonstrates the Hospital Management System.
 */
public class Main {

    public static void main(String[] args) {

        Patient patient = new Patient(1, "Aarav", 25, "Male",
                "Kathmandu", "9800000000", 101);

        Doctor doctor = new Doctor(2, "Dr. Sharma", 40, "Male",
                "Kathmandu", "9811111111", 201, "Cardiology");

        // Display patient details
        patient.viewPersonalDetails();

        // Book an appointment
        patient.bookAppointment();

        // Create and display appointment
        Appointment appointment = new Appointment(
                301, "2026-12-30", "10:00 AM", patient, doctor);

        appointment.viewAppointmentDetails();

        // Reschedule appointment
        appointment.rescheduleAppointment("2027-01-02", "11:00 AM");
        appointment.viewAppointmentDetails();

        // Doctor views patient details
        doctor.seePatientDetails(patient);

        // Doctor prescribes treatment
        Treatment treatment = doctor.prescribeTreatment(
                401, "Medication", "Take medicine twice daily");

        treatment.viewTreatmentDetails();

        // Update treatment
        treatment.updateDescription(
                "Take medicine twice daily after meals");

        treatment.viewTreatmentDetails();

        // Cancel appointment
        appointment.cancelAppointment();
        appointment.viewAppointmentDetails();
    }
}

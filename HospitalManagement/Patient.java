/**
 * Represents a patient in the hospital.
 * Inherits from Person.
 */
public class Patient extends Person {

    private int patientID;

    public Patient(int personID, String name, int age,
                   String gender, String address, String contactDetails,
                   int patientID) {

        super(personID, name, age, gender, address, contactDetails);
        this.patientID = patientID;
    }

    /**
     * Books an appointment with a doctor.
     */
    public void bookAppointment() {
        System.out.println(name + " booked an appointment.");
    }

    public int getPatientID() {
        return patientID;
    }
}

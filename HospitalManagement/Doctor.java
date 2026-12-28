/**
 * Represents a doctor in the hospital.
 * Inherits from Person.
 */
public class Doctor extends Person {

    private int doctorID;
    private String department;

    public Doctor(int personID, String name, int age,
                  String gender, String address, String contactDetails,
                  int doctorID, String department) {

        super(personID, name, age, gender, address, contactDetails);
        this.doctorID = doctorID;
        this.department = department;
    }

    /**
     * Displays patient details.
     */
    public void seePatientDetails(Patient patient) {
        System.out.println("Patient Details:");
        patient.viewPersonalDetails();
    }

    /**
     * Prescribes treatment to a patient.
     */
    public Treatment prescribeTreatment(int treatmentID, String type,
                                         String description) {
        System.out.println(name + " prescribed treatment to the patient.");
        return new Treatment(treatmentID, type, description);
    }

    public int getDoctorID() {
        return doctorID;
    }

    public String getDepartment() {
        return department;
    }
}

/**
 * Represents a treatment prescribed to a patient.
 */
public class Treatment {

    private int treatmentID;
    private String type;
    private String description;

    public Treatment(int treatmentID, String type, String description) {
        this.treatmentID = treatmentID;
        this.type = type;
        this.description = description;
    }

    /**
     * Updates the treatment description.
     */
    public void updateDescription(String newDescription) {
        description = newDescription;
        System.out.println("Treatment description updated.");
    }

    /**
     * Displays treatment details.
     */
    public void viewTreatmentDetails() {
        System.out.println("Treatment ID: " + treatmentID);
        System.out.println("Type: " + type);
        System.out.println("Description: " + description);
    }
}

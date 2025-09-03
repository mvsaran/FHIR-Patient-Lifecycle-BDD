package utils;

public class TestContext {

    private static String patientId;
    private static String encounterId;
    private static String appointmentId;
    private static String observationId;
    private static String medicationId;

    // Patient
    public static void setPatientId(String id) {
        patientId = id;
    }

    public static String getPatientId() {
        return patientId;
    }

    // Encounter
    public static void setEncounterId(String id) {
        encounterId = id;
    }

    public static String getEncounterId() {
        return encounterId;
    }

    // Appointment
    public static void setAppointmentId(String id) {
        appointmentId = id;
    }

    public static String getAppointmentId() {
        return appointmentId;
    }

    // Observation
    public static void setObservationId(String id) {
        observationId = id;
    }

    public static String getObservationId() {
        return observationId;
    }

    // Medication
    public static void setMedicationId(String id) {
        medicationId = id;
    }

    public static String getMedicationId() {
        return medicationId;
    }
}

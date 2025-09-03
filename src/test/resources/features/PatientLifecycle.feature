Feature: Patient Full Lifecycle with FHIR Resources

  Background:
    Given I have a FHIR server running

  Scenario: Full Patient Lifecycle
    When I create a new Patient
    Then the Patient is created successfully
    And I store the Patient ID

    When I create a new Encounter for the Patient
    Then the Encounter is created successfully
    And I store the Encounter ID

    When I create a new Appointment for the Patient
    Then the Appointment is created successfully
    And I store the Appointment ID

    When I create a new Observation for the Patient
    Then the Observation is created successfully
    And I store the Observation ID

    When I create a new MedicationRequest for the Patient
    Then the MedicationRequest is created successfully
    And I store the MedicationRequest ID

    When I delete the Patient
    Then the Patient is deleted successfully

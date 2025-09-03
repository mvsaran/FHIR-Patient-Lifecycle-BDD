package stepdefs;

import io.cucumber.java.en.*;
import org.json.JSONObject;
import org.junit.Assert;
import io.restassured.response.Response;
import utils.ApiClient;
import utils.TestContext;
import com.github.javafaker.Faker;

public class AppointmentSteps {

    private Response response;
    private Faker faker = new Faker();

    @When("I create a new Appointment for the Patient")
    public void i_create_a_new_appointment_for_the_patient() {
        String patientId = TestContext.getPatientId();
        Assert.assertNotNull(patientId);

        JSONObject appointment = new JSONObject();
        appointment.put("resourceType", "Appointment");
        appointment.put("status", "booked");
        appointment.put("description", "Routine Checkup " + faker.medical().symptoms());

        JSONObject participant = new JSONObject();
        participant.put("actor", new JSONObject().put("reference", "Patient/" + patientId));
        participant.put("status", "accepted");

        appointment.put("participant", new JSONObject[]{ participant });

        response = ApiClient.post("/Appointment", appointment.toString());

        if (response.statusCode() == 201) {
            TestContext.setAppointmentId(response.jsonPath().getString("id"));
        }
    }

    @Then("the Appointment is created successfully")
    public void the_appointment_is_created_successfully() {
        Assert.assertEquals(201, response.statusCode());
    }

    @And("I store the Appointment ID")
    public void i_store_the_appointment_id() {
        Assert.assertNotNull(TestContext.getAppointmentId());
    }
}

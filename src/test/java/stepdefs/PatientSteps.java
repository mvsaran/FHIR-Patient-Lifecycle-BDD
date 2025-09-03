package stepdefs;

import io.cucumber.java.en.*;
import org.json.JSONObject;
import org.junit.Assert;
import io.restassured.response.Response;
import utils.ApiClient;
import utils.TestContext;
import com.github.javafaker.Faker;

public class PatientSteps {

    private Response response;
    private Faker faker = new Faker();

    @When("I create a new Patient")
    public void i_create_a_new_patient() {
        JSONObject patient = new JSONObject();
        patient.put("resourceType", "Patient");
        patient.put("name", new JSONObject[]{ new JSONObject().put("family", faker.name().lastName())
                .put("given", new String[]{faker.name().firstName()}) });
        patient.put("gender", faker.options().option("male", "female"));
        patient.put("birthDate", "1985-05-20");

        response = ApiClient.post("/Patient", patient.toString());

        if (response.statusCode() == 201) {
            TestContext.setPatientId(response.jsonPath().getString("id"));
        }
    }
    @Given("I have a FHIR server running")
    public void i_have_a_fhir_server_running() {
        // Just a health check ping
        response = ApiClient.get("/metadata");  // FHIR "capability statement"
        Assert.assertEquals(200, response.getStatusCode());
    }
    @Then("the Patient is created successfully")
    public void the_patient_is_created_successfully() {
        Assert.assertEquals(201, response.statusCode());
    }

    @And("I store the Patient ID")
    public void i_store_the_patient_id() {
        Assert.assertNotNull(TestContext.getPatientId());
    }

    @When("I delete the Patient")
    public void i_delete_the_patient() {
        String patientId = TestContext.getPatientId();
        Assert.assertNotNull(patientId);
        response = ApiClient.delete("/Patient/" + patientId);
    }

    @Then("the Patient is deleted successfully")
    public void the_patient_is_deleted_successfully() {
        int statusCode = response.getStatusCode();
        Assert.assertTrue("Unexpected status: " + statusCode,
                statusCode == 200 || statusCode == 204 || statusCode == 409);
    }
}

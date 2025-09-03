package stepdefs;

import io.cucumber.java.en.*;
import org.json.JSONObject;
import org.junit.Assert;
import io.restassured.response.Response;
import utils.ApiClient;
import utils.TestContext;
import com.github.javafaker.Faker;

public class MedicationSteps {

    private Response response;
    private Faker faker = new Faker();

    @When("I create a new MedicationRequest for the Patient")
    public void i_create_a_new_medicationrequest_for_the_patient() {
        String patientId = TestContext.getPatientId();
        Assert.assertNotNull(patientId);

        JSONObject medRequest = new JSONObject();
        medRequest.put("resourceType", "MedicationRequest");
        medRequest.put("status", "active");
        medRequest.put("intent", "order");

        JSONObject medCodeableConcept = new JSONObject();
        medCodeableConcept.put("text", faker.medical().medicineName());
        medRequest.put("medicationCodeableConcept", medCodeableConcept);

        JSONObject subject = new JSONObject();
        subject.put("reference", "Patient/" + patientId);
        medRequest.put("subject", subject);

        response = ApiClient.post("/MedicationRequest", medRequest.toString());

        if (response.statusCode() == 201) {
            TestContext.setMedicationId(response.jsonPath().getString("id"));
        }
    }

    @Then("the MedicationRequest is created successfully")
    public void the_medicationrequest_is_created_successfully() {
        Assert.assertEquals(201, response.statusCode());
    }

    @And("I store the MedicationRequest ID")
    public void i_store_the_medicationrequest_id() {
        Assert.assertNotNull(TestContext.getMedicationId());
    }
}

package stepdefs;

import io.cucumber.java.en.*;
import org.json.JSONObject;
import org.junit.Assert;
import io.restassured.response.Response;
import utils.ApiClient;
import utils.TestContext;
import com.github.javafaker.Faker;

public class ObservationSteps {

    private Response response;
    private Faker faker = new Faker();

    @When("I create a new Observation for the Patient")
    public void i_create_a_new_observation_for_the_patient() {
        String patientId = TestContext.getPatientId();
        Assert.assertNotNull(patientId);

        JSONObject observation = new JSONObject();
        observation.put("resourceType", "Observation");
        observation.put("status", "final");

        JSONObject code = new JSONObject();
        code.put("text", "Blood Pressure");
        observation.put("code", code);

        observation.put("valueString", faker.number().digits(2) + " mmHg");

        JSONObject subject = new JSONObject();
        subject.put("reference", "Patient/" + patientId);
        observation.put("subject", subject);

        response = ApiClient.post("/Observation", observation.toString());

        if (response.statusCode() == 201) {
            TestContext.setObservationId(response.jsonPath().getString("id"));
        }
    }

    @Then("the Observation is created successfully")
    public void the_observation_is_created_successfully() {
        Assert.assertEquals(201, response.statusCode());
    }

    @And("I store the Observation ID")
    public void i_store_the_observation_id() {
        Assert.assertNotNull(TestContext.getObservationId());
    }
}

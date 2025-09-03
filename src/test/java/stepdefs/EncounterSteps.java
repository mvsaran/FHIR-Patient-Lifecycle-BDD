package stepdefs;

import io.cucumber.java.en.*;
import org.json.JSONObject;
import org.junit.Assert;
import io.restassured.response.Response;
import utils.ApiClient;
import utils.TestContext;
import com.github.javafaker.Faker;

public class EncounterSteps {

    private Response response;
    private Faker faker = new Faker();

    @When("I create a new Encounter for the Patient")
    public void i_create_a_new_encounter_for_the_patient() {
        String patientId = TestContext.getPatientId();
        Assert.assertNotNull(patientId);

        JSONObject encounter = new JSONObject();
        encounter.put("resourceType", "Encounter");
        encounter.put("status", "in-progress");
        encounter.put("class", new JSONObject().put("system", "http://terminology.hl7.org/CodeSystem/v3-ActCode")
                .put("code", "AMB"));

        JSONObject subject = new JSONObject();
        subject.put("reference", "Patient/" + patientId);
        encounter.put("subject", subject);

        response = ApiClient.post("/Encounter", encounter.toString());

        if (response.statusCode() == 201) {
            TestContext.setEncounterId(response.jsonPath().getString("id"));
        }
    }

    @Then("the Encounter is created successfully")
    public void the_encounter_is_created_successfully() {
        Assert.assertEquals(201, response.statusCode());
    }

    @And("I store the Encounter ID")
    public void i_store_the_encounter_id() {
        Assert.assertNotNull(TestContext.getEncounterId());
    }
}

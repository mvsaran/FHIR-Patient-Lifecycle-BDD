package stepdefs;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import io.qameta.allure.model.Label;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        // Add default metadata
        Allure.label("environment", "QA");
        Allure.label("owner", "Saran Kumar");

        // Map scenario name → Story
        Allure.label("story", scenario.getName());

        // Derive Feature from URI
        String featureName = scenario.getUri().getPath()
                .replace(".feature", "")
                .replace("src/test/resources/features/", "");
        Allure.label("feature", featureName);

        // Optional: set Epic for whole project
        Allure.label("epic", "FHIR API Automation");

        // Example severity (you could make this dynamic via tags)
        Allure.label("severity", "critical");

        System.out.println("Before Scenario Hook → Metadata injected for: " + scenario.getName());
    }

    @After
    public void afterScenario() {
        System.out.println("After Scenario Hook");
    }
}

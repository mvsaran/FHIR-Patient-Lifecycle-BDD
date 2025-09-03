# FHIR Patient Lifecycle BDD with Allure Reporting

## 📌 Project Overview

This project automates **FHIR (Fast Healthcare Interoperability
Resources) API testing** using **Cucumber BDD, Rest-Assured, and
JUnit**.\
It validates the **Patient Lifecycle** along with associated resources
like Appointment, Encounter, Medication, and Observation.

The main motive of this project is to: - Ensure **healthcare
interoperability testing** for FHIR APIs. - Validate **end-to-end
patient lifecycle** scenarios using automated BDD tests. - Provide
**clear reporting** using **Allure Reports** for better traceability.

------------------------------------------------------------------------

## ⚙️ Tech Stack & Dependencies

-   **Java 21**
-   **Maven**
-   **Cucumber (BDD framework)**
-   **Rest-Assured (API Testing)**
-   **JUnit**
-   **Allure Reports (Test Reporting)**

### Maven Plugins

-   `cucumber-junit`
-   `rest-assured`
-   `allure-maven`
-   `maven-surefire-plugin`

------------------------------------------------------------------------

## 📂 Project Structure

    FHIR-Patient-Lifecycle-BDD
    │── src
    │   ├── test
    │   │   ├── java
    │   │   │   ├── runners
    │   │   │   │   └── TestRunner.java
    │   │   │   ├── stepdefs
    │   │   │   │   ├── AppointmentSteps.java
    │   │   │   │   ├── EncounterSteps.java
    │   │   │   │   ├── Hooks.java
    │   │   │   │   ├── MedicationSteps.java
    │   │   │   │   ├── ObservationSteps.java
    │   │   │   │   └── PatientSteps.java
    │   │   │   └── utils
    │   │   │       ├── ApiClient.java
    │   │   │       └── TestContext.java
    │   │   └── resources
    │   │       └── features
    │   │           └── PatientLifecycle.feature
    │── allure-results   # Stores raw results from test execution
    │── allure-report    # Stores generated HTML reports
    │── pom.xml          # Maven dependencies & plugins

------------------------------------------------------------------------

## ▶️ Running Tests

Run tests using Maven:

``` bash
mvn clean test
```

Generate Allure report:

``` bash
allure serve allure-results
```

------------------------------------------------------------------------

## 📊 Sample Allure Report Output

Below is a sample output report generated for this project:

![Allure Report] <img width="1067" height="902" alt="Allure Report" src="https://github.com/user-attachments/assets/5d93c60e-73f9-4deb-804b-21dcb278d9c4" />


------------------------------------------------------------------------

## 🚀 Git Setup & Push Commands

1.  Initialize git (if not already):

``` bash
git init
```

2.  Add remote repository:

``` bash
git remote add origin https://github.com/<your-username>/FHIR-Patient-Lifecycle-BDD.git
```

3.  Add files & commit:

``` bash
git add .
git commit -m "Initial commit - FHIR Patient Lifecycle BDD with Allure Reporting"
```

4.  Push to repository:

``` bash
git branch -M main
git push -u origin main
```

------------------------------------------------------------------------

## ✅ Outcome

-   Automated **FHIR Patient Lifecycle Testing**.
-   **Reusable step definitions** for Patient, Appointment, Encounter,
    Medication, and Observation resources.
-   **Allure Reporting** for better visualization of test execution
    results.

----------------------------------------------------------------------
## Future Enhancements
- Add more FHIR resources for validation.
- Integrate CI/CD pipeline with Jenkins or GitHub Actions.
- Extend reporting with categories & history trends in Allure.
----------------------------------------------------------------------
## Author
**Saran Kumar**

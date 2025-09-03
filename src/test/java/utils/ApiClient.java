package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiClient {

    private static String BASE_URL = "http://hapi.fhir.org/baseR4"; 
    // 🔹 Update this URL to match your running HAPI FHIR server

    public static Response post(String resourcePath, String body) {
        return RestAssured.given()
                .header("Content-Type", "application/fhir+json")
                .body(body)
                .post(BASE_URL + resourcePath)
                .thenReturn();
    }

    public static Response get(String resourcePath) {
        return RestAssured.given()
                .header("Accept", "application/fhir+json")
                .get(BASE_URL + resourcePath)
                .thenReturn();
    }

    public static Response put(String resourcePath, String body) {
        return RestAssured.given()
                .header("Content-Type", "application/fhir+json")
                .body(body)
                .put(BASE_URL + resourcePath)
                .thenReturn();
    }

    public static Response delete(String resourcePath) {
        return RestAssured.given()
                .delete(BASE_URL + resourcePath)
                .thenReturn();
    }
    
}

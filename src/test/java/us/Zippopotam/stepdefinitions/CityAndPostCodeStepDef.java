package us.Zippopotam.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import us.Zippopotam.utilities.ConfigurationReader;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;


public class CityAndPostCodeStepDef {
    private static Response response;
    private static String getResponseBody;


    @Given("Given base URL with GET method with path params country {string} and postal code {string}")
    public void given_base_url_get_method_with_path_params_country_and_postal_code(String country, String postalCode) {
        String baseURL = ConfigurationReader.getProperty("base_url");
        response = given()
                .log().all()
                .accept(ContentType.JSON)
                .baseUri(baseURL)
                .pathParam("country", country)
                .pathParam("postalCode", postalCode)
                .when()
                .get("/{country}/{postalCode}")
                .then()
                .extract().response();

        getResponseBody = response.asString();

    }

    @Then("response status is {int}")
    public void response_status_is(int responseStatus) {
        response.then().statusCode(responseStatus);

    }

    @Then("JSON contains {string} {string}")
    public void json_contains(String country, String countryName) {
        response.then().body(country, equalTo(countryName));
    }

    @Then("{string} array has at least {int} element")
    public void array_has_at_least_element(String places, int minElements) {
        response.then().body(places + ".size()", greaterThanOrEqualTo(minElements));

    }


    @Given("GET method with path params country {string}, state {string} and city {string}")
    public void get_method_with_path_params_country_state_and_city(String country, String state, String city) {
        String baseURL = ConfigurationReader.getProperty("base_url");
        response = given()
                .log().all()
                .accept(ContentType.JSON)
                .baseUri(baseURL)
                .pathParam("country", country)
                .pathParam("state", state)
                .pathParam("city", city)
                .when()
                .get("/{country}/{state}/{city}")
                .then()
                .extract().response();

//        getResponseBody = response.asString();
    }


    @Then("response matches CountryPostalCode schema")
    public void response_matches_city_to_zip_schema() {
        response.then().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("get-json-schema-Belmont.json"));

    }


}


package APITesting_Cucumber;

import static io.restassured.RestAssured.given;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Stepdefs_POSTapi {
	Response response;

	@Given("Set the base url")
	public void set_the_base_url() {

		System.out.println("POST[Create Booking ID] - Cucumber BDD");
		System.out.println("-----------------------------------------------------------");
		RestAssured.baseURI = "https://restful-booker.herokuapp.com";
		RestAssured.useRelaxedHTTPSValidation();
	}

	@When("Perform the Post request to the resource path")
	public void perform_the_post_request_to_the_resource_path() {
		response = given().header("Content-Type", "application/json")
				.body("{\r\n" + "    \"firstname\" : \"John\",\r\n" + "    \"lastname\" : \"Doe\",\r\n"
						+ "    \"totalprice\" : 2275,\r\n" + "    \"depositpaid\" : true,\r\n"
						+ "    \"bookingdates\" : {\r\n" + "        \"checkin\" : \"2025-11-18\",\r\n"
						+ "        \"checkout\" : \"2025-11-21\"\r\n" + "    },\r\n"
						+ "    \"additionalneeds\" : \"Lunch\"\r\n" + "}")
				.when().post("/booking");

	}

	@Then("Check the status code is {int}")
	public void check_the_status_code_is(Integer statusCode) {
		response.then().assertThat().statusCode(statusCode).extract().response();

	}

	@Then("Validate the response body")
	public void validate_the_response_body() {

		System.out.println("\nPOST Request completed --");
		System.out.println("Status code: " + response.getStatusCode());
		System.out.println("Response body: " + response.asPrettyString());

		System.out.println("---------------------------------");

		if (response.jsonPath().getString("booking.firstname").equals("John")) {

			System.out.println("First Name validation - Passed");
		}
		else {
			System.out.println("First Name validation - Failed");
			assert false;
		}
	}

}

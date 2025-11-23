package ApiTesting_RestAssured;



import org.junit.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BookingAPI_Post_nonBDD {
	RequestSpecification requestSpecification;
	Response response;
	
	@Test
	public void CreateBooking_nonBdd() {
		System.out.println("POST[Create Booking ID] - Non BDD");
		System.out.println("-----------------------------------------------------------");

		String jsonString = "{\r\n"
				+ "    \"firstname\" : \"Midhunlal\",\r\n"
				+ "    \"lastname\" : \"N\",\r\n"
				+ "    \"totalprice\" : 2275,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2025-11-18\",\r\n"
				+ "        \"checkout\" : \"2025-11-21\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Lunch\"\r\n"
				+ "}";
		RestAssured.baseURI = "https://restful-booker.herokuapp.com/booking";
		RestAssured.useRelaxedHTTPSValidation();
		requestSpecification = RestAssured.given();
		requestSpecification.contentType(ContentType.JSON);

		// Adding body as string
		requestSpecification.body(jsonString);

		// Calling POST method
		response = requestSpecification.post();

		// Let's print response body.
		System.out.println("Status code: " + response.getStatusCode());
		System.out.println("Response body: " + response.asPrettyString());
	}

}

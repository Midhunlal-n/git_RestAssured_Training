package ApiTesting_RestAssured;

import static io.restassured.RestAssured.given;

import org.junit.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class BookingAPI_Post_BDD {
	@Test
	public void CreateBooking_nonBdd() {
		// given - Base urI, headers, body, query parameters
		// when - HTTP method, resource
		// then - validate status code, extract response

		System.out.println("POST[Create Booking ID] - Using BDD");
		System.out.println("-----------------------------------------------------------");

		RestAssured.baseURI = "https://restful-booker.herokuapp.com";
		RestAssured.useRelaxedHTTPSValidation();
		Response res =
		given().log().all()
				.header("Content-Type", "application/json")
				.body(Payload("Midhunlal","N",1450))
				.when().post("/booking")
				.then().log().all().assertThat().statusCode(200)
				.extract().response();
		
		System.out.println("**********POST Request completed**********");
		System.out.println("Status code: " + res.getStatusCode());
		System.out.println("Response body: " + res.asPrettyString());
		
		System.out.println("---------------------------------");
		System.out.println("Booking ID: "+res.jsonPath().getString("bookingid"));
		System.out.println("First Name: "+res.jsonPath().getString("booking.firstname"));
		System.out.println("Check In: "+res.jsonPath().getString("booking.bookingdates.checkin"));
		
}
	public String Payload(String Firstnm, String Lastnm, int totalprice) {
		String payload ="{\r\n"
				+ "    \"firstname\" : \""+Firstnm+"\",\r\n"
				+ "    \"lastname\" : \""+Lastnm+"\",\r\n"
				+ "    \"totalprice\" : "+totalprice+",\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2025-11-18\",\r\n"
				+ "        \"checkout\" : \"2025-11-21\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Lunch\"\r\n"
				+ "}";
		return payload;
	}

}

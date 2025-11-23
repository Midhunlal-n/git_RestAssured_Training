package ApiTesting_RestAssured;





import org.junit.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class mockServer_GETdemo_nonBDD {
	ValidatableResponse validatableResponse;

	@Test
	public void getDemo() {

		System.out.println("GET - Non BDD");
		System.out.println("-----------------------------------------------------------");
		String baseurl = "https://9b37a2ea-b655-4948-aa71-057622ded016.mock.pstmn.io/getDemo";
		Response resp = RestAssured.get(baseurl);
		System.out.println("MockServer/ GET - Request completed -- ");
		System.out.println("Status code: " + resp.getStatusCode());
		System.out.println("Response body: " + resp.asPrettyString());

		// Validate Response
		validatableResponse = resp.then();
		validatableResponse.statusCode(200);

	}
}

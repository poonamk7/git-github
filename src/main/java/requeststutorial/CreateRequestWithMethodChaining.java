package requeststutorial;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateRequestWithMethodChaining {
	public static void main(String[] args) {
		
		String requestBody = "{\r\n"
				+ "    \"firstname\" : \"Joana\",\r\n"
				+ "    \"lastname\" : \"Morrison\",\r\n"
				+ "    \"totalprice\" : 124,\r\n"
				+ "    \"depositpaid\" : false,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2025-12-01\",\r\n"
				+ "        \"checkout\" : \"2025-12-02\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Lunch\"\r\n"
				+ "}";
		
		RestAssured
			.given()
				.baseUri("https://restful-booker.herokuapp.com/")
				.basePath("booking")
				.contentType(ContentType.JSON)
				.log()
				.all()
				.body(requestBody)
			.when()
				.post()
			.then()
				.log()
				.all()
				.statusCode(200);
	}

}

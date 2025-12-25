package requeststutorial;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class CreateBooking {
	
	public static void main(String[] args) {
		
		
		//build request
		String requestBody = "{\r\n"
				+ "    \"firstname\" : \"Thomas\",\r\n"
				+ "    \"lastname\" : \"Johnson\",\r\n"
				+ "    \"totalprice\" : 120,\r\n"
				+ "    \"depositpaid\" : false,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2025-12-01\",\r\n"
				+ "        \"checkout\" : \"2025-12-02\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Lunch\"\r\n"
				+ "}";
		
		RequestSpecification requestSpecification=RestAssured.given();
		requestSpecification.baseUri("https://restful-booker.herokuapp.com/");
		requestSpecification.basePath("booking");
		requestSpecification.contentType(ContentType.JSON);
		requestSpecification.body(requestBody);
		requestSpecification.log().all();
		
		//hit the request and get response
		
		Response response =requestSpecification.post();
		
		//validate response
		
		ValidatableResponse validatableResponse =response.then();
		validatableResponse.log().all();
		validatableResponse.statusCode(200);
	}

}

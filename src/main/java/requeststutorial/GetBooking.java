package requeststutorial;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GetBooking {
	
	public static void main(String[] args) {
		
		RestAssured
			.given()
				.baseUri("https://api.restful-api.dev/")
				.basePath("objects/{id}")
				.pathParam("id", 3)
				.log().all()
			.when()
				.get()
			.then()
				.statusCode(200)
				.contentType(ContentType.JSON)
				.log()
				.all();
		
	}

}

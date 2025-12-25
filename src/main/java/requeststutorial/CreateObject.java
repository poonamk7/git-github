package requeststutorial;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateObject {
	
	public static void main(String[] args) {
		
		String body = "{\r\n"
				+ "   \"name\": \"Apple MacBook Pro 17\",\r\n"
				+ "   \"data\": {\r\n"
				+ "      \"year\": 2025,\r\n"
				+ "      \"price\": 2000.99,\r\n"
				+ "      \"CPU model\": \"Intel Core i13\",\r\n"
				+ "      \"Hard disk size\": \"1 TB\"\r\n"
				+ "   }\r\n"
				+ "}";
		
		
		RestAssured
			.given()
				.baseUri("https://api.restful-api.dev/")
				.basePath("objects")
				.contentType(ContentType.JSON)
				.body(body)
				.log()
				.all()
			.when()
				.post()
			.then()
				.assertThat()
				.statusCode(200)
				.log()
				.all();
		
	}

}

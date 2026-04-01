package fakeRestApi;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class AuthorsPost {

	@Test
	
	public void Activities() {
		 
		given()
		.contentType(ContentType.JSON)		
		.body("{\r\n"
				+ "  \"id\": 1,\r\n"
				+ "  \"idBook\": 1,\r\n"
				+ "  \"firstName\": \"First Name 1\",\r\n"
				+ "  \"lastName\": \"Last Name 1\"\r\n"
				+ "}")
		
		
		.when()
		.post("https://fakerestapi.azurewebsites.net/api/v1/Authors")
		
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(10000L))
		.header("content-Type",containsString("application/json"))
		.log().all();
		
		
		
	}
	
	
	
}

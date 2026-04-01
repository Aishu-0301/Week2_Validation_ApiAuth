package fakeRestApi;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;

public class UserGet {

	
	@Test
	
	public void Users() {
		given()
		.contentType(ContentType.JSON)
		
		
		.when()
		.get("https://fakerestapi.azurewebsites.net/api/v1/Users")
		
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(10000L))
		.log().all();
	}
}

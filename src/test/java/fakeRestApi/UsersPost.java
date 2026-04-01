package fakeRestApi;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.*;

import static  io.restassured.RestAssured.*;

public class UsersPost {

	@Test
	
	public void userspost() {
		
		given()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "        \"id\": 1,\r\n"
				+ "        \"userName\": \"User 1\",\r\n"
				+ "        \"password\": \"Password1\"\r\n"
				+ "    }")
		
		.when()
		.post("https://fakerestapi.azurewebsites.net/api/v1/Users")
		
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(10000L))
		.header("content-Type",containsString("application/json"))

		.log().all();
		
		
	}
	
	
}

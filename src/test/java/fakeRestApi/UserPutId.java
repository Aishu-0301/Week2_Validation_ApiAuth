package fakeRestApi;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.*;

import static  io.restassured.RestAssured.*;

public class UserPutId {

	@Test
	
	public void userspost() {
		
		given()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "        \"id\": 1,\r\n"
				+ "        \"userName\": \"User 2\",\r\n"
				+ "        \"password\": \"Password1\"\r\n"
				+ "    }")
		.pathParam("id",1)
		
		
		.when()
		.put("https://fakerestapi.azurewebsites.net/api/v1/Users/{id}")
		
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(10000L))
		.header("content-Type",containsString("application/json"))

		.log().all();
		
		
	}
	
	
}

package fakeRestApi;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class ActivitiesPutId {

	@Test
	
	public void Activities() {
		 
		given()
		.contentType(ContentType.JSON)	
		.body("{\r\n"
				+ "        \"id\": 1,\r\n"
				+ "        \"title\": \"Activity 1\",\r\n"
				+ "        \"dueDate\": \"2026-03-12T05:01:41.2215713+00:00\",\r\n"
				+ "        \"completed\": true\r\n"
				+ "    }")
		.pathParam("id",1)
		
		.when()
		.put("https://fakerestapi.azurewebsites.net/api/v1/Activities/{id}")
		
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(10000L))
		.header("content-Type",containsString("application/json"))
		.log().all();
		
		
		
	}
	
	
	
}
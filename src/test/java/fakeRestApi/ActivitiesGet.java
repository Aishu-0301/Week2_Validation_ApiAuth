package fakeRestApi;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class ActivitiesGet {

	@Test
	
	public void Activities() {
		 
		given()
		.contentType(ContentType.JSON)		
		
		.when()
		.get("https://fakerestapi.azurewebsites.net/api/v1/Activities")
		
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(10000L))
		.header("content-Type",containsString("application/json"))
		.log().all();
		
		
		
	}
	
	
	
}

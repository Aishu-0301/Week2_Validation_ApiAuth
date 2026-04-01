package fakeRestApi;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class CoverPhotoDel {

	@Test
	
	public void Activities() {
		 
		given()
		.pathParam("id",1)
		
		
		
		
		.when()
		.delete("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{id}")
		
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(10000L))
		.log().all();
		
		
		
	}
	
	
	
}

package fakeRestApi;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class CoverPhotosIdBook {

	@Test
	
	public void Activities() {
		 
		given()
		.contentType(ContentType.JSON)	
         .pathParam("idBook",1)
		
		
		
		.when()
		.get("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/books/covers/{idBook}")
		
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(10000L))
		.header("content-Type",containsString("application/json"))
		.log().all();
		
		
		
	}
	
	
	
}
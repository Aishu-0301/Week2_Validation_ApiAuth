package fakeRestApi;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class CoverPhotoPut {

	@Test
	
	public void Activities() {
		 
		given()
		.contentType(ContentType.JSON)	
		.body(" {\r\n"
				+ "        \"id\": 1,\r\n"
				+ "        \"idBook\": 2,\r\n"
				+ "        \"url\": \"https://placeholdit.imgix.net/~text?txtsize=33&txt=Book 1&w=250&h=350\"\r\n"
				+ "    }")
		.pathParam("id",1)
		
		
		
		
		.when()
		.put("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{id}")
		
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(10000L))
		.header("content-Type",containsString("application/json"))
		.log().all();
		
		
		
	}
	
	
	
}

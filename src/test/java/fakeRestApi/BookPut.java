package fakeRestApi;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class BookPut {

	@Test
	
	public void Activities() {
		 
		given()
		.contentType(ContentType.JSON)
		.pathParam("id",55)
		.body("{\r\n"
				+ "        \"id\": 56,\r\n"
				+ "        \"title\": \"Book 55\",\r\n"
				+ "        \"description\": \"Lorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\\n\",\r\n"
				+ "        \"pageCount\": 5500,\r\n"
				+ "        \"excerpt\": \"Lorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\\nLorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\\nLorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\\nLorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\\nLorem lorem lorem. Lorem lorem lorem. Lorem lorem lorem.\\n\",\r\n"
				+ "        \"publishDate\": \"2026-01-16T05:11:34.9313667+00:00\"\r\n"
				+ "    }")
		
		.when()
		.put("https://fakerestapi.azurewebsites.net/api/v1/Books/{id}")
		
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(10000L))
		.header("content-Type",containsString("application/json"))
		.log().all();	
		
	}	
	
}

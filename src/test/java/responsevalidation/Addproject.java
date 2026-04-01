package responsevalidation;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class Addproject {

	@Test
	
	public void Addprojectpost() {
		given()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"createdBy\": \"aishu\",\r\n"
				+ "  \"projectName\": \"aishu31\",\r\n"
				+ "  \"status\": \"completed\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}")
		
		
		.when()
		.post("http://49.249.28.218:8091/addProject")
		
		.then()
		.assertThat()
		.statusCode(201)
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L))
		.header("content-Type",containsString("application/json"))
		.log().all();
		
		
	}
	
	
}

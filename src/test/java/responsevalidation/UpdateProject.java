package responsevalidation;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class UpdateProject {

	@Test
	
	public void updateprojectpost() {
		given()
		.pathParam("projectId","NH_PROJ_282")

		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"createdBy\": \"aishwarya\",\r\n"
				+ "  \"projectName\": \"aishu31\",\r\n"
				+ "  \"status\": \"Created\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}")
		
		
		
		
		.when()
		.put("http://49.249.28.218:8091/project/{projectId}")
		
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L))
		.header("Content-Type",containsString("application/json"))
		.log().all();
		
		
	}
	
	
}

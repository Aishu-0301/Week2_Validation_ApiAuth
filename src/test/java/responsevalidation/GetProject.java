package responsevalidation;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class GetProject {
	@Test
	public void getSingleProjects() {
	   
		given()
		.pathParam("projectId","NH_PROJ_282")
	
		
		.when()
		 .get("http://49.249.28.218:8091/project/{projectId}")
		 
		 .then()
		  .log().all()
		  .assertThat()
		   .statusCode(200)
		    .statusLine(containsString("HTTP"))
		    .time(lessThan(5000L));
		   
	}
}

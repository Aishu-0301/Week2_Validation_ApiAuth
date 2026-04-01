package authenticationTechniques;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class AuthGetbearer {

	
	@Test
	
	public void Auth() {
		given()
		
		//.auth().oauth2("admin")
         .header("Authorization","Bearer aishuu")
		.log().all()
		
		.when()
		.get("http://httpbin.org/bearer")
	
	
	   .then()
	   .log().all();
	
	}
}

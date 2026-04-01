package authenticationTechniques;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class AuthGet {

	
	@Test
	
	public void Auth() {
		given()
		.pathParam("user","admin")
		.pathParam("passwd","admin123")
		.auth().basic("admin","admin123")
		.log().all()
		
		.when()
		.get("https://httpbin.org/basic-auth/{user}/{passwd}")
	
	
	   .then()
	   .log().all();
	
	}
}

package authenticationTechniques;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class AuthGet3 {

	
	@Test
	
	public void Auth() {
		given()
		
		.pathParam("user", "admin")
		.pathParam("passwd", "admin123")
		.pathParam("qop","auth")
		.auth()
		.digest("admin","admin123")
		.log().all()
		
		.when()
		.get("http://httpbin.org/digest-auth/{qop}/{user}/{passwd}")
	
	
	   .then()
	   .log().all();
	
	}
}
package ninjaAuthenication;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class LoginPostAuthentication {

	@Test
	
	public void Authuentication() {
	given()
	.log().all()
	 .contentType(ContentType.JSON)
	.body("{\r\n"
			+ "  \"password\": \"string\",\r\n"
			+ "  \"username\": \"string\"\r\n"
			+ "}")
	
	
	.when()
	.post("http://49.249.28.218:8091/login")
	
	.then()
    //.statusCode(200)
   
	.log().all();
	}
	
	
}

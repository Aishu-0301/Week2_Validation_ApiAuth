package task1;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import io.restassured.RestAssured;

public class getpet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int petId = 98765;
		
		RestAssured.given()
		.pathParam("petId", petId)
		
		
		.when()
		.get("https://petstore.swagger.io/v2/pet/{petId}")
		
		.then()
		.log().all()
		.statusCode(200)
		.body("name", equalTo("Goldie"))
		.body("id", equalTo(petId))
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L));
	}
	

	}



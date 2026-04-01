package task1;

import io.restassured.RestAssured;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;
public class deletepet {

	@Test
	public void delete()
	{
		

		int petId = 98765;
		
		RestAssured.given()
		
		.header("api_key", "special-key") 
        .pathParam("petId", petId)
		
		.when()
		.delete("https://petstore.swagger.io/v2/pet/{petId}")
		
		.then()
		.log().all()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L));
		System.out.println("Pet with ID " + petId + " has been deleted successfully.");
	}
	

	}
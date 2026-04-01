package task1;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class petput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int petId = 98765;
        HashMap<String, Object> category = new HashMap<>();
        category.put("id", 101);
        category.put("name", "Golden Retriever"); // Specific Breed Name

        List<String> photoUrls = new ArrayList<>();
        photoUrls.add("https://example.com/photos/goldie_sitting.jpg");

        HashMap<String, Object> tag = new HashMap<>();
        tag.put("id", 1);
        tag.put("name", "well-behaved"); // New Tag Name
        
        List<HashMap<String, Object>> tags = new ArrayList<>();
        tags.add(tag);

        HashMap<String, Object> json_body = new HashMap<>();
        json_body.put("id", petId);
        json_body.put("category", category);
        json_body.put("name", "Goldie"); // The Pet's Name
        json_body.put("photoUrls", photoUrls);
        json_body.put("tags", tags);
        json_body.put("status", "sold");//updated
		
		RestAssured.given()
		.contentType(ContentType.JSON)
		.body(json_body)
		.log().all()
		
		
		.when()
		.put("https://petstore.swagger.io/v2/pet")
		
		.then()
		.log().all()
		.statusCode(200)
		.body("name", equalTo("Goldie"))
		.body("status", equalTo("sold"))
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L));
	

	}

}

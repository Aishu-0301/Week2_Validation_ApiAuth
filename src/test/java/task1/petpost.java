package task1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.hamcrest.Matchers.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class petpost {
public static void main(String args[])
{
    HashMap<String, Object> category = new HashMap<>();
    category.put("id", 101);
    category.put("name", "Canine");

    List<String> photoUrls = new ArrayList<>();
    photoUrls.add("https://example.com/photos/goldie.jpg");

    HashMap<String, Object> tag = new HashMap<>();
    tag.put("id", 1);
    tag.put("name", "friendly");
    
    List<HashMap<String, Object>> tags = new ArrayList<>();
    tags.add(tag);

    HashMap<String, Object> json_body = new HashMap<>();
    json_body.put("id", 98765); 
    json_body.put("category", category);
    json_body.put("name", "Goldie");
    json_body.put("photoUrls", photoUrls);
    json_body.put("tags", tags);
    json_body.put("status", "available");
	
	RestAssured.given()
	.contentType(ContentType.JSON)
	.body(json_body)
	.log().all()
	
	
	.when()
	.post("https://petstore.swagger.io/v2/pet")
	
	.then()
	.log().all()
	.statusCode(200)
	.body("name", equalTo("Goldie"))
	.statusLine(containsString("HTTP"))
	.time(lessThan(5000L));
}
}
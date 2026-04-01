package authenticationTechniques;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class AuthGet6 {

    @Test
    public void Auth() {

        given()
                .pathParam("user", "admin")
                .pathParam("passwd", "admin123")
                .auth().preemptive().basic("admin","admin123")
                
                .log().all()

        .when()
                .get("http://httpbin.org/hidden-basic-auth/{user}/{passwd}")

        .then()
                .log().all();
    }
}
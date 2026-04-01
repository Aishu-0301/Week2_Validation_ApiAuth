package authenticationTechniques;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class AuthGet5 {

    @Test
    public void Auth() {

        given()
                .pathParam("user", "admin")
                .pathParam("passwd", "admin123")
                .pathParam("algorithm", "MD5")
                .pathParam("qop", "auth")
                .pathParam("stale_after", "never")
                .auth()
                .digest("admin", "admin123")
                .log().all()

        .when()
                .get("http://httpbin.org/digest-auth/{qop}/{user}/{passwd}/{algorithm}/{stale_after}")

        .then()
                .log().all();
    }
}
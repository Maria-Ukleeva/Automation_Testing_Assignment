package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static utils.Constants.API_KEY;

public class RetrieveUserListTest {


    @BeforeTest
    public void setUp(){
        RestAssured.baseURI = "https://reqres.in/";
    }

    @Test
    public void shouldRetrieveUserList(){
        Response response = given()
                .queryParam("page", 2)
                .header("x-api-key", API_KEY)
                .when()
                .get("/api/users");
        response.then()
                .statusCode(200)
                .time(lessThan(3L), TimeUnit.SECONDS)
                .body("page", equalTo(2))
                .body("data", hasSize(greaterThan(0)))
                .body("data[0].id", notNullValue())
                .body("data[0].email", not(emptyString()))
                .body("data[0].first_name", not(emptyString()))
                .body("data[0].last_name", not(emptyString()))
                .body("data[0].avatar", containsString("https://"))
                .body("support.url", not(emptyString()))
                .body("support.text", not(emptyString()));
    }
}

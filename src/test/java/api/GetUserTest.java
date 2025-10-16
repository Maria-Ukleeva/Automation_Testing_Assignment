package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static utils.Constants.API_KEY;

public class GetUserTest {
    @BeforeTest
    public void setUp(){
        RestAssured.baseURI = "https://reqres.in/api/users";
    }

    @Test
    public void shouldGetSpecificUser(){
        Response response = given()
                .header("x-api-key", API_KEY)
                .when()
                .get("/2");
        response.then().statusCode(200)
                .time(lessThan(3L), TimeUnit.SECONDS)
                .body("data.id", notNullValue())
                .body("data.email", not(emptyString()))
                .body("data.first_name", not(emptyString()))
                .body("data.last_name", not(emptyString()))
                .body("data.avatar", containsString("https://"))
                .body("support.url", not(emptyString()))
                .body("support.text", not(emptyString()))
                .body("_meta.powered_by", not(emptyString()))
                .body("_meta.upgrade_url", containsString("https://"))
                .body("_meta.docs_url", containsString("https://"))
                .body("_meta.template_gallery", containsString("https://"))
                .body("_meta.message", not(emptyString()))
                .body("_meta.features", notNullValue())
                .body("_meta.upgrade_cta", not(emptyString()));
    }

    @Test
    public void shouldReturnErrorWhenUserNotFound(){
        Response response = given()
                .header("x-api-key", API_KEY)
                .when()
                .get("/23");
        response.then().statusCode(404)
                .time(lessThan(3L), TimeUnit.SECONDS);
    }
}

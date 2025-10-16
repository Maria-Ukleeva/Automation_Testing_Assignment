package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import utils.User;

import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.given;
import static utils.Constants.API_KEY;
import static utils.TestDataGenerator.generateUserData;
import static org.hamcrest.Matchers.*;

public class CreateUserTest {

    private Response response;

    @BeforeTest
    public void setUp(){
        RestAssured.baseURI = "https://reqres.in/";
    }

    @Test
    public void shouldCreateNewUser(){
        User user = generateUserData();
        response = given()
                .header("x-api-key", API_KEY)
                .body(user.toJson())
                .when()
                .post("/api/users");

        response.then().statusCode(201)
                .time(lessThan(3L), TimeUnit.SECONDS)
                .body("name", equalTo(user.getName()))
                .body("job", equalTo(user.getJob()))
                .body("id", not(emptyString()))
                .body("createdAt", not(emptyString()));

        Response getUserResponse = given()
                .header("x-api-key", API_KEY)
                .when()
                .get("/"+response.then().extract().path("id"));
        getUserResponse.then().statusCode(200)
                .body("data.id",equalTo(response.then().extract().path("id")))
                .body("data.email", not(emptyString()))
                .body("data.first_name", not(emptyString()))
                .body("data.last_name", not(emptyString()))
                .body("data.avatar", containsString("https://"));

    }

    @Test
    public void shouldNotCreateNewUserWithInvalidParameters(){
        response = given()
                .header("x-api-key", API_KEY)
                .body("{\"name\":\"Hayley\", \"id\":432}")
                .when()
                .post("/api/users");

        response.then().statusCode(500)
                .time(lessThan(3L), TimeUnit.SECONDS);

    }

    @AfterTest
    public void cleanUp(){
        given()
                .when()
                .delete("/api/users/"+response.then().extract().path("id"));
    }

}

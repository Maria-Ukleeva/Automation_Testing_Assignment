package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import utils.User;

import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static utils.Constants.API_KEY;
import static utils.TestDataGenerator.generateUserData;

public class DeleteUserTest {

    private Response createResponse;

    @BeforeTest
    public void setUp() {
        RestAssured.baseURI = "https://reqres.in/api/users";
        User user = generateUserData();
        createResponse = given()
                .header("x-api-key", API_KEY)
                .body(user.toJson())
                .when()
                .post("/api/users");
    }

    @Test
    public void shouldDeleteUser() {
        Response response = given()
                .header("x-api-key", API_KEY)
                .when()
                .delete("/api/users/" + createResponse.then().extract().path("id"));
        response.then().statusCode(204)
                .time(lessThan(3L), TimeUnit.SECONDS);

        Response getUserResponse = given()
                .header("x-api-key", API_KEY)
                .when()
                .get("/" + createResponse.then().extract().path("id"));
        getUserResponse.then().statusCode(404);
    }

    @Test
    public void shouldReturnErrorWhenUserNotFound() {
        Response response = given()
                .header("x-api-key", API_KEY)
                .when()
                .delete("/api/users/" + createResponse.then().extract().path("id") + "1");
        response.then().statusCode(404)
                .time(lessThan(3L), TimeUnit.SECONDS);
    }
}

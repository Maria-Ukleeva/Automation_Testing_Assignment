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

public class UpdateUserInformationTest {
    private Response createResponse;

    @BeforeTest
    public void setUp(){
        RestAssured.baseURI = "https://reqres.in/api/users";
        User user = generateUserData();
        createResponse = given()
                .header("x-api-key", API_KEY)
                .body(user.toJson())
                .when()
                .post("/api/users");
    }

    @Test
    public void shouldUpdateUserInformation(){
        User user = generateUserData();
        Response response = given()
                .header("x-api-key", API_KEY)
                .body(user.toJson())
                .when()
                .put("/api/users/"+createResponse.then().extract().path("id"));
        response.then().statusCode(200)
                .time(lessThan(3L), TimeUnit.SECONDS)
                .body("name", equalTo(user.getName()))
                .body("job", equalTo(user.getJob()))
                .body("updatedAt", not(emptyString()));
    }

    @Test
    public void shouldReturnErrorWhenUserNotFound(){
        Response response = given()
                .header("x-api-key", API_KEY)
                .when()
                .put("/api/users/"+createResponse.then().extract().path("id")+"1");
        response.then().statusCode(404)
                .time(lessThan(3L), TimeUnit.SECONDS);
    }

    @AfterTest
    public void cleanUp(){
        given()
                .when()
                .delete("/api/users/"+createResponse.then().extract().path("id"));
    }
}

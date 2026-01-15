package petstore.api;

import io.restassured.response.ValidatableResponse;
import petstore.models.User;

import static io.restassured.RestAssured.given;

public class UserApi {
    public ValidatableResponse create(User user) {
        return given()
                .header("accept", "application/json")
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post("/user")
                .then();
    }

    public ValidatableResponse get(String username) {
        return given()
                .header("accept", "application/json")
                .when()
                .get("/user/{username}", username)
                .then();
    }

    public ValidatableResponse update(String username, User user) {
        return given()
                .header("accept", "application/json")
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .put("/user/{username}", username)
                .then();
    }

    public ValidatableResponse delete(String username) {
        return given()
                .header("accept", "application/json")
                .when()
                .delete("/user/{username}", username)
                .then();
    }
}

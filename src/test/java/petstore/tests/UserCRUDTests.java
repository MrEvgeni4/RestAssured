package petstore.tests;

import petstore.api.UserApi;
import petstore.config.BaseApiTest;
import petstore.data.UserTestData;
import petstore.models.User;
import org.junit.jupiter.api.Test;


import static org.hamcrest.Matchers.*;

public class UserCRUDTests extends BaseApiTest {
    private final UserApi userApi = new UserApi();

    @Test
    void postThenGetShouldReturnSameFields() {
        User user = UserTestData.uniqueUser();

        try {
            userApi.create(user)
                    .statusCode(200)
                    .header("Content-Type", containsString("application/json"))
                    .body("code", notNullValue())
                    .body("type", not(isEmptyOrNullString()))
                    .body("message", not(isEmptyOrNullString()));

            userApi.get(user.getUsername())
                    .statusCode(200)
                    .header("Content-Type", containsString("application/json"))
                    .body("username", equalTo(user.getUsername()))
                    .body("firstName", equalTo(user.getFirstName()))
                    .body("lastName", equalTo(user.getLastName()))
                    .body("email", equalTo(user.getEmail()))
                    .body("password", equalTo(user.getPassword()))
                    .body("phone", equalTo(user.getPhone()));
        } finally {
            userApi.delete(user.getUsername());
        }
    }

    @Test
    void putShouldUpdateFieldsAndGetShouldReturnUpdatedValues() {
        User user = UserTestData.uniqueUser();

        try {
            userApi.create(user).statusCode(200);

            User updated = UserTestData.updated(user);
            userApi.update(user.getUsername(), updated)
                    .statusCode(200)
                    .header("Content-Type", containsString("application/json"))
                    .body("code", notNullValue())
                    .body("type", not(isEmptyOrNullString()))
                    .body("message", not(isEmptyOrNullString()));

            userApi.get(user.getUsername())
                    .statusCode(200)
                    .header("Content-Type", containsString("application/json"))
                    .body("username", equalTo(updated.getUsername()))
                    .body("firstName", equalTo(updated.getFirstName()))
                    .body("lastName", equalTo(updated.getLastName()))
                    .body("email", equalTo(updated.getEmail()));
        } finally {
            userApi.delete(user.getUsername());
        }
    }

    @Test
    void delete_shouldRemoveUser_and_getShouldReturn404() {
        User user = UserTestData.uniqueUser();

        userApi.create(user).statusCode(200);

        userApi.delete(user.getUsername())
                .statusCode(200)
                .header("Content-Type", containsString("application/json"))
                .body("code", notNullValue())
                .body("type", not(isEmptyOrNullString()))
                .body("message", not(isEmptyOrNullString()));

        userApi.get(user.getUsername())
                .statusCode(404);
    }
}

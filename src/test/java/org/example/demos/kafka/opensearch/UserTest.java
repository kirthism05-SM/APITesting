package org.example.demos.kafka.opensearch;
import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;


public class UserTest extends BaseTest{
    private static final String USER_ENDPOINT = "/user";
    private static final String USERNAME = "testUser123";
    @Test(priority = 1)
    public void createUser() {
        JSONObject user = new JSONObject();
        user.put("id", 1001);
        user.put("username", USERNAME);
        user.put("firstName", "John");
        user.put("lastName", "Doe");
        user.put("email", "john.doe@example.com");
        user.put("password", "password123");
        user.put("phone", "9999999999");
        user.put("userStatus", 1);

        given()
                .contentType(ContentType.JSON)
                .body(user.toString())
                .when()
                .post(USER_ENDPOINT)
                .then()
                .statusCode(200)
                .body("message", equalTo("1001"));

        System.out.println("✅ User created successfully!");
    }
    @Test(priority = 2)
    public void getUser() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .get(USER_ENDPOINT + "/" + USERNAME)
                .then()
                .statusCode(200)
                .body("username", equalTo(USERNAME));

        System.out.println("✅ User fetched successfully!");
    }
    @Test(priority = 3)
    public void updateUser() {
        JSONObject updatedUser = new JSONObject();
        updatedUser.put("id", 1001);
        updatedUser.put("username", USERNAME);
        updatedUser.put("firstName", "Johnny");
        updatedUser.put("lastName", "Doe");
        updatedUser.put("email", "johnny.doe@example.com");
        updatedUser.put("password", "password123");
        updatedUser.put("phone", "8888888888");
        updatedUser.put("userStatus", 1);

        given()
                .contentType(ContentType.JSON)
                .body(updatedUser.toString())
                .when()
                .put(USER_ENDPOINT + "/" + USERNAME)
                .then()
                .statusCode(200);

        System.out.println("✅ User updated successfully!");
    }
    @Test(priority = 4)
    public void deleteUser() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .delete(USER_ENDPOINT + "/" + USERNAME)
                .then()
                .statusCode(200)
                .body("message", equalTo(USERNAME));

        System.out.println("✅ User deleted successfully!");
    }



}

package test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserApiWorkflowTest {

    private RequestSpecification request;
    private int userId;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://myfakeapi.com/api";

        request = RestAssured
                .given()
                .contentType(ContentType.JSON);
    }

    @Test(priority = 1)
    public void testCreateUser() {

        String requestBody = "{\n" +
                "  \"name\": \"Mahesh\",\n" +
                "  \"email\": \"mahesh@example.com\"\n" +
                "}";

        Response response = request
                .body(requestBody)
                .when()
                .post("/users");

        System.out.println("POST Response: " + response.asPrettyString());

        // Validate status
        Assert.assertEquals(response.getStatusCode(), 200);

        // Extract ID dynamically (if API supports)
        userId = response.jsonPath().getInt("id");

        // Validate fields
        Assert.assertEquals(response.jsonPath().getString("name"), "Mahesh");
        Assert.assertEquals(response.jsonPath().getString("email"), "mahesh@example.com");
    }

    @Test(priority = 2, dependsOnMethods = "testCreateUser")
    public void testGetUser() {

        Response response = request
                .when()
                .get("/users/" + userId);

        System.out.println("GET Response: " + response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        Assert.assertEquals(response.jsonPath().getString("name"), "Mahesh");
    }

    @Test(priority = 3, dependsOnMethods = "testGetUser")
    public void testDeleteUser() {

        Response response = request
                .when()
                .delete("/users/" + userId);

        System.out.println("DELETE Response: " + response.asPrettyString());

        // Adjust based on real API behavior
        Assert.assertTrue(
                response.getStatusCode() == 404|| response.getStatusCode() == 404
        );
    }
}
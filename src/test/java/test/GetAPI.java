package test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetAPI {

    @Test
    public void testGetUserById() {
        // Base URI
        RestAssured.baseURI = "https://myfakeapi.com/api";

        // Perform GET request
        Response response = RestAssured
                .given()
                .when()
                .get("/users/1")
                .then()
                .extract()
                .response();

        // Print response for debugging
        System.out.println("Response Body: " + response.getBody().asString());

        // Assertions
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        Assert.assertTrue(response.getBody().asString().contains("id"), "Response should contain 'id'");
        Assert.assertTrue(response.getBody().asString().contains("name"), "Response should contain 'name'");
    }
}

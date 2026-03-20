package test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserApiWorkflowTes {

    @BeforeClass
    public void setup() {
        // Base URI for all requests
        RestAssured.baseURI = "https://myfakeapi.com/api";
    }

    @Test(priority = 1)
    public void testCreateUser() {
        // Sample JSON body for POST
        String requestBody = "{\n" +
                "  \"id\": 101,\n" +
                "  \"name\": \"Mahesh\",\n" +
                "  \"email\": \"mahesh@example.com\"\n" +
                "}";

        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/users")
                .then()
                .extract()
                .response();

        System.out.println("POST Response: " + response.getBody().asString());

        // Assertions
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200 for POST");
        Assert.assertTrue(response.getBody().asString().contains("Mahesh"), "Response should contain created user name");
    }

    @Test(priority = 2)
    public void testGetUser() {
        Response response = RestAssured
                .given()
                .when()
                .get("/users/101")
                .then()
                .extract()
                .response();

        System.out.println("GET Response: " + response.getBody().asString());

        // Assertions
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200 for GET");
        Assert.assertTrue(response.getBody().asString().contains("Mahesh"), "Response should contain user name");
    }

    @Test(priority = 3)
    public void testDeleteUser() {
        Response response = RestAssured
                .given()
                .when()
                .delete("/users/101")
                .then()
                .extract()
                .response();

        System.out.println("DELETE Response: " + response.getBody().asString());

        // Assertions
        Assert.assertEquals(response.getStatusCode(), 404, "Status code should be 404 for DELETE");
        Assert.assertTrue(response.getBody().asString().contains("The page could not be found"), "Response should confirm deletion");
    }
}
